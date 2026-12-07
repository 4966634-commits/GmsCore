package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;

/* loaded from: classes3.dex */
public final class xjr {
    public final zzrb a;
    public final Boolean c;
    public final m3t e;
    public final zzcs f;
    public final zzcs g;
    public final Boolean b = null;
    public final pus d = null;

    public /* synthetic */ xjr(pjr pjrVar, tjr tjrVar) {
        this.a = pjrVar.a;
        this.c = pjrVar.b;
        this.e = pjrVar.c;
        this.f = pjrVar.d;
        this.g = pjrVar.e;
    }

    @Nullable
    @qhr(zza = 6)
    public final zzcs a() {
        return this.f;
    }

    @Nullable
    @qhr(zza = 7)
    public final zzcs b() {
        return this.g;
    }

    @Nullable
    @qhr(zza = 1)
    public final zzrb c() {
        return this.a;
    }

    @Nullable
    @qhr(zza = 5)
    public final m3t d() {
        return this.e;
    }

    @Nullable
    @qhr(zza = 3)
    public final Boolean e() {
        return this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xjr)) {
            return false;
        }
        xjr xjrVar = (xjr) obj;
        return icd.a(this.a, xjrVar.a) && icd.a(null, null) && icd.a(this.c, xjrVar.c) && icd.a(null, null) && icd.a(this.e, xjrVar.e) && icd.a(this.f, xjrVar.f) && icd.a(this.g, xjrVar.g);
    }

    public final int hashCode() {
        return icd.b(this.a, null, this.c, null, this.e, this.f, this.g);
    }
}
