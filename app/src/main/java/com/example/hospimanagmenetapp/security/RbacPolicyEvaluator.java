package com.example.hospimanagmenetapp.security;

import android.content.Context;

import com.example.hospimanagmenetapp.util.SessionManager;

public class RbacPolicyEvaluator {

    // --- ORIGINAL METHODS (unchanged) ---
    public static boolean canViewAppointments(Context ctx) {
        String role = SessionManager.getCurrentRole(ctx);
        return canViewAppointmentsForRole(role);
    }

    public static boolean canBookOrReschedule(Context ctx) {
        String role = SessionManager.getCurrentRole(ctx);
        return canBookOrRescheduleForRole(role);
    }

    // --- NEW PURE HELPER METHODS! ---
    // These do NOT use Android Context. These are what we unit-test!

    public static boolean canViewAppointmentsForRole(String role){
        if (role == null) return false;
        String r = role.trim().toUpperCase();

        return r.equals("ADMIN")
                || r.equals("RECEPTION")
                || r.equals("CLINICIAN");
    }

    public static boolean canBookOrRescheduleForRole(String role){
        if (role == null) return false;
        String r = role.trim().toUpperCase();

        return r.equals("ADMIN")
                || r.equals("RECEPTION");
    }
}
