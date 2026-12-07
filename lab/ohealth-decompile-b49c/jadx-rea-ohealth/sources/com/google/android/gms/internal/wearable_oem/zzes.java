package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
public final class zzes extends RuntimeException {
    public zzes(zzdx zzdxVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzdd zza() {
        return new zzdd(getMessage());
    }
}
