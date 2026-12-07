package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeMap;

/* loaded from: classes12.dex */
public class vy6 extends l6a {
    public static final String[] i;
    public static final String[] j;
    public static final String[] k;
    public static final String[] l;
    public static final String[] m = {"/ueventd.android_x86.rc", "/init.android_x86.rc", "/fstab.android_x86"};
    public static final String[] n;
    public static final String[] o;
    public static final String[] p;
    public static final TreeMap<String, String[]> q;
    public static final String[] r;
    public boolean a = false;
    public String b = "";
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public int h = 0;

    static {
        String[] strArr = {"/system/bin/ludashi-prop", "/system/etc/init.ludashi.sh"};
        i = strArr;
        String[] strArr2 = {"/system/etc/mumu-configs/device-prop-configs/mumu.config"};
        j = strArr2;
        String[] strArr3 = {"/system/etc/init.tiantian.sh", "/system/lib/egl/libEGL_tiantianVM.so", "/system/lib/egl/libGLESv1_CM_tiantianVM.so", "/system/lib/egl/libGLESv2_tiantianVM.so"};
        k = strArr3;
        String[] strArr4 = {"/system/bin/nox-prop", "/system/bin/nox-vbox-sf", "/system/bin/noxd", "/system/lib/libnoxd.so", "/system/app/Helper/NoxHelp_zh.apk", "/data/property/persist.nox.model"};
        l = strArr4;
        String[] strArr5 = {"/system/bin/droid4x", "/system/bin/droid4x-prop", "/system/bin/droid4x-vbox-sf", "/system/bin/droid4x_setprop"};
        n = strArr5;
        String[] strArr6 = {"/data/misc/profiles/cur/0/com.microvirt.memuime", "/data/misc/profiles/ref/com.microvirt.memuime"};
        o = strArr6;
        String[] strArr7 = {"/system/lib/egl/libEGL_tencent.so", "/system/lib/egl/libGLESv2_tencent.so", "/system/lib64/egl/libEGL_tencent.so", "/system/lib64/egl/libGLESv2_tencent.so"};
        p = strArr7;
        TreeMap<String, String[]> treeMap = new TreeMap<>();
        q = treeMap;
        treeMap.put("LUDASHI", strArr);
        treeMap.put("MUMU", strArr2);
        treeMap.put("TIANTIAN", strArr3);
        treeMap.put("NOX", strArr4);
        treeMap.put("DROID4X", strArr5);
        treeMap.put("MEMU", strArr6);
        treeMap.put("TENCENT", strArr7);
        r = new String[]{"ZGUucm9idi5hbmRyb2lkLnhwb3NlZC5pbnN0YWxsZXI=\n", "Y29tLnNhdXJpay5zdWJzdHJhdGU=\n"};
    }

    public static boolean d(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(File file, String[] strArr) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (d(strArr, file2.getPath())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public boolean b(Context context) throws Exception {
        k(context);
        m(context);
        h(context);
        i(context);
        g(context);
        l(context);
        f(context);
        j(context);
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public void c(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("isRoot", Boolean.valueOf(this.a));
        jsonObject2.addProperty("isVirtual", Boolean.valueOf(this.f));
        jsonObject2.addProperty("vmApp", this.b);
        jsonObject2.addProperty("hookFrame", Boolean.valueOf(this.c));
        jsonObject2.addProperty("hookMethods", Boolean.valueOf(this.d));
        jsonObject2.addProperty("isFileExist", Boolean.valueOf(this.e));
        jsonObject2.addProperty("OSisDebuggable", Boolean.valueOf(this.g));
        jsonObject2.addProperty("roSecure", Integer.valueOf(this.h));
        jsonObject.add("EnvInfo", jsonObject2);
    }

    public final void f(Context context) {
        this.g = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    public final void g(Context context) throws IOException {
        try {
            Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), "utf-8"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    stringBuffer.append(line);
                }
            }
            bufferedReader.close();
            String lowerCase = stringBuffer.toString().toLowerCase();
            if (lowerCase.contains("intel")) {
                this.e = true;
                return;
            }
            if (lowerCase.contains("amd")) {
                this.e = true;
                return;
            }
            String str = Build.PRODUCT;
            if (!str.contains("sdk") && !str.contains("sdk_x86") && !str.contains("sdk_google") && !str.contains("Andy") && !str.contains("Droid4X") && !str.contains("nox") && !str.contains("vbox86p")) {
                String str2 = Build.MANUFACTURER;
                if (!str2.equals("Genymotion") && !str2.contains("Andy") && !str2.contains("nox") && !str2.contains("TiantianVM")) {
                    if (Build.BRAND.contains("Andy")) {
                        this.e = true;
                        return;
                    }
                    String str3 = Build.DEVICE;
                    if (!str3.contains("Andy") && !str3.contains("Droid4X") && !str3.contains("nox") && !str3.contains("vbox86p")) {
                        String str4 = Build.MODEL;
                        if (!str4.contains("Emulator") && !str4.equals("google_sdk") && !str4.contains("Droid4X") && !str4.contains("TiantianVM") && !str4.contains("Andy") && !str4.equals("Android SDK built for x86_64") && !str4.equals("Android SDK built for x86")) {
                            String str5 = Build.HARDWARE;
                            if (!str5.equals("vbox86") && !str5.contains("nox") && !str5.contains("ttVM_x86")) {
                                String str6 = Build.FINGERPRINT;
                                if (str6.contains("generic/sdk/generic") || str6.contains("generic_x86/sdk_x86/generic_x86") || str6.contains("Andy") || str6.contains("ttVM_Hdragon") || str6.contains("generic/google_sdk/generic") || str6.contains("vbox86p") || str6.contains("generic/vbox86p/vbox86p")) {
                                    this.e = true;
                                    return;
                                }
                                return;
                            }
                            this.e = true;
                            return;
                        }
                        this.e = true;
                        return;
                    }
                    this.e = true;
                    return;
                }
                this.e = true;
                return;
            }
            this.e = true;
        } catch (Exception e) {
            x1b.b(e.toString());
        }
    }

    public final void h(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getPackageManager();
        for (String str : r) {
            try {
                packageManager.getApplicationInfo(new String(Base64.decode(str.getBytes("UTF-8"), 0)), 0);
                this.c = true;
                return;
            } catch (Exception unused) {
            }
        }
        this.c = false;
    }

    public final void i(Context context) throws Exception {
        try {
            throw new Exception("blah");
        } catch (Exception e) {
            int i2 = 0;
            boolean z = false;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i2 = i2 + 1) == 2) {
                    x1b.b("Substrate is active on the device.");
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    x1b.b("A method on the stack trace has been hooked using Substrate.");
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                    x1b.b("Xposed is active on the device.");
                    z = true;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    x1b.b("A method on the stack trace has been hooked using Xposed.");
                    z = true;
                }
            }
            try {
                HashSet hashSet = new HashSet();
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else if (line.endsWith(".so") || line.endsWith(".jar")) {
                        hashSet.add(line.substring(line.lastIndexOf(" ") + 1));
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str.contains("com.saurik.substrate")) {
                        x1b.b("Substrate shared object found: " + str);
                        z = true;
                    }
                    if (str.contains("XposedBridge.jar")) {
                        x1b.b("Xposed JAR found: " + str);
                        z = true;
                    }
                }
                bufferedReader.close();
            } catch (Exception e2) {
                x1b.b(e2.toString());
            }
            this.d = z;
        }
    }

    public final void j(Context context) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            this.h = ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, "ro.secure", -1)).intValue();
        } catch (Exception e) {
            x1b.b(e.toString());
            this.h = -1;
        }
    }

    public final void k(Context context) {
        this.a = rga.d();
    }

    public final void l(Context context) throws Throwable {
        String[] strArr = {"com.bly.dkplat", "com.lbe.parallel", "com.excelliance.dualaid", "com.lody.virtual", z0q.a("kge&ya`gg&eioak", 8)};
        String path = context.getFilesDir().getPath();
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 < 5) {
                if (path.contains(strArr[i2])) {
                    z = true;
                }
                i2++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    x1b.b(e.toString());
                }
            }
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                for (int i3 = 0; i3 < 5; i3++) {
                    if (line.contains(strArr[i3])) {
                        z = true;
                    }
                }
            } finally {
            }
        }
        bufferedReader.close();
        try {
            String strD = uh3.d();
            if (TextUtils.isEmpty(strD)) {
                this.f = z;
                return;
            }
            String strA = uh3.b().a("ps");
            if (TextUtils.isEmpty(strA)) {
                this.f = z;
                return;
            }
            String[] strArrSplit = strA.split("\n");
            if (strArrSplit.length <= 0) {
                this.f = z;
                return;
            }
            int i4 = 0;
            for (String str : strArrSplit) {
                if (str.contains(strD)) {
                    int iLastIndexOf = str.lastIndexOf(" ");
                    if (new File(String.format("/data/data/%s", str.substring(iLastIndexOf <= 0 ? 0 : iLastIndexOf + 1, str.length()), Locale.CHINA)).exists()) {
                        i4++;
                    }
                }
            }
            this.f = i4 <= 1 ? z : true;
        } catch (Exception unused) {
            this.f = z;
        }
    }

    public final void m(Context context) {
        for (String str : q.keySet()) {
            for (String str2 : q.get(str)) {
                File file = new File(str2);
                if (file.exists() || file.length() > 0) {
                    this.b = str;
                    return;
                }
            }
        }
        if (e(new File("/"), m)) {
            this.b = "LEIDIAN";
        }
    }
}
