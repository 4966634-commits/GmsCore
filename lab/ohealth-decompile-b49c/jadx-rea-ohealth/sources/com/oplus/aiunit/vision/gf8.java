package com.oplus.aiunit.vision;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes9.dex */
public class gf8 implements nka {
    public final nr8 b;

    @Nullable
    public final URL c;

    @Nullable
    public final String d;

    @Nullable
    public String e;

    @Nullable
    public URL f;

    @Nullable
    public volatile byte[] g;
    public int h;

    public gf8(URL url) {
        this(url, nr8.b);
    }

    @Override // com.oplus.aiunit.vision.nka
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.d;
        return str != null ? str : ((URL) pse.d(this.c)).toString();
    }

    public final byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(nka.a);
        }
        return this.g;
    }

    public Map<String, String> e() {
        return this.b.a();
    }

    @Override // com.oplus.aiunit.vision.nka
    public boolean equals(Object obj) {
        if (obj instanceof gf8) {
            gf8 gf8Var = (gf8) obj;
            if (c().equals(gf8Var.c()) && this.b.equals(gf8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        if (TextUtils.isEmpty(this.e)) {
            String string = this.d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) pse.d(this.c)).toString();
            }
            this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.e;
    }

    public final URL g() throws MalformedURLException {
        if (this.f == null) {
            this.f = new URL(f());
        }
        return this.f;
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // com.oplus.aiunit.vision.nka
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public gf8(String str) {
        this(str, nr8.b);
    }

    public gf8(URL url, nr8 nr8Var) {
        this.c = (URL) pse.d(url);
        this.d = null;
        this.b = (nr8) pse.d(nr8Var);
    }

    public gf8(String str, nr8 nr8Var) {
        this.c = null;
        this.d = pse.b(str);
        this.b = (nr8) pse.d(nr8Var);
    }
}
