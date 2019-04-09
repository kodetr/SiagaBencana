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
import com.google.android.gms.maps.model.MarkerOptions;
import com.kodetr.siagabencana.utils.Distance;

/**
 * Created by kodetr on 01/04/19.
 */
class MapCircleEarthquake {
    private Circle lastUserCircle;
    private long pulseDuration = 1000;
    private ValueAnimator lastPulseAnimator;

    private int fillColor = Color.HSVToColor(40, new float[]{0, 100, 100});
    private int strokeColor = Color.HSVToColor(50, new float[]{0, 100, 100});

    MapCircleEarthquake(GoogleMap map, double radius, LatLng latLng, Location location) {

        LatLng LangTo = new LatLng(location.getLatitude(), location.getLongitude());

        map.addMarker(new MarkerOptions()
                .position(latLng)
                //lokasi gempa
                .title(Distance.kmInDec(latLng, LangTo) + " km")
                .snippet("Jarak lokasi gempa dengan Anda")
                .icon(BitmapDescriptorFactory.fromResource(R.drawable.gempa)));

        if (lastPulseAnimator != null) {
            lastPulseAnimator.cancel();
            Log.d("onLocationUpdated: ", "cancelled");
        }
        if (lastUserCircle != null)
            lastUserCircle.setCenter(latLng);
        lastPulseAnimator = valueAnimate((float) radius, pulseDuration, animation -> {
            if (lastUserCircle != null)
                lastUserCircle.setRadius((Float) animation.getAnimatedValue());
            else {
                lastUserCircle = map.addCircle(new CircleOptions()
                        .center(latLng)
                        .radius((Float) animation.getAnimatedValue())
                        .strokeColor(strokeColor)
                        .fillColor(fillColor));
            }
        });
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


