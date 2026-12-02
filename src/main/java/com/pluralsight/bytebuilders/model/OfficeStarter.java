package com.pluralsight.bytebuilders.model;

public class OfficeStarter extends PC {

    public OfficeStarter() {
        super("Basic", "desktop tower");
        setName("Office Starter");
        addPart("RAM", false);
        addPart("SSD", false);
        addAccessory("keyboard", false);
        addAccessory("mouse", false);
        addSoftwareExtra("office suite trial");
        addSoftwareExtra("antivirus trial");
        setPreinstalledOS(true);
    }
}
