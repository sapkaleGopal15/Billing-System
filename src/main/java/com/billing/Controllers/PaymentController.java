package com.billing.Controllers;

import com.billing.Entities.MeterReadingBill;
import com.billing.Repositories.MeterReadingRepo;
import com.billing.Services.InvoicePdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PaymentController {

    private final MeterReadingRepo paymentRepository;
    private final InvoicePdfService invoicePdfService;

    public PaymentController(MeterReadingRepo paymentRepository,
                             InvoicePdfService invoicePdfService) {
        this.paymentRepository = paymentRepository;
        this.invoicePdfService = invoicePdfService;
    }

    // ✅ Payment Success Page
    // @GetMapping("/payment/success/{id}")
    // public String paymentSuccess() {
    //     return "payment-success";
    // }

    // ✅ Download Invoice
    @GetMapping("/download-invoice/{id}")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {

        MeterReadingBill payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        byte[] pdf = invoicePdfService.generateInvoice(payment);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=invoice_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
