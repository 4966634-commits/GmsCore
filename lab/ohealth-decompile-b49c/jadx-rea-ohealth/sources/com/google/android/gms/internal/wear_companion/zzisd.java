package com.google.android.gms.internal.wear_companion;

import android.util.Log;

/* loaded from: classes3.dex */
public abstract class zzisd extends zzirb {
    private final String zza;

    public zzisd(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public void zzd(RuntimeException runtimeException, zziqx zziqxVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
