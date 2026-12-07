package com.google.android.gms.internal.wearable_oem;

import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzaw extends zzax {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzax zzc;

    public zzaw(zzax zzaxVar, int i, int i2) {
        Objects.requireNonNull(zzaxVar);
        this.zzc = zzaxVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzai.zza(i, this.zzb, "index");
        return this.zzc.get(i + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzax, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final Object[] zzb() {
        return this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final int zzd() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzax
    /* renamed from: zzf */
    public final zzax subList(int i, int i2) {
        zzai.zzc(i, i2, this.zzb);
        int i3 = this.zza;
        return this.zzc.subList(i + i3, i2 + i3);
    }
}
