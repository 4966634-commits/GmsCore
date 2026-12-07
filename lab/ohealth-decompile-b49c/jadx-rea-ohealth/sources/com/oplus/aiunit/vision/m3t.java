package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;

/* loaded from: classes3.dex */
public final class m3t {
    public final zzcs a;

    public /* synthetic */ m3t(k3t k3tVar, l3t l3tVar) {
        this.a = k3tVar.a;
    }

    @Nullable
    @qhr(zza = 1)
    public final zzcs a() {
        return this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m3t) {
            return icd.a(this.a, ((m3t) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.a);
    }
}
