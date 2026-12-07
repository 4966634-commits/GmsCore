package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zzd {
    public static final zzd zza;
    public static final zzd zzb;
    public static final zzd zzc;
    public static final zzd zzd;
    public static final zzd zze;
    public static final zzd zzf;
    private static final /* synthetic */ zzd[] zzg;
    private static final /* synthetic */ EnumEntries zzh;

    static {
        zzd zzdVar = new zzd("SUCCEEDED", 0);
        zza = zzdVar;
        zzd zzdVar2 = new zzd("FAILED", 1);
        zzb = zzdVar2;
        zzd zzdVar3 = new zzd("USER_DENIED", 2);
        zzc = zzdVar3;
        zzd zzdVar4 = new zzd("CANCELED", 3);
        zzd = zzdVar4;
        zzd zzdVar5 = new zzd("CDM_NOT_AVAILABLE", 4);
        zze = zzdVar5;
        zzd zzdVar6 = new zzd("DISCOVERY_TIMEOUT", 5);
        zzf = zzdVar6;
        zzd[] zzdVarArr = {zzdVar, zzdVar2, zzdVar3, zzdVar4, zzdVar5, zzdVar6};
        zzg = zzdVarArr;
        zzh = EnumEntriesKt.enumEntries(zzdVarArr);
    }

    private zzd(String str, int i) {
    }

    public static zzd[] values() {
        return (zzd[]) zzg.clone();
    }
}
