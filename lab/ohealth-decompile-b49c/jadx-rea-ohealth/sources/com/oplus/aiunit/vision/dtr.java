package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes3.dex */
public final class dtr {
    public final String a;
    public final Uri b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final f98<Context, Boolean> i;

    public dtr(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final tqr<Double> a(String str, double d) {
        return tqr.c(this, str, Double.valueOf(-3.0d), true);
    }

    public final tqr<Long> b(String str, long j) {
        return tqr.d(this, str, Long.valueOf(j), true);
    }

    public final tqr<String> c(String str, String str2) {
        return tqr.e(this, str, str2, true);
    }

    public final tqr<Boolean> d(String str, boolean z) {
        return tqr.b(this, str, Boolean.valueOf(z), true);
    }

    public final dtr e() {
        return new dtr(this.a, this.b, this.c, this.d, this.e, this.f, true, this.h, this.i);
    }

    public final dtr f() {
        if (!this.c.isEmpty()) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        f98<Context, Boolean> f98Var = this.i;
        if (f98Var == null) {
            return new dtr(this.a, this.b, this.c, this.d, true, this.f, this.g, this.h, f98Var);
        }
        throw new IllegalStateException("Cannot skip gservices both always and conditionally");
    }

    public dtr(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, f98<Context, Boolean> f98Var) {
        this.a = str;
        this.b = uri;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = f98Var;
    }
}
