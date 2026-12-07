package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzccc {
    public static final zzccc zza;
    public static final zzccc zzb;
    public static final zzccc zzc;
    private static final /* synthetic */ zzccc[] zze;
    private static final /* synthetic */ EnumEntries zzf;
    private final int zzd;

    static {
        zzccc zzcccVar = new zzccc("INTEGER", 0, 1);
        zza = zzcccVar;
        zzccc zzcccVar2 = new zzccc("BOOLEAN", 1, 1);
        zzb = zzcccVar2;
        zzccc zzcccVar3 = new zzccc("STRING", 2, 3);
        zzc = zzcccVar3;
        zzccc[] zzcccVarArr = {zzcccVar, zzcccVar2, zzcccVar3};
        zze = zzcccVarArr;
        zzf = EnumEntriesKt.enumEntries(zzcccVarArr);
    }

    private zzccc(String str, int i, int i2) {
        this.zzd = i2;
    }

    public static zzccc[] values() {
        return (zzccc[]) zze.clone();
    }

    public final int zza() {
        return this.zzd;
    }
}
