package com.kodetr.siagabencana.model;

public class ShortLocation {
    private double direction;
    private String latlng;

    public ShortLocation(double direction, String latlng) {
        this.direction = direction;
        this.latlng = latlng;
    }

    public double getDirection() {
        return direction;
    }

    public String getLatlng() {
        return latlng;
    }
}
