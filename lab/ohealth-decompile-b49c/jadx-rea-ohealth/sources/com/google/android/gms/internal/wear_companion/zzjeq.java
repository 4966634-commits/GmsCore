package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjeq extends zzjeo {
    private final zzjdd zza;

    public zzjeq(zzjdd zzjddVar, zzjer zzjerVar) {
        super(zzjerVar);
        this.zza = zzjddVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    public final Object zzc() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    public final void zzd(Object obj, zzjgw zzjgwVar, zzjep zzjepVar) throws IllegalAccessException, IOException {
        zzjepVar.zzc(zzjgwVar, obj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    public final Object zzf(Object obj) {
        return obj;
    }
}
