package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.datasource.cache.ContentMetadata;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class hto {
    public static final String m;
    public static final String n;
    public static final String o;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public List<WatchFaceBean> l;

    public static class a {
        public static final hto a = new hto();
    }

    static {
        String str = v9k.a().getFilesDir() + "/WatchFace";
        m = str;
        n = str + "/Temp";
        o = str + "/StripeModel";
    }

    public static hto k() {
        return a.a;
    }

    public void A(String str) {
        this.a = str;
    }

    public void B(String str) {
        this.g = str;
    }

    public void C(int i) {
        this.k = i;
    }

    public void D(int i) {
        this.h = i;
    }

    public void E(int i) {
        if (i > 0) {
            this.j = i;
        }
    }

    public void F(int i) {
        if (i > 0) {
            this.i = i;
        }
    }

    public void G() {
        String strA = hvo.a();
        this.c = u(strA);
        this.d = x(strA);
    }

    public boolean a(String str) {
        if (this.l.size() < this.k) {
            return true;
        }
        for (WatchFaceBean watchFaceBean : this.l) {
            String serviceName = watchFaceBean.getServiceName();
            if (TextUtils.equals(str, watchFaceBean.getPackageName() + "/" + serviceName)) {
                return true;
            }
        }
        return false;
    }

    public String b() {
        return c(hvo.a());
    }

    public String c(String str) {
        return u(str);
    }

    public String d() throws NoSuchAlgorithmException, IOException {
        String strL = lp7.l(new File(this.c, "watchface-outfit.res"));
        f2b.c("WatchFaceDataManager", "[getAiResMd5] --> local ai res md5=" + strL);
        return strL == null ? "" : strL;
    }

    public final String e(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        sb.append(z2 ? ContentMetadata.KEY_CUSTOM_PREFIX : "memory_");
        sb.append(z ? "watch_face_" : "time_style_");
        sb.append(z3 ? "up" : "down");
        sb.append(".png");
        return sb.toString();
    }

    public String f(boolean z, boolean z2, boolean z3) {
        return g(e(z, z2, z3));
    }

    public String g(String str) throws IOException {
        String strI = i();
        lp7.i(strI);
        File file = new File(strI);
        if (!file.exists()) {
            f2b.c("WatchFaceDataManager", file.getAbsolutePath() + " mkdir result = " + file.mkdir());
        }
        return strI + "/" + str;
    }

    public String h() {
        return this.b;
    }

    public String i() {
        return r() + "/Temp";
    }

    public String j() {
        return r() + "/" + TypedValues.Custom.NAME;
    }

    public String l() {
        return r() + "/Memory";
    }

    public String m() {
        return this.a;
    }

    public String n() {
        return this.e + "/PreviewRes";
    }

    public String o() {
        return this.c;
    }

    public List<WatchFaceBean> p() {
        return this.l;
    }

    public String q() {
        return this.d;
    }

    public final String r() {
        return this.c + "AlbumPhoto";
    }

    public int s() {
        return this.k;
    }

    public int t() {
        return this.h;
    }

    public String u(String str) {
        return this.e + "/" + p6b.b(str) + "/";
    }

    public int v() {
        return this.j;
    }

    public int w() {
        return this.i;
    }

    public String x(String str) {
        return "watch" + p6b.b(str);
    }

    public void y(String str) {
        this.b = str;
    }

    public void z(String str) {
        this.f = str;
    }

    public hto() {
        this.a = "com.heytap.wearable.watchface/com.heytap.wearable.watchface.impl.outfit.OutfitWatchFaceService";
        this.b = "com.heytap.wearable.watchface/com.heytap.wearable.watchface.impl.album.AlbumWatchFaceService";
        this.i = 402;
        this.j = 476;
        this.k = 24;
        this.l = new ArrayList();
        this.e = m;
    }
}
