package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.datasource.cache.ContentMetadata;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class vfl {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public final Proto.DeviceInfo a;
    public final String b;
    public final String c;

    static {
        String str = jf8.a().getFilesDir() + "/WatchFace";
        d = str;
        e = str + "/Dial";
        f = str + "/Temp";
        g = str + "/StripeModel";
    }

    public vfl(t51 t51Var) {
        Proto.DeviceInfo deviceInfoD = t51Var.d();
        this.a = deviceInfoD;
        String strA = q6b.a(deviceInfoD.getDeviceMac());
        this.b = d + "/" + strA + "/";
        StringBuilder sb = new StringBuilder();
        sb.append("watch_");
        sb.append(strA);
        this.c = sb.toString();
    }

    public void a(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        FileOutputStream fileOutputStream;
        File fileG = g("watchFace_config.xml");
        Resources resourcesM = rnp.j().g(this.a).h().v().m("com.heytap.wearable.watchface");
        if (resourcesM == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpen = resourcesM.getAssets().open("configs/" + str);
            try {
                fileOutputStream = new FileOutputStream(fileG);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException unused) {
                    inputStream = inputStreamOpen;
                    pt9.a(inputStream, "StoreHelper");
                    pt9.a(fileOutputStream, "StoreHelper");
                }
            } catch (IOException unused2) {
                fileOutputStream = null;
            }
        } catch (IOException unused3) {
            fileOutputStream = null;
        }
    }

    public File b() {
        return q("style.bin", this.b + "o/");
    }

    public File c() {
        return g("edit_mode.bmp");
    }

    public String d() {
        String strG = dnh.g(jf8.a(), this.c, "last_ai_style");
        hnp.d("StoreHelper", "[getAiLocalStyleImageFilePath] --> 本地样式图使用图片=" + strG);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return this.b + "o/" + strG;
    }

    public File e() {
        return g("background.bmp");
    }

    public String f() {
        return this.b + "o/s/";
    }

    public final File g(String str) {
        return q(str, f());
    }

    public File h() {
        String str = System.currentTimeMillis() + ".png";
        dnh.n(jf8.a(), this.c, "last_ai_style", str);
        hnp.d("StoreHelper", "[getAiStyleImageFile] --> 本地样式图使用图片=" + str);
        return g("style_select.bmp");
    }

    public String i(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? p() : r());
        sb.append("/");
        return sb.toString();
    }

    public String j(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? p() : r());
        sb.append("/");
        sb.append("Temp");
        sb.append("/");
        return sb.toString();
    }

    public final String k(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? ContentMetadata.KEY_CUSTOM_PREFIX : "memory_");
        sb.append(z2 ? "up" : "down");
        sb.append(".png");
        return sb.toString();
    }

    public String l(boolean z, boolean z2) {
        return m(k(z, z2));
    }

    public String m(String str) throws IOException {
        String strN = n();
        jp7.f(strN);
        File file = new File(strN);
        if (!file.exists()) {
            hnp.a("StoreHelper", file.getAbsolutePath() + " mkdir result = " + file.mkdir());
        }
        return strN + "/" + str;
    }

    public String n() {
        return u() + "/Temp";
    }

    public String o(boolean z, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? p() : r());
        sb.append("/");
        sb.append("Cut");
        sb.append("/");
        sb.append(str);
        return sb.toString();
    }

    public String p() {
        return u() + "/" + TypedValues.Custom.NAME;
    }

    public final File q(String str, String str2) throws IOException {
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        if (file2.exists()) {
            file2.delete();
        }
        try {
            file2.createNewFile();
        } catch (IOException e2) {
            hnp.b("StoreHelper", "[getFile] --> [" + str + "] ,error=" + e2.getMessage());
        }
        if (!file2.exists()) {
            hnp.b("StoreHelper", "[getFile] --> [" + str + "] , error file create fail");
        }
        return file2;
    }

    public String r() {
        return u() + "/Memory";
    }

    public String s() {
        return this.b;
    }

    public String t() {
        return this.c;
    }

    public String u() {
        return this.b + "AlbumPhoto";
    }

    public String v() {
        return this.b + "/ListCache/";
    }

    public String w() {
        return this.b + "WatchID";
    }
}
