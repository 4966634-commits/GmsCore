package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;

/* loaded from: classes3.dex */
public final class o6r extends y6r {
    public int b;
    public int c;
    public int d;

    public /* synthetic */ o6r(byte[] bArr, int i, int i2, boolean z, j6r j6rVar) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i) throws zzer {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.b + this.c;
        this.b = i3;
        if (i3 <= 0) {
            this.c = 0;
            return i2;
        }
        this.c = i3;
        this.b = 0;
        return i2;
    }
}
