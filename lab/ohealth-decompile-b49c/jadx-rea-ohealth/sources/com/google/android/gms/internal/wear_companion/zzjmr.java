package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjmr extends RuntimeException {
    public zzjmr(zzjlg zzjlgVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzjkj zza() {
        return new zzjkj(getMessage());
    }
}
