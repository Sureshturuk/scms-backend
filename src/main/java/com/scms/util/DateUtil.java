package com.scms.util;

import java.time.LocalDate;
import java.time.Period;

/**
 * Small date helper utilities shared across the service layer.
 */
public final class DateUtil {

    private DateUtil() {
    }

    public static int calculateAge(LocalDate dob) {
        if (dob == null) {
            return 0;
        }
        return Period.between(dob, LocalDate.now()).getYears();
    }
}
