package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class qbs {
    public String a;
    public String b;
    public String c;
    public String d;
    public com.google.android.gms.internal.mlkit_vision_common.zzp e;
    public String f;
    public Boolean g;
    public Boolean h;
    public Boolean i;
    public Integer j;
    public Integer k;

    public final qbs b(String str) {
        this.a = str;
        return this;
    }

    public final qbs c(String str) {
        this.b = str;
        return this;
    }

    public final qbs d(Integer num) {
        this.j = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final qbs e(Boolean bool) {
        this.g = bool;
        return this;
    }

    public final qbs f(Boolean bool) {
        this.i = bool;
        return this;
    }

    public final qbs g(Boolean bool) {
        this.h = bool;
        return this;
    }

    public final qbs h(com.google.android.gms.internal.mlkit_vision_common.zzp zzpVar) {
        this.e = zzpVar;
        return this;
    }

    public final qbs i(String str) {
        this.f = str;
        return this;
    }

    public final qbs j(String str) {
        this.c = str;
        return this;
    }

    public final qbs k(Integer num) {
        this.k = num;
        return this;
    }

    public final qbs l(String str) {
        this.d = str;
        return this;
    }

    public final rcs m() {
        return new rcs(this, null);
    }
}
