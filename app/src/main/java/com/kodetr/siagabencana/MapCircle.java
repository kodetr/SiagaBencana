package com.kodetr.siagabencana;

import android.graphics.Color;
import android.location.Location;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

/**
 * Created by kodetr on 01/04/19.
 */
class MapCircle {
    private Marker centerMarker;
    private Circle circle;
    private LatLng latLng;
    private int fillColor = Color.HSVToColor(10, new float[]{0, 100, 100});
    private int strokeColor = Color.HSVToColor(25, new float[]{0, 100, 100});

    MapCircle(GoogleMap map, double radius, Location location, Marker marker) {
        this.latLng = new LatLng(location.getLatitude(), location.getLongitude());
        circle = map.addCircle(new CircleOptions()
                .center(latLng)
                .radius(radius)
                .strokeWidth(5)
                .strokeColor(strokeColor)
                .fillColor(fillColor));

        centerMarker = map.addMarker(new MarkerOptions()
                .position(latLng)
                //lokasi gempa
                .title("Info")
                .snippet("Lokasi gue")
                .icon(BitmapDescriptorFactory.fromResource(R.drawable.gempa)));


        float[] distance = new float[2];
        Location.distanceBetween(marker.getPosition().latitude, marker.getPosition().longitude,
                circle.getCenter().latitude, circle.getCenter().longitude, distance);

        if (distance[0] > circle.getRadius()) {
            marker.setVisible(false);
        } else {
            marker.setVisible(true);
        }
    }


    void changeCenter() {
        if(circle != null) {
            circle.setCenter(latLng);
            centerMarker.setPosition(latLng);
        }
    }
}


