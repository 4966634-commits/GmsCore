package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbuw {
    public static final zzbuw zza;
    public static final zzbuw zzb;
    public static final zzbuw zzc;
    public static final zzbuw zzd;
    private static final /* synthetic */ zzbuw[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zzbuw zzbuwVar = new zzbuw("RESTORE_STARTED_SUCCESSFULLY", 0);
        zza = zzbuwVar;
        zzbuw zzbuwVar2 = new zzbuw("RESTORE_PAUSED_FOR_WIFI", 1);
        zzb = zzbuwVar2;
        zzbuw zzbuwVar3 = new zzbuw("RESTORE_ABORTED", 2);
        zzc = zzbuwVar3;
        zzbuw zzbuwVar4 = new zzbuw("FAILED_TO_RESTORE", 3);
        zzd = zzbuwVar4;
        zzbuw[] zzbuwVarArr = {zzbuwVar, zzbuwVar2, zzbuwVar3, zzbuwVar4};
        zze = zzbuwVarArr;
        zzf = EnumEntriesKt.enumEntries(zzbuwVarArr);
    }

    private zzbuw(String str, int i) {
    }

    public static zzbuw[] values() {
        return (zzbuw[]) zze.clone();
    }
}
