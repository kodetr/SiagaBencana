package com.kodetr.siagabencana.utils;

/**
 * Created by kodetr on 01/04/19.
 */
public class Constants {
    public static final String DIRECTION_URL_API = "https://maps.googleapis.com/maps/api/directions/json?";
    public static final String NEARBY_URL_API = "https://maps.googleapis.com/maps/api/place/nearbysearch/json?";
    public static final String BMKG_URL_API = "http://data.bmkg.go.id/autogempa.xml";

    private static final String PACKAGE_NAME = "com.kodetr.siagabencana";

    public static final String RECEIVER = PACKAGE_NAME + ".RECEIVER";

    public static final String RESULT_DATA_KEY = PACKAGE_NAME + ".RESULT_DATA_KEY";

    public static final String LOCATION_DATA_EXTRA = PACKAGE_NAME + ".LOCATION_DATA_EXTRA";

    public static final int SUCCESS_RESULT = 0;

    public static final int FAILURE_RESULT = 1;


}
