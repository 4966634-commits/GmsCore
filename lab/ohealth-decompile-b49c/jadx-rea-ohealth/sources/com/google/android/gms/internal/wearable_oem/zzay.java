package com.google.android.gms.internal.wearable_oem;

import java.util.Objects;

/* loaded from: classes3.dex */
final class zzay extends zzax {
    static final zzax zza = new zzay(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzay(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzai.zza(i, this.zzc, "index");
        Object obj = this.zzb[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final Object[] zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzat
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzax, com.google.android.gms.internal.wearable_oem.zzat
    public final int zze(Object[] objArr, int i) {
        Object[] objArr2 = this.zzb;
        int i2 = this.zzc;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }
}
