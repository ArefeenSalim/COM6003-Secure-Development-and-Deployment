package com.example.hospimanagmenetapp;

import com.example.hospimanagmenetapp.security.RbacPolicyEvaluator;

import org.junit.Test;

import static org.junit.Assert.*;

public class RbacPolicyEvaluatorTest {

    @Test
    public void admin_hasFullAccess() {
        assertTrue(RbacPolicyEvaluator.canViewAppointmentsForRole("ADMIN"));
        assertTrue(RbacPolicyEvaluator.canBookOrRescheduleForRole("ADMIN"));
    }

    @Test
    public void reception_canBookAndView() {
        assertTrue(RbacPolicyEvaluator.canViewAppointmentsForRole("RECEPTION"));
        assertTrue(RbacPolicyEvaluator.canBookOrRescheduleForRole("RECEPTION"));
    }

    @Test
    public void clinician_canViewOnly() {
        assertTrue(RbacPolicyEvaluator.canViewAppointmentsForRole("CLINICIAN"));
        assertFalse(RbacPolicyEvaluator.canBookOrRescheduleForRole("CLINICIAN"));
    }

    @Test
    public void patient_noAccess() {
        assertFalse(RbacPolicyEvaluator.canViewAppointmentsForRole("PATIENT"));
        assertFalse(RbacPolicyEvaluator.canBookOrRescheduleForRole("PATIENT"));
    }

    @Test
    public void nullRole_denied() {
        assertFalse(RbacPolicyEvaluator.canViewAppointmentsForRole(null));
        assertFalse(RbacPolicyEvaluator.canBookOrRescheduleForRole(null));
    }
}
