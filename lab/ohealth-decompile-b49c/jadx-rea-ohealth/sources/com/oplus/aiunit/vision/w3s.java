package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.u1;

/* loaded from: classes3.dex */
public final class w3s implements nas {
    public static final w3s a = new w3s();

    public static w3s a() {
        return a;
    }

    @Override // com.oplus.aiunit.vision.nas
    public final x9s zza(Class<?> cls) {
        if (!com.google.android.gms.internal.measurement.u1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (x9s) com.google.android.gms.internal.measurement.u1.m(cls.asSubclass(com.google.android.gms.internal.measurement.u1.class)).p(u1.f.c, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e);
        }
    }

    @Override // com.oplus.aiunit.vision.nas
    public final boolean zzb(Class<?> cls) {
        return com.google.android.gms.internal.measurement.u1.class.isAssignableFrom(cls);
    }
}
