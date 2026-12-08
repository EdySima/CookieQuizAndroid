package com.example.cookiequiz;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.TextView;

import androidx.annotation.IdRes;

public class CookieManager {
    private static final String PREFS_NAME = "cookiequiz_prefs";
    private static final String KEY_TOTAL_COOKIES = "total_cookies";
    private static final int INITIAL_COOKIES = 50;

    private CookieManager() {
    }

    public static void initCookiesIfNeeded(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        if (!prefs.contains(KEY_TOTAL_COOKIES)) {
            prefs.edit().putInt(KEY_TOTAL_COOKIES, INITIAL_COOKIES).apply();
        }
    }

    public static int getTotalCookies(Context context) {
        initCookiesIfNeeded(context);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getInt(KEY_TOTAL_COOKIES, INITIAL_COOKIES);
    }

    public static void addCookies(Context context, int cookiesToAdd) {
        if (cookiesToAdd <= 0) {
            return;
        }
        int currentTotal = getTotalCookies(context);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt(KEY_TOTAL_COOKIES, currentTotal + cookiesToAdd).apply();
    }

    public static void refreshCookieCount(Activity activity, @IdRes int textViewId) {
        if (activity == null) {
            return;
        }
        TextView cookieTextView = activity.findViewById(textViewId);
        if (cookieTextView != null) {
            cookieTextView.setText(String.valueOf(getTotalCookies(activity)));
        }
    }
}