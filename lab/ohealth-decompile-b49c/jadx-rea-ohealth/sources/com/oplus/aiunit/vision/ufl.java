package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.MimeTypes;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeImgBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes2.dex */
public class ufl {
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public Proto.DeviceInfo a;
    public final String b;
    public final String c;

    public class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public a(OutfitAlternativeImgBean outfitAlternativeImgBean) {
            this.e = "";
            this.d = outfitAlternativeImgBean.timeFileName;
            this.c = outfitAlternativeImgBean.backgroundName;
            if (outfitAlternativeImgBean instanceof OutfitAlternativeVideoBean) {
                this.e = ((OutfitAlternativeVideoBean) outfitAlternativeImgBean).backgroundImgName;
            }
        }

        public final void a(String str) throws IOException {
            File file = new File(str);
            if (file.exists()) {
                return;
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                hnp.b("StoreHelper", "[createFile] --> error=" + e.getMessage());
            }
        }

        public String b() {
            return this.e;
        }

        public String c() throws IOException {
            String str = j() + this.e;
            a(str);
            return str;
        }

        public String d() {
            return this.c;
        }

        public String e() throws IOException {
            String str = j() + this.c;
            a(str);
            return str;
        }

        public String f() throws IOException {
            String str = j() + "config.json";
            a(str);
            return str;
        }

        public String g() throws IOException {
            String str = ufl.this.b + "ops//resource/" + this.a + ".png";
            a(str);
            return str;
        }

        public String h() {
            return this.d;
        }

        public String i() {
            return this.a;
        }

        public String j() {
            String str = this.b;
            if (str != null) {
                return str;
            }
            String strSubstring = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
            this.a = strSubstring;
            String str2 = ufl.this.b + "ops//resource/" + strSubstring + "/";
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.b = str2;
            return str2;
        }
    }

    static {
        String str = jf8.a().getFilesDir() + "/WatchFace";
        d = str;
        e = str + "/Dial";
        f = str + "/Temp";
        g = str + "/StripeModel";
        h = File.separator;
    }

    public ufl(Proto.DeviceInfo deviceInfo) {
        this.a = deviceInfo;
        String strB5 = tkp.a(deviceInfo.getDeviceMac()).B5();
        StringBuilder sb = new StringBuilder();
        sb.append(d);
        String str = h;
        sb.append(str);
        sb.append(strB5);
        sb.append(str);
        this.b = sb.toString();
        this.c = "watch_" + strB5;
    }

    public static void b(String str) {
        hnp.a("StoreHelper", "[clearDeviceData]" + str);
        String str2 = d + File.separator + str;
        File file = new File(str2);
        if (file.exists()) {
            hp7.i(file);
            hnp.a("StoreHelper", "[unbound] clear path " + str2);
        }
        hnh.m("watch_" + str).c();
    }

    public String A(String str, boolean z) {
        String str2 = z ? ".bin" : ".zip";
        String str3 = this.b + "paint";
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str3, "zip");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath() + h + str + str2;
    }

    public String B() {
        return this.b;
    }

    public String C() {
        return this.c;
    }

    public String D(String str) {
        String str2 = this.b + "paint";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2, "pack");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, str);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        return file3.getPath();
    }

    public String E() {
        return J("out");
    }

    public String F() {
        return J("redeem");
    }

    public String G() {
        File file = new File(this.b + h + "template");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public String H() {
        return J("sample");
    }

    public String I() {
        return J("share");
    }

    public String J(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(G());
        String str2 = h;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public String K() {
        return J("temp");
    }

    public String L() {
        String str = this.b + MimeTypes.BASE_TYPE_VIDEO;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "resource");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath();
    }

    public String M() {
        String str = this.b + MimeTypes.BASE_TYPE_VIDEO;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "temp");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath();
    }

    public String N(String str) {
        String str2 = this.b + MimeTypes.BASE_TYPE_VIDEO;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2, "resource");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, str);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        return file3.getPath();
    }

    public String O(String str) {
        String str2 = this.b + MimeTypes.BASE_TYPE_VIDEO;
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2, "zip");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath() + h + str + ".zip";
    }

    public String P() {
        return this.b + "AlbumPhoto";
    }

    public String Q() {
        return this.b + "/ListCache/";
    }

    public String R() {
        return this.b + "WatchID";
    }

    public String S() {
        return this.b + "previews";
    }

    public String c() {
        String str = this.b + "outfit2Res/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public a d(OutfitAlternativeImgBean outfitAlternativeImgBean) {
        return new a(outfitAlternativeImgBean);
    }

    public String e(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? m() : t());
        sb.append(h);
        return sb.toString();
    }

    public String f(boolean z, String str) {
        String strB = p6b.b(str);
        StringBuilder sb = new StringBuilder();
        sb.append(z ? m() : t());
        sb.append(h);
        sb.append(strB);
        sb.append(".jpg");
        return sb.toString();
    }

    public String g(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? m() : t());
        String str = h;
        sb.append(str);
        sb.append("Temp");
        sb.append(str);
        return sb.toString();
    }

    public String h() {
        return m() + h + "Cut";
    }

    public String i(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(m());
        String str2 = h;
        sb.append(str2);
        sb.append("Cut");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public String j() {
        return P() + h + "Temp";
    }

    public final String k(boolean z) {
        return z ? ".bin" : ".zip";
    }

    public String l(boolean z, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(z ? m() : t());
        String str2 = h;
        sb.append(str2);
        sb.append("Cut");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public String m() {
        return P() + h + TypedValues.Custom.NAME;
    }

    public String n() {
        return p("cache");
    }

    public String o() {
        return p("out");
    }

    public String p(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(q());
        String str2 = h;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public String q() {
        File file = new File(this.b + "flexible");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public String r() {
        return p("template");
    }

    public String s() {
        return p("widget");
    }

    public String t() {
        return P() + h + "Memory";
    }

    public String u(String str, boolean z) {
        File file = new File(this.b + "ops/");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "zip");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath() + h + str + k(z);
    }

    public String v() {
        String str = this.b + "ops/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public String w() {
        String str = this.b + "paint";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "resource");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath();
    }

    public String x() {
        File file = new File(this.b + "paint");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public String y() {
        String str = this.b + "paint";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, "temp");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.getPath();
    }

    public String z(String str) {
        String str2 = this.b + "paint";
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2, "resource");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, str);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        return file3.getPath();
    }

    public ufl(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(d);
        String str2 = h;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        this.b = sb.toString();
        this.c = "watch_" + str;
    }
}
