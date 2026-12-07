package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg;

/* loaded from: classes3.dex */
public final class gbr implements c9r {
    public final int i;
    public final zzhf j;

    public gbr(ccr ccrVar, int i, zzhf zzhfVar, boolean z, boolean z2) {
        this.i = i;
        this.j = zzhfVar;
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final sir b(sir sirVar, xir xirVar) {
        zar zarVar = (zar) sirVar;
        zarVar.f((com.google.android.gms.internal.mlkit_vision_barcode_bundled.o) xirVar);
        return zarVar;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.i - ((gbr) obj).i;
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final njr e(njr njrVar, njr njrVar2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final int zza() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final zzhf zzd() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final zzhg zze() {
        return this.j.zza();
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final boolean zzf() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.c9r
    public final boolean zzg() {
        return false;
    }
}
