package com.billing.Services;

import java.io.ByteArrayOutputStream;
import org.springframework.stereotype.Service;
import com.lowagie.text.pdf.PdfWriter;
import com.billing.Entities.MeterReadingBill;
import com.lowagie.text.*;

@Service
public class InvoicePdfService {

    public byte[] generateInvoice(MeterReadingBill payment) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font textFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            document.add(new Paragraph("Electricity Bill Invoice", titleFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Payment Date: " + payment.getPaymentDate(), textFont));
            document.add(new Paragraph("Payment Status: " +payment.getPaymentStatus(), textFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Customer Name: " + payment.getHolderName()));
            document.add(new Paragraph("Meter Number: " + payment.getMeterNumber()));
            document.add(new Paragraph("Bill Month: " + payment.getMonth() + " " + payment.getYear()));
            document.add(new Paragraph("Units Consumed: " + payment.getUnit()));
            document.add(new Paragraph("Unit Amount: " + payment.getUnitAmount()));
            document.add(new Paragraph("GST Amount : " + payment.getGst()));
            document.add(new Paragraph("Payment Method: " + payment.getPaymentMode()));
            document.add(new Paragraph("Total Amount: " + payment.getAmount()));

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }
}
