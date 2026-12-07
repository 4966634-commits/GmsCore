package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzenh {
    public static final zzenh zza;
    public static final zzenh zzb;
    public static final zzenh zzc;
    public static final zzenh zzd;
    private static final /* synthetic */ zzenh[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zzenh zzenhVar = new zzenh("UNKNOWN", 0);
        zza = zzenhVar;
        zzenh zzenhVar2 = new zzenh("PAUSED", 1);
        zzb = zzenhVar2;
        zzenh zzenhVar3 = new zzenh("HIDDEN", 2);
        zzc = zzenhVar3;
        zzenh zzenhVar4 = new zzenh("DEFAULT", 3);
        zzd = zzenhVar4;
        zzenh[] zzenhVarArr = {zzenhVar, zzenhVar2, zzenhVar3, zzenhVar4};
        zze = zzenhVarArr;
        zzf = EnumEntriesKt.enumEntries(zzenhVarArr);
    }

    private zzenh(String str, int i) {
    }

    public static zzenh[] values() {
        return (zzenh[]) zze.clone();
    }
}
