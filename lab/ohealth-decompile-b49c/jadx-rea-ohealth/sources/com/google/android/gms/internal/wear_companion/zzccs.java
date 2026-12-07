package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzccs {
    public static final zzccs zza;
    public static final zzccs zzb;
    private static final /* synthetic */ zzccs[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzccs zzccsVar = new zzccs("ENABLE", 0);
        zza = zzccsVar;
        zzccs zzccsVar2 = new zzccs("DISABLE", 1);
        zzb = zzccsVar2;
        zzccs[] zzccsVarArr = {zzccsVar, zzccsVar2};
        zzc = zzccsVarArr;
        zzd = EnumEntriesKt.enumEntries(zzccsVarArr);
    }

    private zzccs(String str, int i) {
    }

    public static zzccs[] values() {
        return (zzccs[]) zzc.clone();
    }
}
