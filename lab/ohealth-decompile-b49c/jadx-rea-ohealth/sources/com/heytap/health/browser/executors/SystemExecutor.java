package com.heytap.health.browser.executors;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.heytap.health.core.webservice.js.IJsExecutor;
import com.heytap.health.core.webservice.js.JsResult;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.platform.account.webview.constant.Constants;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public final class SystemExecutor extends IJsExecutor {
    public static final String TAG = "SystemExecutor";

    private String getBrand() {
        StringBuilder sb = new StringBuilder();
        sb.append("getBrand: ");
        String str = Build.MANUFACTURER;
        sb.append(str);
        f2b.c(TAG, sb.toString());
        return str.toLowerCase();
    }

    private String getLocale(Context context) {
        Locale locale = Locale.ENGLISH;
        LocaleList locales = context.getApplicationContext().getResources().getConfiguration().getLocales();
        if (locales != null && locales.size() > 0) {
            locale = locales.get(0);
        }
        return locale.getLanguage() + "-" + locale.getCountry();
    }

    private String getPackageName(Context context) {
        return context.getPackageName();
    }

    private String getPhoneInfo(Context context) throws NumberFormatException {
        int i = Integer.parseInt(Build.VERSION.RELEASE.split("\\.")[0]);
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        long blockSizeLong = (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong()) / 1024;
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
        double d = (r3.totalMem * 1.0d) / 1024.0d;
        int iE = oth.e(context);
        int iD = oth.d(context);
        if (context instanceof Activity) {
            Point point = new Point();
            ((Activity) context).getWindowManager().getDefaultDisplay().getRealSize(point);
            int i2 = point.x;
            iD = point.y;
            f2b.o(TAG, "after screenWidth:" + i2 + ",height:" + iD);
            iE = i2;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("availableRom", Long.valueOf(blockSizeLong));
        jsonObject.addProperty("screenWidth", Integer.valueOf(iE));
        jsonObject.addProperty("screenHeight", Integer.valueOf(iD));
        jsonObject.addProperty("totalMemory", Double.valueOf(d));
        jsonObject.addProperty("systemVersion", Integer.valueOf(i));
        f2b.o(TAG, "getPhoneInfo" + jsonObject.toString());
        return jsonObject.toString();
    }

    private boolean isDarkMode(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }

    private void launchApp(Context context, String str, String str2, String str3, String str4) {
        f2b.o(TAG, "launchApp---packageName: " + str + ", action: " + str2 + ", params: " + str3 + ",clsName: " + str4);
        Intent intent = new Intent();
        intent.setPackage(TextUtils.isEmpty(str) ? context.getPackageName() : str);
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        intent.setAction(str2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str4)) {
            intent.setClassName(str, str4);
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                JsonElement jsonElement = new JsonParser().parse(str3);
                if (jsonElement != null && jsonElement.isJsonObject()) {
                    for (String str5 : jsonElement.getAsJsonObject().keySet()) {
                        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement.getAsJsonObject().get(str5);
                        if (jsonPrimitive.isNumber()) {
                            Number asNumber = jsonPrimitive.getAsNumber();
                            int iIntValue = asNumber.intValue();
                            long jLongValue = asNumber.longValue();
                            double dDoubleValue = asNumber.doubleValue();
                            if (dDoubleValue != jLongValue) {
                                intent.putExtra(str5, dDoubleValue);
                            } else if (jLongValue != iIntValue) {
                                intent.putExtra(str5, jLongValue);
                            } else {
                                intent.putExtra(str5, iIntValue);
                            }
                        } else if (jsonPrimitive.isBoolean()) {
                            intent.putExtra(str5, jsonPrimitive.getAsBoolean());
                        } else {
                            intent.putExtra(str5, jsonPrimitive.getAsString());
                        }
                    }
                }
            } catch (Exception e) {
                f2b.o(TAG, "Exception: " + e.getMessage());
            }
        }
        try {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            f2b.o(TAG, "Exception: " + e2.getMessage());
        }
    }

    private void openInBrowser(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        ComponentName componentNameResolveActivity = intent.resolveActivity(context.getPackageManager());
        if (componentNameResolveActivity != null) {
            intent.setComponent(componentNameResolveActivity);
        }
        context.startActivity(intent);
    }

    private void openSystemNotificationSetting(Context context) {
        try {
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra(NotificationCompat.EXTRA_CHANNEL_ID, context.getApplicationInfo().uid);
            context.startActivity(intent);
        } catch (Exception e) {
            f2b.g(TAG, "openSystemNotificationSetting error:" + e.getMessage());
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts("package", context.getPackageName(), null));
            context.startActivity(intent2);
        }
    }

    private void openSystemTimeSetting(Context context) {
        Intent intent = new Intent("android.settings.DATE_SETTINGS");
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.core.webservice.js.IJsExecutor
    public JsResult onMethodCall(Context context, String str, String str2) {
        JsonObject asJsonObject;
        f2b.o(TAG, "method: " + str + ",param: " + str2);
        try {
            asJsonObject = !TextUtils.isEmpty(str2) ? new JsonParser().parse(str2).getAsJsonObject() : null;
        } catch (Exception e) {
            f2b.c(TAG, "Exception: " + e.getMessage());
        }
        if ("getPackageName".equals(str)) {
            return JsResult.result(true, getPackageName(context));
        }
        if ("getLocale".equals(str)) {
            return JsResult.result(getLocale(context));
        }
        if ("isDarkMode".equals(str)) {
            return JsResult.result(String.valueOf(isDarkMode(context)));
        }
        if ("onOpenSystemTimeSetting".equals(str)) {
            openSystemTimeSetting(context);
            return JsResult.NO_RESULT;
        }
        if ("openInBrowser".equals(str)) {
            if (asJsonObject != null) {
                openInBrowser(context, asJsonObject.get(Constants.KEY_WEB_URL).getAsString());
            }
            return JsResult.NO_RESULT;
        }
        if ("onOpenSystemNotificationSetting".equals(str)) {
            openSystemNotificationSetting(context);
            return JsResult.NO_RESULT;
        }
        if ("openAppStore".equals(str)) {
            return JsResult.NO_RESULT;
        }
        if ("hasNotificationPermission".equals(str)) {
            f2b.n("hasNotificationPermission");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("res", Boolean.valueOf(NotificationManagerCompat.from(context).areNotificationsEnabled()));
            return JsResult.result(jsonObject.toString());
        }
        if (str.equals("hasAppInstalled")) {
            boolean zA = al0.a(asJsonObject.get("packageName").getAsString());
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("res", Boolean.valueOf(zA));
            return JsResult.result(jsonObject2.toString());
        }
        if (str.equals("launchApp")) {
            al0.b(asJsonObject.get("packageName").getAsString());
            return JsResult.NO_RESULT;
        }
        if ("getTimeZone".equals(str)) {
            return JsResult.result(TimeZone.getDefault().getDisplayName(false, 0));
        }
        if ("getBrand".equals(str)) {
            return JsResult.result(getBrand());
        }
        if ("goAccessibilitySettings".equals(str)) {
            context.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
            return JsResult.NO_RESULT;
        }
        if ("launchApp".equals(str)) {
            launchApp(context, asJsonObject.get("packageName").getAsString(), asJsonObject.get(com.heytap.accessory.constant.Constants.EXTRA_INTENT_ACTION).getAsString(), asJsonObject.get(com.heytap.accessory.constant.Constants.EXTRA_PARAMS).getAsString(), asJsonObject.get("clsName").getAsString());
            return JsResult.NO_RESULT;
        }
        if (!"setOrientation".equals(str)) {
            if ("getPhoneInfo".equals(str)) {
                return JsResult.result(true, getPhoneInfo(context));
            }
            return JsResult.NOT_INVOKED;
        }
        int asInt = asJsonObject.get("orientation").getAsInt();
        if ((context instanceof Activity) && (asInt == 0 || asInt == 1)) {
            ((Activity) context).setRequestedOrientation(asInt);
        }
        return JsResult.NO_RESULT;
    }
}
