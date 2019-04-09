package com.kodetr.siagabencana.model.direction;

import com.google.android.gms.maps.model.LatLng;

import java.util.List;

/**
 * Created by kodetr on 01/04/19.
 */
public class Route {
    public Distance distance;
    public Duration duration;
    public String endAddress;
    public LatLng endLocation;
    public String startAddress;
    public LatLng startLocation;

    public List<LatLng> points;
}
