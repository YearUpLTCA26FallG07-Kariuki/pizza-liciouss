package com.pluralsight;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptManager {

    //saves the customer's receipt to a file
    public void saveReceipt(Order order) {

        //creates the receipts folder if it does not exist
        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdir();
        }

        //creates a timestamp for the receipt filename
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = LocalDateTime.now().format(formatter) + ".txt";

        File receiptFile = new File(folder, fileName);

        //creates the receipt content
        Receipt receipt = new Receipt(order);
        String receiptText = receipt.generateReceipt();

        //writes the receipt content to the file
        try {
            FileWriter writer = new FileWriter(receiptFile);
            writer.write(receiptText);
            writer.close();

            System.out.println("\nYour receipt has been saved!");
            System.out.println("Receipt location: " + receiptFile.getPath());

        } catch (IOException e) {
            System.out.println("\nThere was a problem saving your receipt.");
            System.out.println(e.getMessage());
        }
    }
}