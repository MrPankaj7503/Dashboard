package com.dashboard.model;

public class DataPoint {
    private String label;
    private int value;

    public DataPoint(String label, int value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() { return label; }
    public int getValue() { return value; }
}