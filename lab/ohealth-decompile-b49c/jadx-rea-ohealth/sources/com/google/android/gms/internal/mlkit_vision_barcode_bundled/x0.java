package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.bjr;
import com.oplus.aiunit.vision.s5s;
import com.oplus.aiunit.vision.w5s;

/* loaded from: classes3.dex */
public final class x0 extends n implements bjr {
    private static final x0 zzd;
    private byte zze = 2;

    static {
        x0 x0Var = new x0();
        zzd = x0Var;
        o.v(x0.class, x0Var);
    }

    public static x0 E() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        s5s s5sVar = null;
        if (i2 == 2) {
            return o.s(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new x0();
        }
        if (i2 == 4) {
            return new w5s(s5sVar);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
