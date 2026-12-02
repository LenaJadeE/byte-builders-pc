package com.pluralsight.bytebuilders.ui;

import com.pluralsight.bytebuilders.data.ReceiptWriter;

public class UserInterface {
    private Console console;
    private ReceiptWriter receiptWriter;

    public UserInterface() {
        this.console = new Console();
        this.receiptWriter = new ReceiptWriter();
    }
}
