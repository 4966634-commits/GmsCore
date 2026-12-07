package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.jhr;

/* loaded from: classes3.dex */
public enum zzqi implements jhr {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int zzl;

    zzqi(int i) {
        this.zzl = i;
    }

    @Override // com.oplus.aiunit.vision.jhr
    public final int zza() {
        return this.zzl;
    }
}
