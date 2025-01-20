package com.hash.hajjtracking.util;

public class GeoFenceUtil {

    private static final double EARTH_RADIUS = 6371000; // Earth's radius in meters

    public static boolean isWithinGeofence(double centerLat, double centerLon, double testLat, double testLon, double radius) {
        // Convert degrees to radians
        double dLat = Math.toRadians(testLat - centerLat);
        double dLon = Math.toRadians(testLon - centerLon);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(centerLat)) * Math.cos(Math.toRadians(testLat)) * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = EARTH_RADIUS * c;

        return distance <= radius;
    }
}
