package com.customer.feedback.sdk.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.c7q;
import com.oplus.aiunit.vision.e7q;
import com.oplus.aiunit.vision.f7q;
import com.oplus.aiunit.vision.t7q;
import com.oplus.aiunit.vision.v7q;
import com.oplus.aiunit.vision.z6q;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import ol0.d;
import ol0.k;

/* loaded from: classes9.dex */
public class HeaderInfoHelper {
    private static String APP_CODE = null;
    private static final int BUILD_DISPLAY_SPLIT_SIZE = 3;
    public static final boolean IS_BASE64 = false;
    private static final String PRODUCT_EXP_VERSION = "ro.vendor.oplus.exp.version";
    public static final String RO_BUILD_ID = "ro.build.display.id";
    private static final String SDK_VERSION = "14.0.6";
    public static final String SYS_BUILD_ID = "sys.build.display.id";
    private static final String TAG = "HeaderInfoHelper";

    public static String getAppCode(Context context) {
        String str = APP_CODE;
        if (str != null && !TextUtils.isEmpty(str) && !APP_CODE.equals("0") && !APP_CODE.equals("")) {
            return specCode(APP_CODE);
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                int i = bundle.getInt("feedback_product_code");
                if (i == 0) {
                    i = bundle.getInt("upgrade_product_code");
                }
                return specCode(i);
            }
            try {
                throw new Exception("You should set meta-data with upgrade_product_code first ");
            } catch (Exception e) {
                LogUtil.e(TAG, "exceptionInfo：" + e);
                return "0";
            }
        } catch (PackageManager.NameNotFoundException e2) {
            LogUtil.e(TAG, "exceptionInfo：" + e2);
        }
    }

    public static String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    private static String getBuildNumber(String str) {
        String str2 = Build.DISPLAY;
        boolean zEquals = TextUtils.equals(str, "CN");
        if (zEquals) {
            String strE = d.e(PRODUCT_EXP_VERSION, "");
            if (!TextUtils.isEmpty(strE)) {
                return strE;
            }
        }
        String strE2 = d.e("ro.build.time.fix", "");
        if (!TextUtils.isEmpty(strE2)) {
            return strE2;
        }
        String strE3 = d.e(SYS_BUILD_ID, null);
        if (!TextUtils.isEmpty(strE3)) {
            return strE3;
        }
        if (zEquals) {
            String[] strArrSplit = str2.split("_");
            if (strArrSplit.length >= 3) {
                if (TextUtils.equals(str, "MX")) {
                    return strArrSplit[0] + "_" + strArrSplit[1];
                }
                String str3 = String.format("%s_%s_%s", strArrSplit[0], strArrSplit[1], strArrSplit[2]);
                if (strArrSplit.length <= 3) {
                    return str3;
                }
                return str3 + "_" + strArrSplit[3];
            }
        }
        return str2;
    }

    public static String getCommonLanguage(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        if (str.startsWith("ar")) {
            return "ar_EG";
        }
        if (TextUtils.isEmpty(str) || !str.contains("#")) {
            return str;
        }
        if (str.startsWith("zh") || str.startsWith("yue")) {
            str2 = "zh_CN";
            if (!str.contains("Hans") && str.contains("Hant")) {
                str2 = str.contains("TW") ? "zh_TW" : "zh_HK";
            }
        } else {
            str2 = str;
        }
        LogUtil.d(TAG, "getCommonLanguage -> " + str + " | " + str2);
        return str2;
    }

    public static String getCountry(Context context) {
        return Locale.getDefault().getCountry();
    }

    private static String getEncryptString(String str) {
        return TextUtils.isEmpty(str) ? str : " not empty";
    }

    public static String getFirmwareVersion(Context context) {
        return Build.DISPLAY;
    }

    public static Map<String, String> getHeader(Context context, boolean z) {
        return getHeader(context);
    }

    public static String getIAdd() {
        return "empty";
    }

    public static String getLanguage(Context context) {
        return d.f() == null ? "" : d.f().toString();
    }

    public static String getModel() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str : "";
    }

    public static String getNetType(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                String strTrim = activeNetworkInfo.getTypeName().toLowerCase().trim();
                if (strTrim != null && strTrim.equals("mobile")) {
                    strTrim = activeNetworkInfo.getExtraInfo().toLowerCase();
                }
                return strTrim == null ? AbstractJsonLexerKt.NULL : strTrim;
            }
        } catch (Exception e) {
            LogUtil.e(TAG, "exceptionInfo：" + e);
        }
        return AbstractJsonLexerKt.NULL;
    }

    public static String getRegion(Context context) {
        try {
            String strE = d.e("persist.sys.oem.region", "NOTHING");
            String strE2 = d.e(e7q.a, "NOTHING");
            if (strE2.equals("NOTHING")) {
                strE2 = d.e("persist.sys.oplus.region", "NOTHING");
            }
            boolean zEquals = "NOTHING".equals(strE2);
            boolean zEquals2 = "NOTHING".equals(strE);
            return zEquals ^ zEquals2 ? zEquals2 ? strE2 : strE : "CN";
        } catch (Exception e) {
            LogUtil.e(TAG, "exceptionInfo：" + e);
            return "CN";
        }
    }

    public static String getRomVersion() {
        String str = Build.VERSION.RELEASE;
        return !TextUtils.isEmpty(str) ? str : "";
    }

    public static String getSdkVersion(Context context) {
        return SDK_VERSION;
    }

    public static String getStandardLanguage(Context context, String str) throws Resources.NotFoundException {
        if ("bo_CN".equalsIgnoreCase(str)) {
            return str;
        }
        String string = "";
        try {
            int identifier = context.getResources().getIdentifier("language_values_exam", TypedValues.Custom.S_STRING, "oplus");
            if (identifier > 0) {
                string = context.getResources().getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    return string.replace("-", "_");
                }
            }
            return string;
        } catch (Exception e) {
            LogUtil.w(TAG, "get standard language mark failed: " + e.getMessage());
            return string;
        }
    }

    public static String getSysBuildID() {
        String strE = d.e(SYS_BUILD_ID, "");
        if (TextUtils.isEmpty(strE)) {
            strE = d.e(RO_BUILD_ID, "");
        }
        try {
            if (strE.length() > 31) {
                return strE.substring(0, 31);
            }
        } catch (Exception e) {
            LogUtil.e(TAG, "catch exception when split string:" + e.getMessage());
        }
        return strE;
    }

    public static String getTimezone() {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ZZZZ");
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(Calendar.getInstance().getTime());
    }

    public static String getVersion() {
        if (TextUtils.isEmpty(t7q.a)) {
            String strA = f7q.a("ro.build.version.oplusrom", "");
            if (TextUtils.isEmpty(strA)) {
                strA = f7q.a(f7q.a, "");
            }
            return strA == null ? "" : strA;
        }
        return ExifInterface.GPS_MEASUREMENT_INTERRUPTED + t7q.a;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private static String intIP2StringIP(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static void setAppCode(String str) {
        APP_CODE = str;
    }

    private static String specCode(int i) {
        return specCode(String.valueOf(i));
    }

    public static Map<String, String> getHeader(Context context) throws Resources.NotFoundException {
        HashMap map = new HashMap();
        String str = z6q.r;
        String appCode = getAppCode(context);
        String appVersion = TextUtils.isEmpty(z6q.l) ? getAppVersion(context) : z6q.l;
        String model = getModel();
        String romVersion = getRomVersion();
        String version = getVersion();
        String region = getRegion(context);
        String language = getLanguage(context);
        String standardLanguage = getStandardLanguage(context, language);
        String country = getCountry(context);
        String sdkVersion = getSdkVersion(context);
        String firmwareVersion = getFirmwareVersion(context);
        String netType = getNetType(context);
        String iAdd = getIAdd();
        String str2 = z6q.i;
        String str3 = z6q.h;
        String str4 = c7q.b;
        String str5 = z6q.q;
        String sysBuildID = getSysBuildID();
        String buildNumber = getBuildNumber(region);
        String str6 = z6q.C;
        String strValueOf = String.valueOf(v7q.b() ? 1 : 0);
        map.put("FB-PC", d.d(appCode));
        map.put("FB-PV", d.d(appVersion));
        map.put("FB-PVC", String.valueOf(getVersionCode(context)));
        map.put("FB-SVC", String.valueOf(14000006));
        try {
            map.put("FB-IMEI", URLEncoder.encode(k.a(context, str), "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            LogUtil.e(TAG, "IMEI  encode error-> " + e.getMessage());
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("FB-VAID", d.d(str));
        }
        map.put("FB-MODEL", d.d(model));
        map.put("FB-VERSION", d.d(romVersion));
        StringBuilder sb = new StringBuilder();
        sb.append("FB-");
        byte[] bArr = d.c;
        sb.append(new String(new byte[]{bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5], bArr[6]}, StandardCharsets.UTF_8));
        map.put(sb.toString(), d.d(version));
        map.put("FB-WIDTH", d.d("320"));
        map.put("FB-OPERATOR", d.d(""));
        map.put("FB-IP", d.d(iAdd));
        map.put("FB-APPNAME", d.d(str6));
        map.put("FB-REGION", d.d(region));
        map.put("FB-LANGUAGE", getCommonLanguage(language));
        map.put("FB-SLANGUAGE", getCommonLanguage(standardLanguage));
        map.put("FB-COUNTRY", d.d(country));
        map.put("FB-TIMEZONE", d.d(getTimezone()));
        map.put("FB-BRAND", d.d(getBrand()));
        map.put("FB-FIRMWARE", d.d(firmwareVersion));
        map.put("FB-NETTYPE", d.d(netType));
        map.put("FB-UID", d.d(str2));
        map.put("FB-UNAME", d.d(str3));
        map.put("FB-ENCODE", "0");
        map.put("FB-SDKVER", sdkVersion);
        map.put("FB-RESTURL", str4);
        map.put("FB-MULTIAPPFLAG", str5);
        try {
            map.put("FB-SYSBUILDID", URLEncoder.encode(k.a(context, sysBuildID), "UTF-8"));
        } catch (UnsupportedEncodingException e2) {
            LogUtil.e(TAG, "SYSBUILDID  encode error-> " + e2.getMessage());
        }
        map.put("FB-PRODUCTVER", buildNumber);
        map.put("FB-SUPPORT_LOGKIT", strValueOf);
        LogUtil.v(TAG, "\nFB-PC=" + appCode + "\nFB-PV=" + appVersion + "\nFB-SVC=14000006\nFB-DEVICE=" + getEncryptString(str) + "\nFB-VID=" + getEncryptString(str) + "\nFB-MODEL=" + model + "\nFB-VERSION=" + romVersion + "\nFB-OsVERSION=" + version + "\nFB-WIDTH=320\nFB-OPERATOR=\nFB-IADD=" + getEncryptString(iAdd) + "\nFB-Region=" + region + "\nFB-Language=" + language + "\nFB-SLanguage=" + standardLanguage + "\nFB-CT=" + country + "\nFB-TIMEZONE=" + getTimezone() + "\nFB-BRAND=" + getBrand() + "\nFB-FIRMWARE=" + firmwareVersion + "\nFB-NETTYPE=" + netType + "\nFB-UID=" + getEncryptString(str2) + "\nFB-UNAME=" + str3 + "\nFB-SDKVER=" + sdkVersion + "\nFB-SYSBUILDID=" + sysBuildID + "\nFB-MULTIAPPFLAG=" + str5 + "\nFB-RESTURL=" + str4 + "\nFB-PRODUCTVER" + buildNumber + "\nFB-SUPPORT_LOGKIT" + strValueOf);
        return map;
    }

    private static String specCode(String str) {
        str.getClass();
        switch (str) {
            case "1":
                return "001";
            case "2":
                return "002";
            case "3":
                return "003";
            case "4":
                return "004";
            default:
                return str + "";
        }
    }
}
