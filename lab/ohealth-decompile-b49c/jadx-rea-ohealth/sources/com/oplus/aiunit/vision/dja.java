package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;

/* loaded from: classes10.dex */
public final class dja {
    public static final String[] a = {"http://", "https://", "//", "javascript:", "file:", "data:", "\\", ".."};

    public static boolean a(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException | IllegalArgumentException unused) {
            return str;
        }
    }

    public static boolean c(String str) {
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '%') {
                int i2 = i + 2;
                if (i2 >= str.length() || Character.digit(str.charAt(i + 1), 16) < 0 || Character.digit(str.charAt(i2), 16) < 0) {
                    return false;
                }
                i = i2;
            }
            i++;
        }
        return true;
    }

    public static boolean d(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !a(str) && c(str)) {
            try {
                URL url = new URL(str);
                URL url2 = new URL(str2);
                if ("https".equalsIgnoreCase(url.getProtocol()) && !TextUtils.isEmpty(url.getHost())) {
                    if (url.getHost().equalsIgnoreCase(url2.getHost())) {
                        return true;
                    }
                }
            } catch (MalformedURLException unused) {
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str.trim())) {
            int i = 0;
            while (i <= 3 && f(str)) {
                String strB = b(str);
                if (str.equals(strB)) {
                    return true;
                }
                if (i == 3) {
                    return false;
                }
                i++;
                str = strB;
            }
            return false;
        }
        return false;
    }

    public static boolean f(String str) {
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.startsWith("/")) {
            return false;
        }
        for (String str2 : a) {
            if (lowerCase.contains(str2)) {
                return false;
            }
        }
        int iIndexOf = lowerCase.indexOf(63);
        int iIndexOf2 = lowerCase.indexOf(35);
        int length = lowerCase.length();
        if (iIndexOf < 0) {
            iIndexOf = length;
        }
        if (iIndexOf2 < 0 || iIndexOf2 >= iIndexOf) {
            iIndexOf2 = iIndexOf;
        }
        return !lowerCase.substring(0, iIndexOf2).contains(":");
    }
}
