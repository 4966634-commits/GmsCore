package ol0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.aiunit.vision.e7q;
import com.oplus.aiunit.vision.f7q;
import com.oplus.aiunit.vision.z6q;
import java.io.File;
import java.util.Locale;

/* loaded from: classes12.dex */
public class d {
    public static int a = 0;
    public static byte[] b = {111, 112, 112, 111};
    public static byte[] c = {67, 79, 76, 79, 82, 79, 83};
    public static byte[] d = {111, 110, 101, 112, 108, 117, 115};
    public static byte[] e = {72, 101, 121, 116, 97, 112};
    public static boolean f = false;

    public static int a(Context context, float f2) {
        if (context == null) {
            return 0;
        }
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String b(Context context) {
        int i = z6q.p;
        if (i > 0) {
            try {
                LogUtil.d("FbUtils", "Custom app name");
                return context.getString(i);
            } catch (Resources.NotFoundException e2) {
                LogUtil.e("FbUtils", "get App name from resId error: " + e2.getMessage());
            }
        }
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (PackageManager.NameNotFoundException e3) {
            LogUtil.e("FbUtils", "exceptionInfo：" + e3);
            return "";
        }
    }

    public static String c(Intent intent, String str) {
        try {
            return intent.getStringExtra(str);
        } catch (Exception e2) {
            LogUtil.e("FbUtils", " getStringFromIntent error " + e2.getMessage());
            return "";
        }
    }

    public static String d(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static String e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable th) {
            Log.e("FbUtils", "exceptionInfo:" + th);
            return str2;
        }
    }

    public static Locale f() {
        LocaleList localeList = LocaleList.getDefault();
        if (localeList != null && !localeList.isEmpty()) {
            return localeList.get(0);
        }
        LogUtil.e("FbUtils", "getNewLocal  LocaleList is null or empty");
        return Locale.getDefault();
    }

    public static void g(Context context, String str) {
        i(new File(context.getExternalFilesDir(null), Environment.DIRECTORY_DOCUMENTS + str));
    }

    public static void h(View view, Drawable drawable) {
        Drawable background = view.getBackground();
        if (background != null && drawable != background) {
            try {
                view.getBackground().setCallback(null);
            } catch (Exception unused) {
                LogUtil.e("FbUtils", "FeedbackDialogFragment bg drawable Exception");
            }
        }
        view.setBackground(drawable);
    }

    public static void i(File file) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        i(file2);
                    } else {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }

    public static void j(boolean z, WebView webView) {
        if (webView == null || webView.getSettings() == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (z) {
                webView.getSettings().setAlgorithmicDarkeningAllowed(true);
                return;
            } else {
                webView.getSettings().setAlgorithmicDarkeningAllowed(false);
                return;
            }
        }
        if (z) {
            webView.getSettings().setForceDark(2);
        } else {
            webView.getSettings().setForceDark(0);
        }
    }

    public static boolean k(Intent intent, String str, boolean z) {
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Exception e2) {
            LogUtil.e("FbUtils", " getBooleanFromIntent error " + e2.getMessage());
            return z;
        }
    }

    public static String m(Context context) throws PackageManager.NameNotFoundException {
        if (context == null || TextUtils.isEmpty("com.google.android.documentsui")) {
            return "com.android.documentsui";
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.documentsui", 8192);
            if (applicationInfo == null) {
                return "com.android.documentsui";
            }
            LogUtil.d("FbUtils", "doc package -> " + applicationInfo.packageName);
            return "com.google.android.documentsui";
        } catch (PackageManager.NameNotFoundException e2) {
            LogUtil.e("FbUtils", "getPackageManager failed", e2);
            return "com.android.documentsui";
        }
    }

    public static boolean n() {
        String strE = e("persist.sys.oem.region", "NOTHING");
        String strE2 = e(e7q.a, "NOTHING");
        if (strE2.equals("NOTHING")) {
            strE2 = e("persist.sys.oplus.region", "NOTHING");
        }
        boolean zEquals = "NOTHING".equals(strE2);
        boolean zEquals2 = "NOTHING".equals(strE);
        if (zEquals ^ zEquals2) {
            if (zEquals2) {
                if (!"CN".equals(strE2)) {
                    return true;
                }
            } else if (!"CN".equals(strE)) {
                return true;
            }
        }
        return false;
    }

    public static boolean o() {
        int i = z6q.j;
        LogUtil.d("FbUtils", " isNightMode ,mode = " + i);
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            String str = f7q.a;
            if ((Resources.getSystem().getConfiguration().uiMode & 48) == 32) {
                return true;
            }
        }
        return false;
    }

    public static boolean p(Context context) {
        return Build.VERSION.SDK_INT <= 30 ? Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) == 2 || Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) == 3 : Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0) == 2;
    }
}
