package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqi;

/* loaded from: classes3.dex */
public final class pus {
    public final zzqi a;
    public final Integer b;
    public final Integer c = null;
    public final Boolean d = null;

    public /* synthetic */ pus(nus nusVar, ous ousVar) {
        this.a = nusVar.a;
        this.b = nusVar.b;
    }

    @Nullable
    @qhr(zza = 1)
    public final zzqi a() {
        return this.a;
    }

    @Nullable
    @qhr(zza = 2)
    public final Integer b() {
        return this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pus)) {
            return false;
        }
        pus pusVar = (pus) obj;
        return icd.a(this.a, pusVar.a) && icd.a(this.b, pusVar.b) && icd.a(null, null) && icd.a(null, null);
    }

    public final int hashCode() {
        return icd.b(this.a, this.b, null, null);
    }
}
