package com.example.truckingmanagementsystem.service;

import android.content.Context;
import android.os.Environment;
import android.util.Log;

import com.example.truckingmanagementsystem.data.local.entity.Load;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;

/**
 * PDF Generator Service
 * Automatically creates Invoice Packets.
 */
public class PdfGeneratorService {

    public static File generateInvoicePdf(Context context, Load load, double finalAmount) {
        Document document = new Document();
        File pdfFile = null;

        try {
            // Create output file
            String fileName = "Invoice_" + load.getLoadNumber() + ".pdf";
            File dir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
            if (dir != null && !dir.exists())
                dir.mkdirs();
            pdfFile = new File(dir, fileName);

            PdfWriter.getInstance(document, new FileOutputStream(pdfFile));
            document.open();

            // Add Content
            document.add(new Paragraph("INVOICE"));
            document.add(new Paragraph("Load #: " + load.getLoadNumber()));
            document.add(new Paragraph("Date: " + System.currentTimeMillis())); // Format this properly in real app
            document.add(new Paragraph("Customer: " + load.getCustomerName()));
            document.add(new Paragraph("------------------------------------------------"));
            document.add(new Paragraph("Origin: " + load.getPickupLocation()));
            document.add(new Paragraph("Destination: " + load.getDeliveryLocation()));
            document.add(new Paragraph("------------------------------------------------"));
            document.add(new Paragraph("Total Amount: $" + String.format("%.2f", finalAmount)));

            document.close();
            return pdfFile;

        } catch (Exception e) {
            Log.e("PdfGenerator", "Error creating PDF", e);
            return null;
        }
    }
}
