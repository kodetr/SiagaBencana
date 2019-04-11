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
        ms.add(0, new ModelMapLocation("1", "Jl gerung", -8.704237, 116.090313));
        ms.add(1, new ModelMapLocation("2", "Jl gerung", -8.707843, 116.079075));
        ms.add(2, new ModelMapLocation("3", "Jl gerung", -8.711300, 116.087909));
        ms.add(3, new ModelMapLocation("4", "Jl gerung", -8.719423, 116.082483));
        ms.add(4, new ModelMapLocation("5", "Jl gerung", -8.727674, 116.075297));
        ms.add(5, new ModelMapLocation("6", "Jl gerung", -8.733061, 116.081002));
        ms.add(6, new ModelMapLocation("7", "Jl gerung", -8.730834, 116.086858));
        ms.add(7, new ModelMapLocation("8", "Jl gerung", -8.719275, 116.065939));
        ms.add(8, new ModelMapLocation("9", "Jl gerung", -8.686551, 116.123711));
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
