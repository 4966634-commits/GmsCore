package com.heytap.accessory.misc.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import androidx.exifinterface.media.ExifInterface;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* loaded from: classes3.dex */
public class f {
    public static boolean a = true;
    public static final String b = "f";

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() {
        int i;
        UnsupportedEncodingException e;
        int length;
        StringBuilder sbA = com.heytap.accessory.base.objectpool.a.a();
        StringBuilder sbA2 = com.heytap.accessory.base.objectpool.a.a();
        try {
            try {
                com.heytap.accessory.base.logging.a.c(b, "Generating Peer ID for android version : " + PlatformUtils.sBuildVersion);
                String strB = b();
                if (strB != null) {
                    if (strB.length() != 0) {
                        i = 2;
                        try {
                            length = strB.length() < 16 ? strB.length() : 16;
                            sbA.append(strB);
                        } catch (UnsupportedEncodingException e2) {
                            e = e2;
                            com.heytap.accessory.base.logging.a.e(b, "generateUniqueId Exception:" + e);
                            sbA2.append(PlatformUtils.PEERID_PREFIX);
                            sbA2.append(a(i));
                            sbA2.append(sbA.toString().toUpperCase());
                            String string = sbA2.toString();
                            com.heytap.accessory.base.objectpool.a.a(sbA);
                            com.heytap.accessory.base.objectpool.a.a(sbA2);
                            return string;
                        }
                    } else {
                        i = 0;
                        length = 0;
                    }
                    int i2 = 31 - length;
                    if (i2 > 0) {
                        String string2 = UUID.nameUUIDFromBytes(String.valueOf(System.currentTimeMillis()).getBytes("UTF-8")).toString();
                        if (string2 != null) {
                            string2 = string2.replaceAll("-", "");
                        }
                        if (string2 != null) {
                            sbA.append((CharSequence) string2, 0, i2);
                        }
                    }
                }
            } catch (UnsupportedEncodingException e3) {
                i = 0;
                e = e3;
            }
            sbA2.append(PlatformUtils.PEERID_PREFIX);
            sbA2.append(a(i));
            sbA2.append(sbA.toString().toUpperCase());
            String string3 = sbA2.toString();
            com.heytap.accessory.base.objectpool.a.a(sbA);
            com.heytap.accessory.base.objectpool.a.a(sbA2);
            return string3;
        } catch (Throwable th) {
            com.heytap.accessory.base.objectpool.a.a(sbA);
            com.heytap.accessory.base.objectpool.a.a(sbA2);
            throw th;
        }
    }

    public static String b() {
        Context context = PlatformUtils.getContext();
        if (context != null) {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        }
        return null;
    }

    public static String c() {
        if (PlatformUtils.getContext() != null) {
            return PlatformUtils.getSharedPreferences(PlatformUtils.ACCESSORY_PREFS, 0).getString("uniqueId", null);
        }
        com.heytap.accessory.base.logging.a.e(b, "failed to retrieve uniqueId");
        return null;
    }

    public static void d() {
        a = "OPPO".compareToIgnoreCase(Build.BRAND) == 0 || "OPPO".compareToIgnoreCase(Build.MANUFACTURER) == 0;
    }

    public static boolean e() {
        if (PlatformUtils.getContext() == null) {
            com.heytap.accessory.base.logging.a.e(b, "failed to storeUniqueId ");
            return false;
        }
        SharedPreferences.Editor editorEdit = PlatformUtils.getSharedPreferences(PlatformUtils.ACCESSORY_PREFS, 0).edit();
        editorEdit.putString("uniqueId", PlatformUtils.sMyUniqueId);
        if (editorEdit.commit()) {
            com.heytap.accessory.base.logging.a.a(b, "UniqueId stored successfully ");
            return true;
        }
        com.heytap.accessory.base.logging.a.e(b, "failed to store UniqueId");
        return false;
    }

    public static String a(int i) {
        if (i == 0) {
            return "D";
        }
        if (i == 1) {
            return "C";
        }
        if (i == 2) {
            return "B";
        }
        if (i != 3) {
            return "Z";
        }
        return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    }
}
