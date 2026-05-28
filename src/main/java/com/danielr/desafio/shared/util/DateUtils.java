package com.danielr.desafio.shared.util;

import java.time.Instant;

public final class DateUtils {

    private DateUtils() {
    }

    public static boolean isFutureDate(
            Instant instant
    ) {

        return instant.isAfter(Instant.now());

    }

}