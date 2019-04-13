package com.kodetr.siagabencana;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.support.annotation.NonNull;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.GoogleMap.OnMapClickListener;
import com.google.android.gms.maps.GoogleMap.OnMarkerClickListener;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.compat.Place;
import com.google.maps.android.SphericalUtil;
import com.kodetr.siagabencana.fragments.InfoEarthquake;
import com.kodetr.siagabencana.model.Locationearthquake;
import com.kodetr.siagabencana.model.ModelMapLocation;
import com.kodetr.siagabencana.model.ShortLocation;
import com.kodetr.siagabencana.model.direction.DirectionFinder;
import com.kodetr.siagabencana.model.direction.DirectionFinderListener;
import com.kodetr.siagabencana.model.direction.Route;
import com.kodetr.siagabencana.service.FetchAddressIntentService;
import com.kodetr.siagabencana.utils.Connections;
import com.kodetr.siagabencana.utils.Constants;
import com.kodetr.siagabencana.utils.PermissionGPS;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by kodetr on 01/04/19.
 */

public class MainActivity extends AppCompatActivity
        implements OnMarkerClickListener, OnMapClickListener,
        OnMapReadyCallback, DirectionFinderListener {

    private static final String TAG = MainActivity.class.getSimpleName();
    private LatLng DEFAULT_LOCATION_NEARBY = new LatLng(-8.711223, 116.074205);
    private static LatLng DEFAULT_LOCATION = new LatLng(-8.560690, 116.112244);
    private static final float DEFAULT_ZOOM = 4.5f; // 15.5f
    private static final double RADIUS_OF_EARTH_METERS = 6371009;

    private static final int PROXIMITY_RADIUS_METERS = 15000;

    // The desired interval for location updates. Inexact. Updates may be more or less frequent.
    private static final long UPDATE_INTERVAL = 500;

    // The fastest rate for active location updates. Exact. Updates will never be more frequent than this value.
    private static final long FASTEST_UPDATE_INTERVAL = UPDATE_INTERVAL / 5;

    // Request code for location permission request.
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;

    // Used as a flag to indicate whether the GPS is turned on for the first time or not.
    private static boolean gpsFirstOn = true;

    private GoogleMap map;

    // The entry point to the Fused Location Provider.
    private FusedLocationProviderClient fusedLocationProvider;

    // Stores parameters for requests to the FusedLocationProviderApi.
    private LocationRequest locationRequest;

    // Callback for Location events.
    private LocationCallback locationCallback;

    /* The geographical location where the device is currently located. That is, the last-known
       location retrieved by the Fused Location Provider. */
    private Location locationgps;

    private MapCircle mCircle;

    // Receiver registered with this activity to get the response from FetchAddressIntentService.
    private ResultReceiver resultReceiver;

    // Keeps track of the selected marker.
    private Marker selectedMarker;

    private Marker marker;

    private Place place_origin;
    private List<Marker> originMarkers = new ArrayList<>();
    private List<Marker> destinationMarker = new ArrayList<>();
    private List<Polyline> polyLinePaths = new ArrayList<>();

    ModelMapLocation modelMapLocation = new ModelMapLocation();
    ArrayList<ShortLocation> listAllLocation = new ArrayList<>();

    private ProgressDialog progressDialog;
    private Locationearthquake ml;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkLocationPermission();
        }

        if (Connections.checkConnection(this)) {
            ml = new Locationearthquake();
            String[] data = ml.getCoordinates().split(",");
            DEFAULT_LOCATION = new LatLng(Double.valueOf(data[0]), Double.valueOf(data[1]));
        } else {
            Toast.makeText(this, "Kesalahan jaringan periksa koneksi anda", Toast.LENGTH_SHORT).show();
        }

        fusedLocationProvider = LocationServices.getFusedLocationProviderClient(this);
        resultReceiver = new ResultReceiver(new Handler()) {
            // Receives data sent from FetchAddressIntentService
            @Override
            protected void onReceiveResult(int resultCode, Bundle resultData) {
                // Display the address string or an error message sent from the intent service.
                String addressOutput = resultData.getString(Constants.RESULT_DATA_KEY);
                Toast.makeText(getApplicationContext(), addressOutput, Toast.LENGTH_SHORT).show();
            }
        };

        locationgps = new Location("Point A");

//        setupAutoCompleteFragment();
        init();

    }


    @SuppressLint("SetTextI18n")
    private void init() {

        String[] tgl = ml.getTanggal().split("-");
        ((TextView) findViewById(R.id.tvTanggal)).setText(tgl[0] + " " + tgl[1] + " " + tgl[2]);
        ((TextView) findViewById(R.id.tvJam)).setText(ml.getJam());
        String[] magnitudo = ml.getMagnitude().split(" ");
        ((TextView) findViewById(R.id.tvMagnitudo)).setText(magnitudo[0]);
        ((TextView) findViewById(R.id.tvKedalaman)).setText(ml.getKedalaman());
        ((TextView) findViewById(R.id.tvLintangBujur)).setText(ml.getLintang() + " " + ml.getBujur());
        ((TextView) findViewById(R.id.tvWilayah1)).setText(ml.getWilayah1());
        ((TextView) findViewById(R.id.tvPotensi)).setText(ml.getPotensi());

        FloatingActionButton fblocation = findViewById(R.id.fblocation);
        fblocation.setOnClickListener(view -> {
            try {

                LatLng locationnearby = new LatLng(locationgps.getLatitude(), locationgps.getLongitude());
                for (int i = 0; i < modelMapLocation.listMaplocation().size(); i++) {
                    // TODO : location
                    map.getProjection().getVisibleRegion();
                    marker = map.addMarker(new MarkerOptions()
                            .position(new LatLng(modelMapLocation.listMaplocation().get(i).getLatitude(),
                                    modelMapLocation.listMaplocation().get(i).getLongitude()))
                            .title(modelMapLocation.listMaplocation().get(i).getAddress())
//                            .snippet(modelMapLocation.listMaplocation().get(i).getAddress())
                            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

                    double distance = SphericalUtil.computeDistanceBetween(locationnearby, marker.getPosition()); // meter
                    ShortLocation shortLocation = new ShortLocation(
                            distance,
                            String.valueOf(modelMapLocation.listMaplocation().get(i).getLatitude() + "," + modelMapLocation.listMaplocation().get(i).getLongitude())
                    );

                    listAllLocation.add(shortLocation);
                }

                String origin = String.valueOf(locationgps.getLatitude()) + "," + locationgps.getLongitude();
                Collections.sort(listAllLocation, (c1, c2) -> Double.compare(c1.getDirection(), c2.getDirection()));

//                System.out.println("TTTTT " + locationgps.getLatitude() + "," + locationgps.getLongitude());
                new DirectionFinder(MainActivity.this, origin, listAllLocation.get(0).getLatlng()).execute();
//
//                for (int i = 0; i < listAllLocation.size(); i++) {
//                    System.out.println("HHHHHHH " + listAllLocation.get(i).getDirection() + "- (" + listAllLocation.get(i).getLatlng() + ")");
//                }
//                System.out.println("JJJJJJ " + listAllLocation.get(0).getDirection() + "-" + listAllLocation.get(0).getLatlng());

            } catch (Exception e) {
                e.printStackTrace();
            }
        });


        final FloatingActionButton fbsatelit = findViewById(R.id.fbsatelit);
        fbsatelit.setOnClickListener(view -> {
            if (map != null) {

                getDeviceLocation(true);
                // Determine whether a Geocoder is available.
                if (!Geocoder.isPresent()) {
                    showSnackbar(R.string.no_geocoder_available, Snackbar.LENGTH_LONG, 0, null);
                } else { // Geocoder.isPresent()
                    showAddress();
                }

                int MapType = map.getMapType();
                if (MapType == 1) {
                    fbsatelit.setImageResource(R.drawable.ic_satellite_off);
                    map.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
                } else {
                    fbsatelit.setImageResource(R.drawable.ic_satellite_on);
                    map.setMapType(GoogleMap.MAP_TYPE_NORMAL);
                }
            }
        });

        FloatingActionButton fbmenu = findViewById(R.id.fbgps);
        fbmenu.setOnClickListener(view -> {
//            InfoEarthquake bottomSheetFragment = new InfoEarthquake();
//            bottomSheetFragment.show(getSupportFragmentManager(), bottomSheetFragment.getTag());


        });

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                if (locationResult == null)
                    return;

                for (Location locationUpdate : locationResult.getLocations()) {
                    locationgps = locationUpdate;
                    mCircle.changeCenter(locationUpdate);

                    if (gpsFirstOn) {
                        gpsFirstOn = false;
                        getDeviceLocation(true);
                    }

//                    calculateDistance();
                }
            }
        };

        locationRequest = new LocationRequest();
        locationRequest.setInterval(UPDATE_INTERVAL);
        locationRequest.setFastestInterval(FASTEST_UPDATE_INTERVAL);
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        MapFragment mapFragment = (MapFragment) getFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    /**
     * Sets up the autocomplete fragment to show place details when a place is selected.
     */
//    private void setupAutoCompleteFragment() {
//        PlaceAutocompleteFragment autocompleteFragment = (PlaceAutocompleteFragment)
//                getFragmentManager().findFragmentById(R.id.place_autocomplete_fragment);
//
//        autocompleteFragment.setOnPlaceSelectedListener(new PlaceSelectionListener() {
//            @Override
//            public void onPlaceSelected(Place place) {
//                place_origin = place;
//            }
//
//            @Override
//            public void onError(Status status) {
//                Log.e("Error", status.getStatusMessage());
//            }
//        });
//    }
    @Override
    public void onMapReady(GoogleMap gMap) {
        map = gMap;

        new MapCircleEarthquake(map, 50000, DEFAULT_LOCATION, locationgps);

        // Set listener for map click event.
        map.setOnMapClickListener(this);

        // Set listener for marker click event.
        map.setOnMarkerClickListener(this);

        map.moveCamera(CameraUpdateFactory.newLatLngZoom(DEFAULT_LOCATION_NEARBY, DEFAULT_ZOOM));

        map.getUiSettings().setMapToolbarEnabled(false);
        map.getUiSettings().setMyLocationButtonEnabled(false);

        mCircle = new MapCircle(map, PROXIMITY_RADIUS_METERS, DEFAULT_LOCATION_NEARBY);

//        LatLng locationnearby = new LatLng(locationgps.getLatitude(),locationgps.getLongitude());
        for (int i = 0; i < modelMapLocation.listMaplocation().size(); i++) {
            // TODO : location
            map.getProjection().getVisibleRegion();
            marker = map.addMarker(new MarkerOptions()
                    .position(new LatLng(modelMapLocation.listMaplocation().get(i).getLatitude(),
                            modelMapLocation.listMaplocation().get(i).getLongitude()))
                    .title(modelMapLocation.listMaplocation().get(i).getAddress())
//                    .snippet(modelMapLocation.listMaplocation().get(i).getAddress())
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

//            double distance = SphericalUtil.computeDistanceBetween(locationnearby, marker.getPosition()); // meter
//            ShortLocation shortLocation = new ShortLocation(
//                    distance,
//                    String.valueOf(modelMapLocation.listMaplocation().get(i).getLatitude() + "," + modelMapLocation.listMaplocation().get(i).getLongitude())
//            );

//            listAllLocation.add(shortLocation);

//        double distance = Distance.distance2(locationgps.getLatitude(), locationgps.getLongitude(), marker.getPosition().latitude, marker.getPosition().longitude);

        }


        if (!checkPermission())
            requestPermission();

        getDeviceLocation(false);
    }

    @Override
    public void onDirectionFinderStart() {
        progressDialog = ProgressDialog.show(this, "Please wait", "Finding direction", true);
        if (originMarkers != null) {
            for (Marker marker : originMarkers) {
                marker.remove();
            }
        }
        if (destinationMarker != null) {
            for (Marker marker : destinationMarker) {
                marker.remove();
            }
        }
        if (polyLinePaths != null) {
            for (Polyline polylinePath : polyLinePaths) {
                polylinePath.remove();
            }
        }
    }

    @Override
    public void onDirectionFinderSuccess(List<Route> routes) {
        progressDialog.dismiss();
        polyLinePaths = new ArrayList<>();
        originMarkers = new ArrayList<>();
        destinationMarker = new ArrayList<>();

        for (Route route : routes) {
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(route.startLocation, 12.5f));
            ((TextView) findViewById(R.id.tvDistance)).setText(route.distance.text);
            ((TextView) findViewById(R.id.tvTime)).setText(route.duration.text);

            destinationMarker.add(map.addMarker(new MarkerOptions()
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
                    .title(route.endAddress)
                    .position(route.endLocation)));

            PolylineOptions polylineOptions = new PolylineOptions()
                    .geodesic(true)
                    .color(Color.BLUE)
                    .width(10);

            for (int i = 0; i < route.points.size(); i++) {
                polylineOptions.add(route.points.get(i));
            }

            polyLinePaths.add(map.addPolyline(polylineOptions));
        }
    }

    // Get the best and most recent location of the device, then positions the map's camera.
    private void getDeviceLocation(final boolean MyLocation) {
        if (!MyLocation)

            if (checkPermission()) {
                if (map != null)
                    // Enable the my location layer if the fine location permission has been granted.
                    map.setMyLocationEnabled(true);

                final Task<Location> locationResult = fusedLocationProvider.getLastLocation();
                locationResult.addOnCompleteListener(this, task -> {
                    if (task.isSuccessful() && task.getResult() != null) {
//                            lastKnownLocation = task.getResult();
                    } else { // !task.isSuccessful() || task.getResult() == null
                        Log.w(TAG, "getLastLocation:exception", task.getException());

                        // Show no location detected message
                        showSnackbar(R.string.no_location_detected, Snackbar.LENGTH_LONG, 0, null);
                    }
                });
            } else // !checkPermission()
                Log.d(TAG, "Current location is null. Permission Denied.");
    }

    @Override
    public void onMapClick(final LatLng point) {
        // Any showing info window closes when the map is clicked.
        // Clear the currently selected marker.
        selectedMarker = null;
    }

    @Override
    public boolean onMarkerClick(Marker marker) {
        // The user has re-tapped on the marker which was already showing an info window.
        if (marker.equals(selectedMarker)) {

            // The showing info window has already been closed,
            // that's the first thing to happen when any marker is clicked.
            // Return true to indicate user has consumed the event and the default behavior
            // is not expected to occur (which is for the camera to move such that the
            // marker is centered and for the marker's info window to open, if it has one).
            selectedMarker = null;
            return true;
        }

        selectedMarker = marker;

        // Return false to indicate that user has not consumed the event
        // and that it is expected for the default behavior to occur.
        return false;
    }

//    private void calculateDistance() {
//        double latiAngle = locationgps.getLatitude() - DEFAULT_LOCATION.latitude;
//        double longiAngle = locationgps.getLongitude() - DEFAULT_LOCATION.longitude;
//
//        double latiMeter = Math.toRadians(latiAngle * Math.cos(Math.toRadians(DEFAULT_LOCATION.latitude))) *
//                RADIUS_OF_EARTH_METERS;
//        double longiMeter = Math.toRadians(longiAngle * Math.cos(Math.toRadians(DEFAULT_LOCATION.latitude))) *
//                RADIUS_OF_EARTH_METERS;
//
//        double markerDistance = latiMeter * latiMeter + longiMeter * longiMeter;
////        int circleDistance = (PROXIMITY_RADIUS_METERS + 100) * (PROXIMITY_RADIUS_METERS + 100);
//        int circleDistance = PROXIMITY_RADIUS_METERS;
//
//        if (markerDistance <= circleDistance)
//            showNotification();
//    }

//    private void showNotification() {
//        Intent intent = new Intent(this, MainActivity.class);
//        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, 0);
//
//        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "channelId");
//
//        builder.setVibrate(new long[]{0, 100, 50, 100});
//
//        builder.setSound(Settings.System.DEFAULT_NOTIFICATION_URI);
//
//        // Set the intent that will fire when the user taps the notification.
//        builder.setContentIntent(pendingIntent);
//
//        // Set the notification to auto-cancel. This means that the notification will disappear
//        // after the user taps it, rather than remaining until it's explicitly dismissed.
//        builder.setAutoCancel(true);
//
//        // Set the icon that will appear in the notification bar.
//        // This icon also appears in the lower right hand corner of the notification itself.
////        builder.setSmallIcon(R.drawable.ic_notifications_active);
//
//        // Set the large icon, which appears on the left of the notification.
//        builder.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_notifications_active));
//
//        // Set the text of the notification.
//        builder.setContentTitle("Wow, you're nearby!");
//        builder.setContentText("Go Fun The World");
//        builder.setSubText("Tap to know more about it");
//
//        // Send the notification. This will immediately display the notification icon in the notification bar.
//        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
//        if (notificationManager != null)
//            notificationManager.notify(1, builder.build());
//    }

    // Creates an intent, adds location data to it as an extra, and starts the intent service for fetching an address.
    private void showAddress() {
        // Create an intent for passing to the intent service responsible for fetching the address.
        Intent intent = new Intent(this, FetchAddressIntentService.class);

        // Pass the result receiver as an extra to the service.
        intent.putExtra(Constants.RECEIVER, resultReceiver);

        // Pass the location data as an extra to the service.
        intent.putExtra(Constants.LOCATION_DATA_EXTRA, locationgps);

        /* Start the service. If the service isn't already running, it is instantiated and started
        (creating a process for it if needed); if it is running then it remains running.
        The service kills itself automatically once all intents are processed. */
        startService(intent);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (Connections.checkConnection(this)) {
            new PermissionGPS(this);
        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        if (Connections.checkConnection(this)) {
            new PermissionGPS(this);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (checkPermission())
            fusedLocationProvider.requestLocationUpdates(locationRequest, locationCallback, Looper.myLooper());
    }

    private void showSnackbar(int textStringId, int length, int actionStringId, View.OnClickListener listener) {
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content), textStringId, length);
        if (listener != null)
            snackbar.setAction(actionStringId, listener);
        snackbar.show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        Log.i(TAG, "onRequestPermissionResult");
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length <= 0)
                // User interaction was interrupted, the permission request is cancelled and receive empty arrays.
                Log.i(TAG, "User interaction was cancelled.");
            else // grantResults.length > 0
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED)
                    getDeviceLocation(false);
                else // grantResults[0] != PackageManager.PERMISSION_GRANTED
                    // Provide an additional rationale to the user.
                    showSnackbar(R.string.permission_rationale, Snackbar.LENGTH_INDEFINITE, android.R.string.ok,
                            view -> requestPermission());
        }
    }

    // Request location permission, to get the location of the device.
    private void requestPermission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);

    }

    // Check whether the location permission has been granted or not
    private boolean checkPermission() {
        return ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }


    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Asking user if explanation is needed
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

                //Prompt the user once explanation has been shown
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

}


// TODO : location nearby

//    private String getUrl(double latitude, double longitude, String nearbyPlace) {
//        StringBuilder googlePlacesUrl = new StringBuilder(Constants.NEARBY_URL_API);
//        googlePlacesUrl.append("location=" + latitude + "," + longitude);
//        googlePlacesUrl.append("&radius=" + PROXIMITY_RADIUS_METERS);
//        googlePlacesUrl.append("&type=" + nearbyPlace);
//        googlePlacesUrl.append("&sensor=true");
//        googlePlacesUrl.append("&key=" + getString(R.string.google_maps_key));
//        Log.d("getUrl", googlePlacesUrl.toString());
//        return (googlePlacesUrl.toString());
//    }


//                String url = getUrl(locationgps.getLatitude(), locationgps.getLongitude(), "Jl");
//                Object[] DataTransfer = new Object[2];
//                DataTransfer[0] = map;
//                DataTransfer[1] = url;
//                Log.d("onClick", url);
//                GetNearbyPlacesData getNearbyPlacesData = new GetNearbyPlacesData();
//                getNearbyPlacesData.execute(DataTransfer);
