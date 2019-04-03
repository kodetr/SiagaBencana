package com.kodetr.siagabencana;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.location.Location;
import android.util.Log;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.kodetr.siagabencana.utils.Distance;

class MapCircle {
    private Circle lastUserCircle;
    private long pulseDuration = 1000;
    private ValueAnimator lastPulseAnimator;

    private Marker centerMarker;
    private Circle circle;
    private GoogleMap map;
    private LatLng latLng;
    private int fillColor = Color.HSVToColor(10, new float[]{0, 100, 100});
    private int strokeColor = Color.HSVToColor(25, new float[]{0, 100, 100});

    MapCircle(GoogleMap map, LatLng center, double radius, Location location, Marker marker) {
        this.map = map;
        this.latLng = center;
        circle = map.addCircle(new CircleOptions()
                .center(center)
                .radius(radius)
                .strokeWidth(5)
                .strokeColor(strokeColor)
                .fillColor(fillColor));

        LatLng LangTo = new LatLng(location.getLatitude(), location.getLongitude());

        centerMarker = map.addMarker(new MarkerOptions()
                .position(center)
                //lokasi gempa
                .title("Radius Gempa " + (radius / 1000) + " km")
                .snippet("Jarak lokasi gempa dengan Anda : " + Distance.kmInDec(center, LangTo) + " km")
//                .snippet("Jarak lokasi gempa dengan Anda : " + SphericalUtil.computeDistanceBetween(center,LangTo)+" km")
//               .snippet("Jarak lokasi gempa dengan Anda : " + Distance.distance(
//                        location.getLatitude(), location.getLongitude(), center.latitude, center.longitude) +" km")
                .icon(BitmapDescriptorFactory.fromResource(R.drawable.gempa)));


        float[] distance = new float[2];
        Location.distanceBetween(marker.getPosition().latitude, marker.getPosition().longitude,
                circle.getCenter().latitude, circle.getCenter().longitude, distance);

        if (distance[0] > circle.getRadius()) {
            System.out.println("TTTTT");
            marker.setVisible(false);
        }else{
            marker.setVisible(true);
        }
    }


    void changeCenter() {
        circle.setCenter(latLng);
        centerMarker.setPosition(latLng);

        if (lastPulseAnimator != null) {
            lastPulseAnimator.cancel();
            Log.d("onLocationUpdated: ", "cancelled");
        }
        if (lastUserCircle != null)
            lastUserCircle.setCenter(latLng);
        lastPulseAnimator = valueAnimate((float) circle.getRadius(), pulseDuration, new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                if (lastUserCircle != null)
                    lastUserCircle.setRadius((Float) animation.getAnimatedValue());
                else {
                    lastUserCircle = map.addCircle(new CircleOptions()
                            .center(latLng)
                            .radius((Float) animation.getAnimatedValue())
                            .strokeColor(strokeColor)
                            .fillColor(fillColor));
                }
            }
        });

    }

    void changeRadius(double Radius) {
        circle.setRadius(Radius + 100);
    }

    private ValueAnimator valueAnimate(float accuracy, long duration, ValueAnimator.AnimatorUpdateListener updateListener) {
        Log.d("valueAnimate: ", "called");
        ValueAnimator va = ValueAnimator.ofFloat(0, accuracy);
        va.setDuration(duration);
        va.addUpdateListener(updateListener);
        va.setRepeatCount(ValueAnimator.INFINITE);
        va.setRepeatMode(ValueAnimator.RESTART);

        va.start();
        return va;
    }

}


