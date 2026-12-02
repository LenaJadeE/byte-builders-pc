package com.pluralsight.bytebuilders.model;

public class GamingBeast extends PC {

    public GamingBeast() {
        super("Pro", "gaming rig");
        setName("Gaming Beast");
        addPart("RAM", false);
        addPart("graphics card", false);
        addPart("CPU", false);
        addPart("liquid cooling", false);
        addAccessory("keyboard", false);
        addAccessory("mouse", false);
        addAccessory("monitor", false);
    }
}
