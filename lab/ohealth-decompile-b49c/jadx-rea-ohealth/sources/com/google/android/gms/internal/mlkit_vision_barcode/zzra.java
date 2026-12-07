package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.jhr;

/* loaded from: classes3.dex */
public enum zzra implements jhr {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);

    private final int zzf;

    zzra(int i) {
        this.zzf = i;
    }

    @Override // com.oplus.aiunit.vision.jhr
    public final int zza() {
        return this.zzf;
    }
}
