package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "RideEaseSession";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_REMEMBERED_EMAIL = "remembered_email";
    private static final String KEY_REMEMBER_ME = "remember_me";

    private final SharedPreferences pref;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(String email) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USER_EMAIL, email);
        editor.apply();
    }

    public String getUserEmail() {
        return pref.getString(KEY_USER_EMAIL, "haseeb@rideease.com");
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void saveRememberedEmail(String email, boolean remember) {
        editor.putBoolean(KEY_REMEMBER_ME, remember);
        if (remember) {
            editor.putString(KEY_REMEMBERED_EMAIL, email);
        } else {
            editor.remove(KEY_REMEMBERED_EMAIL);
        }
        editor.apply();
    }

    public String getRememberedEmail() {
        return pref.getString(KEY_REMEMBERED_EMAIL, "");
    }

    public boolean isRememberMeChecked() {
        return pref.getBoolean(KEY_REMEMBER_ME, false);
    }

    public void logoutUser() {
        // Keep remembered email if user wants, or clear login state
        editor.putBoolean(KEY_IS_LOGGED_IN, false);
        editor.remove(KEY_USER_EMAIL);
        editor.apply();
    }
}
