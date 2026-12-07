package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
public final class zzen extends RuntimeException {
    public zzen(zzdr zzdrVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzcx zza() {
        return new zzcx(getMessage());
    }
}
