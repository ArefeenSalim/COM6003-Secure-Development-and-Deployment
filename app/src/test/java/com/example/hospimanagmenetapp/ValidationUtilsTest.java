package com.example.hospimanagmenetapp;

import org.junit.Test;

import static org.junit.Assert.*;

import com.example.hospimanagmenetapp.util.ValidationUtils;

/**
 * Unit tests for NHS number validation logic in ValidationUtils.
 *
 * These are plain JVM tests (src/test/java), not instrumentation tests.
 */
public class ValidationUtilsTest {

    // --- Helper: call your validator here ---
    private boolean validate(String nhs) {
        // If your method name is different, change this line only.
        return ValidationUtils.validateNhsNumber(nhs);
    }

    @Test
    public void validNhsNumber_simpleValid_returnsTrue() {
        // 1000000001 is a valid NHS number (correct check digit)
        assertTrue(validate("1000000001"));
    }

    @Test
    public void validNhsNumber_anotherValid_returnsTrue() {
        // Another known-valid number
        assertTrue(validate("1000000028"));
    }

    @Test
    public void invalidNhsNumber_wrongCheckDigit_returnsFalse() {
        // Same as 1000000001 but last digit changed -> invalid check digit
        assertFalse(validate("1000000002"));
    }

    @Test
    public void invalidNhsNumber_tooShort_returnsFalse() {
        // Only 9 digits
        assertFalse(validate("100000001"));
    }

    @Test
    public void invalidNhsNumber_tooLong_returnsFalse() {
        // 11 digits
        assertFalse(validate("10000000010"));
    }

    @Test
    public void invalidNhsNumber_containsNonDigits_returnsFalse() {
        assertFalse(validate("10000A0001"));
    }

    @Test
    public void invalidNhsNumber_nullInput_returnsFalse() {
        assertFalse(validate(null));
    }

    @Test
    public void invalidNhsNumber_emptyString_returnsFalse() {
        assertFalse(validate(""));
    }
}
