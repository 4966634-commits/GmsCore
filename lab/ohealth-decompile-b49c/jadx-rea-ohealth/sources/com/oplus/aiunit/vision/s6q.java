package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.location.LocationManager;
import android.net.Uri;
import android.provider.Contacts;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.text.TextUtils;
import com.lifesense.plugin.ble.device.ancs.NAccessService;
import com.lifesense.plugin.ble.device.ancs.NotificationService;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class s6q {
    public static Uri a = Uri.parse("content://sms/");

    public static ni0 a(Context context) {
        ni0 ni0Var = new ni0();
        ni0Var.f(b(context, NotificationService.class.getName()));
        ni0Var.d(f(context));
        ni0Var.e(NotificationService.d());
        ni0Var.c(NAccessService.b());
        return ni0Var;
    }

    public static boolean b(Context context, String str) throws SecurityException {
        if (context != null && str != null) {
            try {
                List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) context.getSystemService("activity")).getRunningServices(Integer.MAX_VALUE);
                if (runningServices != null && runningServices.size() > 0) {
                    Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                    while (it.hasNext()) {
                        if (it.next().service.getClassName().toString().equals(str)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean c(Context context) {
        if (d(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return ((LocationManager) context.getSystemService("location")).isProviderEnabled("gps");
        }
        return false;
    }

    public static boolean d(Context context, String str) {
        if (context != null) {
            try {
                if (context.getPackageManager() != null && context.getPackageName() != null && str != null) {
                    PackageManager packageManager = context.getPackageManager();
                    String[] strArr = packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
                    if (strArr != null && strArr.length != 0) {
                        for (String str2 : strArr) {
                            if (str.equalsIgnoreCase(str2) && packageManager.checkPermission(str2, context.getPackageName()) == 0) {
                                return true;
                            }
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static String e(Context context, String str) {
        Cursor cursorQuery;
        if (context == null) {
            return str;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String[] strArr = {"_id", "display_name"};
        try {
            try {
                cursorQuery = contentResolver.query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), strArr, null, null, null);
            } catch (Exception unused) {
                cursorQuery = null;
            }
        } catch (Exception unused2) {
            cursorQuery = contentResolver.query(Uri.withAppendedPath(Contacts.Phones.CONTENT_FILTER_URL, Uri.encode(str)), strArr, null, null, null);
        }
        String string = "";
        if (cursorQuery != null) {
            if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(1);
            }
            cursorQuery.close();
        }
        return string;
    }

    public static boolean f(Context context) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String packageName = context.getPackageName();
        if (contentResolver != null && packageName != null) {
            try {
                if (packageName.length() != 0) {
                    String string = Settings.Secure.getString(contentResolver, "enabled_notification_listeners");
                    if (!TextUtils.isEmpty(string)) {
                        if (string.contains(packageName)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean g(Context context) {
        return b(context, NotificationService.class.getName()) && NotificationService.d();
    }

    public static boolean h(Context context) {
        if (context == null) {
            return false;
        }
        return ((LocationManager) context.getSystemService("location")).isProviderEnabled("gps");
    }

    public static boolean i(Context context) {
        try {
            return d(context, "android.permission.ACCESS_FINE_LOCATION");
        } catch (Exception e) {
            x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Program_Exception, true, "failed to get fine location permission,has exception:" + e.toString(), null);
            return false;
        }
    }

    public static String j(Context context) {
        return "gpsStatus=" + h(context) + "; locationPermission=" + i(context);
    }
}
