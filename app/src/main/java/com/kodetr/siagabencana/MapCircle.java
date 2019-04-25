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
//    private Marker centerMarker;
    private Circle circle;

    MapCircle(GoogleMap map, double radius, LatLng center, Marker marker) {

        int fillColor = Color.HSVToColor(15, new float[]{202, 58, 77});
        int strokeColor = Color.HSVToColor(20, new float[]{202, 58, 77});

        circle = map.addCircle(new CircleOptions()
                .center(center)
                .radius(radius)
                .strokeWidth(5)
                .strokeColor(strokeColor)
                .fillColor(fillColor));

//        centerMarker = map.addMarker(new MarkerOptions()
//                .position(center)
//                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));

//        float[] distance = new float[2];
//        Location.distanceBetween(center.latitude, center.longitude,
//                circle.getCenter().latitude, circle.getCenter().longitude, distance);
//
//        if (distance[0] > circle.getRadius()) {
//            marker.setVisible(false);
//        } else {
//            marker.setVisible(true);
//        }
    }

    void changeCenter(Location location) {
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        circle.setCenter(latLng);
//        centerMarker.setPosition(latLng);
    }
}


