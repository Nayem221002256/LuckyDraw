package com.example.luckydraw;

import android.content.Context;
import android.content.SharedPreferences;

public final class AuthManager {

    private static final String PREF_NAME = "luckydraw_auth";
    private static final String KEY_NAME = "name";
    private static final String KEY_IDENTIFIER = "identifier";
    private static final String KEY_PASSWORD = "password";

    private AuthManager() {
    }

    public static void register(Context context, String name, String identifier, String password) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        preferences.edit()
                .putString(KEY_NAME, safe(name))
                .putString(KEY_IDENTIFIER, safe(identifier))
                .putString(KEY_PASSWORD, safe(password))
                .apply();
    }

    public static boolean hasRegisteredUser(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return !safe(preferences.getString(KEY_IDENTIFIER, "")).isEmpty()
                && !safe(preferences.getString(KEY_PASSWORD, "")).isEmpty();
    }

    public static boolean validateLogin(Context context, String identifier, String password) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedIdentifier = safe(preferences.getString(KEY_IDENTIFIER, ""));
        String savedPassword = safe(preferences.getString(KEY_PASSWORD, ""));

        return savedIdentifier.equalsIgnoreCase(safe(identifier))
                && savedPassword.equals(safe(password));
    }

    public static boolean isIdentifierRegistered(Context context, String identifier) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedIdentifier = safe(preferences.getString(KEY_IDENTIFIER, ""));
        return savedIdentifier.equalsIgnoreCase(safe(identifier));
    }

    public static boolean isCorrectPassword(Context context, String password) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedPassword = safe(preferences.getString(KEY_PASSWORD, ""));
        return savedPassword.equals(safe(password));
    }

    public static boolean resetPassword(Context context, String identifier, String newPassword) {
        SharedPreferences preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String savedIdentifier = safe(preferences.getString(KEY_IDENTIFIER, ""));

        if (!savedIdentifier.equalsIgnoreCase(safe(identifier))) {
            return false;
        }

        preferences.edit().putString(KEY_PASSWORD, safe(newPassword)).apply();
        return true;
    }

    private static String safe(String value) {
        return value == null ? "" : value.trim();
    }
}
