package com.danielr.desafio.shared.util;

public final class ValidationUtils {

    private ValidationUtils() {
    }

    public static boolean isValidLatitude(
            Double latitude
    ) {

        return latitude >= -90
                && latitude <= 90;

    }

    public static boolean isValidLongitude(
            Double longitude
    ) {

        return longitude >= -180
                && longitude <= 180;

    }

}