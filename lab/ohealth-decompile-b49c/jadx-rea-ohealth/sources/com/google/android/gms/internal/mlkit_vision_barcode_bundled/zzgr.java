package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.xir;

/* loaded from: classes3.dex */
public final class zzgr extends RuntimeException {
    public zzgr(xir xirVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzer zza() {
        return new zzer(getMessage());
    }
}
