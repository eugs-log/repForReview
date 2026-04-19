package com.apibility.ui.utils;

public class StringContainer {

    private String val;

    public StringContainer() {
        this("");
    }

    public StringContainer(String strToContain) {
        val = strToContain;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
    }
}
