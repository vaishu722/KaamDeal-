package com.runtime.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class SignUpPage {

    private static final String API_KEY = "AIzaSyCs31KpkGr9cKQdDSZIuHbVuPH6bMxDOgE";

    // ✅ Sign up user using Firebase Authentication
    public static boolean signUpWithEmailAndPassword(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
                email, password
            );

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes());
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                return true; // ✅ Sign-up successful
            } else {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        System.out.println("SignUp Error: " + line);
                    }
                }
                return false;
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // ✅ Check if user already exists — using ONLY email
    public static boolean userExists(String email) {
        try {
            // Try to fetch user by email using Firebase sign-in endpoint with a dummy password
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // Dummy password (won’t succeed, but will tell if user exists)
            String payload = String.format(
                "{\"email\":\"%s\",\"password\":\"fakePassword123\",\"returnSecureToken\":true}",
                email
            );

            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes());
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                return true; // Unexpected, but email exists and fake password matched
            } else {
                // Analyze Firebase error response
                StringBuilder errorResponse = new StringBuilder();
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        errorResponse.append(line);
                    }
                }

                String jsonResponse = errorResponse.toString();
                System.out.println("Firebase Response: " + jsonResponse);

                if (jsonResponse.contains("EMAIL_NOT_FOUND")) {
                    return false; // Email does not exist
                } else {
                    return true; // Email exists but password is wrong — still means user exists
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            return false; // Assume user does not exist if error occurs
        }
    }

    public static boolean createNewUser(String name, String email, String password, String role) {
        // Add user profile to DataStore
        try {
            com.runtime.dao.DataStore dataStore = com.runtime.dao.DataStore.getInstance();
            com.runtime.model.User newUser = new com.runtime.model.User();
            newUser.setName(name);
            newUser.setEmail(email);
            newUser.setRole(role);
            // You may want to set other fields as needed
            dataStore.addUserProfile(newUser);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
