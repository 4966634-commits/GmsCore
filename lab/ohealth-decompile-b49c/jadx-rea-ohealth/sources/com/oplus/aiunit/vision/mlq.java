package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjs;

/* loaded from: classes3.dex */
public final class mlq {
    public final Object a;
    public final Object b;
    public final Object c;

    public mlq(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + zzfjs.zzaO + String.valueOf(obj2) + " and " + String.valueOf(obj3) + zzfjs.zzaO + String.valueOf(obj));
    }
}
