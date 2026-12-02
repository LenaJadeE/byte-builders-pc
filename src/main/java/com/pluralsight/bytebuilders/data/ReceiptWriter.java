package com.pluralsight.bytebuilders.data;

import com.pluralsight.bytebuilders.model.Menu;
import com.pluralsight.bytebuilders.model.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    private static final String FOLDER = "receipts";
    private static final DateTimeFormatter FILE_NAME_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

    public String saveReceipt(Order order) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        String baseName = FOLDER + "/" + now.format(FILE_NAME_FORMAT);
        String fileName = baseName + ".txt";
        int copy = 2;

        while (new File(fileName).exists()) {
            fileName = baseName + "-" + copy + ".txt";
            copy++;
        }
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        writer.write(Menu.SHOP_NAME + "\n");
        writer.write("Order placed: " + now.format(DISPLAY_FORMAT) + "\n\n");
        writer.write(order.getDetails());
        writer.close();

        return fileName;
    }
}
