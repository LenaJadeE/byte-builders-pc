package com.pluralsight.bytebuilders.model;

public class SignaturePCs {
    public static PC createGamingBeast() {
        PC pc = new PC("Pro", "gaming rig");
        pc.setName("Gaming Beast");
        pc.addPart("RAM", false);
        pc.addPart("graphics card", false);
        pc.addPart("CPU", false);
        pc.addPart("liquid cooling", false);
        pc.addAccessory("keyboard", false);
        pc.addAccessory("mouse", false);
        pc.addAccessory("monitor", false);
        return pc;
    }
    public static PC createOfficeStarter() {
        return null;
    }
}
