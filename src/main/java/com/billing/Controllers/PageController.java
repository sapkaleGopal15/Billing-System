package com.billing.Controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import com.billing.DTO.CustomerDto;
import com.billing.DTO.MeterReadingDto;
import com.billing.Entities.Customer;
import com.billing.Entities.MeterReadingBill;
import com.billing.Services.CustomerService;
import com.billing.Services.MeterReadingService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class PageController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private MeterReadingService meterReadingService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/home")
    public String homePage() {
        return "index";
    }

    @GetMapping("/add-customer")
    public String addCustomer(Model model) {
        CustomerDto customerDto = new CustomerDto();
        model.addAttribute("customer", customerDto);
        return "addCustomer";
    }

    @GetMapping("/customers")
    public String customers(Model model) {
        List<Customer> customers = customerService.findAllCustomers();
        if (customers.isEmpty()) {
            model.addAttribute("noCustomers", "noCustomers");
        } else {
            model.addAttribute("customers", customers);
        }
        return "customersList";
    }

    @GetMapping("/payment-history")
    public String paymentHistory(Model model) {
        List<MeterReadingBill> meterReadingBills = meterReadingService.getAllMeterReading();
        model.addAttribute("paymentBills", meterReadingBills);
        return "paymentHistory";
    }

    @GetMapping("/meter-reading")
    public String meterReading(Model model) {
        MeterReadingDto meterReadingDto = new MeterReadingDto();
        model.addAttribute("meterReading", meterReadingDto);
        model.addAttribute("calculate", "calculate");
        return "meterReading";
    }

    // Delete By id
    @GetMapping("/delete-customer/{id}")
    public String deleteCustomer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        customerService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMsg", "customer delete successful.");
        return "redirect:/customers";
    }

    // Update By Id
    @GetMapping("/edit-customer/{id}")
    public String updateCustomer(@PathVariable Long id, Model model, HttpSession session) {
        Customer customer = customerService.getCustomerById(id);
        session.setAttribute("meterNumber", customer.getMeterNumber());
        model.addAttribute("customer", customer);
        return "updateCustomer";
    }

    @GetMapping("/generateBill")
    public String generateBill(Model model, HttpSession session) {
        MeterReadingBill meterReadingBill = (MeterReadingBill) session.getAttribute("meterRead");
        model.addAttribute("meterReading", meterReadingBill);
        return "meterReading";
    }




    // ========================= Proccessing ==============================

    // Add Customer
    @PostMapping("/add-customer")    
    public String saveCustomer(@Valid @ModelAttribute("customer") CustomerDto customerDto, BindingResult result, Model model, RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "addCustomer";
        }

        Boolean existCustomer = customerService.findByMeterNumberDto(customerDto);

        if (!existCustomer) {
            model.addAttribute("errorMsg", "Meter number already exist !");
            return "addCustomer";
        }

        Boolean savedCustomer = customerService.saveCustomer(customerDto);

        if (savedCustomer) {
            redirectAttributes.addFlashAttribute("successMsg", "Customer added successful.");
        } else {
            redirectAttributes.addFlashAttribute("errorMsg", "Something went wrong !");
        }

        return "redirect:/add-customer";
    }

    // Update Customer
    @PostMapping("/update-customer")    
    public String updateCustomer(@ModelAttribute("customer") Customer customer, RedirectAttributes redirectAttributes, Model model, HttpSession session) {

        String meterNumber = (String) session.getAttribute("meterNumber");

        if (!customer.getMeterNumber().equals(meterNumber)) {

            Boolean existCustomer = customerService.findByMeterNumber(customer.getMeterNumber());

            if (!existCustomer) {
                model.addAttribute("errorMsg", "Meter Number alredy exist !");
                return "updateCustomer";
            }
        }

        Boolean updatedCustomer = customerService.updateCustomer(customer);

        if (updatedCustomer) {
            redirectAttributes.addFlashAttribute("successMsg", "Customer updated successful.");
        } else {
            redirectAttributes.addFlashAttribute("errorMsg", "Something went wrong !");
        }

        return "redirect:/customers";
    }

    @PostMapping("/calculate-bill")
    public String calculateBill(@Valid @ModelAttribute("meterReading") MeterReadingDto meterReadingDto, BindingResult result, RedirectAttributes redirectAttributes, Model model, HttpSession session) {
        
        if (result.hasErrors()) {
            return "meterReading";
        }

        Boolean existCustomer = customerService.findByMeterNumber(meterReadingDto.getMeterNumber());

        if (existCustomer) {
            model.addAttribute("errorMsg", "Meter number does not exist !");
            return "meterReading";
        }

        Customer customer = customerService.findByMeterNumberCustomer(meterReadingDto);

        // String customerName = customer.getFName() + " " + customer.getMName() + " " + customer.getLName();

        if (!meterReadingDto.getHolderName().equals(customer.getName())) {
            model.addAttribute("errorMsg", "Customer name not match !");
            return "meterReading";
        }

        MeterReadingBill meterReadingBill = meterReadingService.saveMeterReading(meterReadingDto);
        session.setAttribute("meterRead", meterReadingBill);

        model.addAttribute("meterReading", meterReadingBill);
        model.addAttribute("calculateSuccess", "calculateSuccess");

        return "meterReading";
    }

    @PostMapping("/bill-payNow")
    public String billPayNow(HttpSession session, Model model) {

        MeterReadingBill meterReadingBill = (MeterReadingBill) session.getAttribute("meterRead");

        MeterReadingBill savedMeterReadingBill = meterReadingService.saveMeterReadingDB(meterReadingBill);

        session.setAttribute("savedMeterRead", savedMeterReadingBill);

        model.addAttribute("bill", savedMeterReadingBill);

        return "meterReadingPay";
    }

    @PostMapping("paymentProcess")
    public String paymentProccessing(@RequestParam String paymentType, Model model, HttpSession session) {

        MeterReadingBill meterReadingBill = (MeterReadingBill) session.getAttribute("savedMeterRead");
        model.addAttribute("bill", meterReadingBill);
        meterReadingBill.setPaymentMode(paymentType);
        MeterReadingBill savedMeterReadingBill = meterReadingService.saveMeterReadingDB(meterReadingBill);
        session.setAttribute("savedMeterReadPM", savedMeterReadingBill);
        model.addAttribute("paymentType", paymentType);

        if (paymentType.equals("Cash")) {
            return "redirect:/payment-success";
        }
        return "meterReadingPay";
    }

    @GetMapping("/payment-success")
    public String paymentSuccess(HttpSession session, Model model) {

        MeterReadingBill meterReadingBill = (MeterReadingBill) session.getAttribute("savedMeterReadPM");
        meterReadingBill.setPaymentStatus("Paid");
        meterReadingBill.setPaymentDate(LocalDate.now());
        MeterReadingBill savedMeterReadingBill = meterReadingService.saveMeterReadingDB(meterReadingBill);
        session.setAttribute("savedMeterReadPS", savedMeterReadingBill);
        model.addAttribute("paymentDone", savedMeterReadingBill);

        return "paymentSuccess";
    }

}
