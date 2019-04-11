package com.kodetr.siagabencana.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by kodetr on 01/04/19.
 */
public class ModelMapLocation {

    private String title;
    private String address;
    private double latitude;
    private double longitude;

    public ModelMapLocation() { }

    public ModelMapLocation(String title, String address, double latitude, double longitude) {
        this.title = title;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public List<ModelMapLocation> listMaplocation(){
        List<ModelMapLocation>  ms = new ArrayList<>();
        ms.add(0, new ModelMapLocation("1", "Jl gerung", -8.711657, 116.069437));
        ms.add(1, new ModelMapLocation("2", "Jl gerung", -8.714075, 116.068408));
        ms.add(2, new ModelMapLocation("3", "Jl gerung", -8.713269, 116.074628));
        ms.add(3, new ModelMapLocation("4", "Jl gerung", -8.717893, 116.071325));
        ms.add(4, new ModelMapLocation("5", "Jl gerung", -8.718465, 116.067552));
        ms.add(5, new ModelMapLocation("6", "Jl gerung", -8.718126, 116.077676));
        ms.add(6, new ModelMapLocation("7", "Jl gerung", -8.591895, 116.113816));
        ms.add(7, new ModelMapLocation("8", "Jl gerung", -8.598345, 116.112443));
        ms.add(8, new ModelMapLocation("9", "Jl gerung", -8.593592, 116.130974));
        return ms;
    }

    public String getTitle() {
        return title;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }


}
