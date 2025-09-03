package com.hospital.appointments.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class JwtUtil {

    /**
     * Extracts the 'role' field from a JWT without verifying the signature.
     */
    public static String extractRole(String token) {
        try {
            // Split JWT into 3 parts
            String[] parts = token.split("\\.");
            if (parts.length < 2) {
                return null; // Invalid JWT format
            }

            // Decode payload
            String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);

            // Very basic role extraction without JSON library
            String search = "\"role\":\"";
            int start = payloadJson.indexOf(search);
            if (start == -1) return null;
            start += search.length();
            int end = payloadJson.indexOf("\"", start);
            if (end == -1) return null;

            return payloadJson.substring(start, end);
        } catch (Exception e) {
            return null;
        }
    }
}
