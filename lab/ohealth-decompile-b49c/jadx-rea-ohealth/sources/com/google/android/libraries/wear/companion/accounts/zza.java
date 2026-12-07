package com.google.android.libraries.wear.companion.accounts;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zza {
    public static final zza zza;
    public static final zza zzb;
    public static final zza zzc;
    public static final zza zzd;
    private static final /* synthetic */ zza[] zzg;
    private static final /* synthetic */ EnumEntries zzh;
    private final int zze;
    private final String zzf;

    static {
        zza zzaVar = new zza("SUCCESS", 0, 0, "Account sync successful");
        zza = zzaVar;
        zza zzaVar2 = new zza("ABORTED_BY_COMPANION", 1, 11000, "Account sync aborted by companion");
        zzb = zzaVar2;
        zza zzaVar3 = new zza("WATCH_COMMUNICATION_ERROR", 2, 11001, "Error during communication with watch");
        zzc = zzaVar3;
        zza zzaVar4 = new zza("SMARTDEVICE_COMMUNICATION_ERROR", 3, 11002, "Error during communication with smartdevice");
        zzd = zzaVar4;
        zza[] zzaVarArr = {zzaVar, zzaVar2, zzaVar3, zzaVar4};
        zzg = zzaVarArr;
        zzh = EnumEntriesKt.enumEntries(zzaVarArr);
    }

    private zza(String str, int i, int i2, String str2) {
        this.zze = i2;
        this.zzf = str2;
    }

    public static zza[] values() {
        return (zza[]) zzg.clone();
    }

    public final int zza() {
        return this.zze;
    }

    public final String zzb() {
        return this.zzf;
    }
}
