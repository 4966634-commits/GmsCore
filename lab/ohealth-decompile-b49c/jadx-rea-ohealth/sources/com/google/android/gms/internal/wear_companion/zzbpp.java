package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbpp {
    public static final zzbpp zza;
    public static final zzbpp zzb;
    public static final zzbpp zzc;
    public static final zzbpp zzd;
    public static final zzbpp zze;
    public static final zzbpp zzf;
    public static final zzbpp zzg;
    private static final /* synthetic */ zzbpp[] zzj;
    private static final /* synthetic */ EnumEntries zzk;
    private final String zzh;
    private final String zzi;

    static {
        zzbpp zzbppVar = new zzbpp("RESULT_UNKNOWN", 0, "unknown", "state unknown");
        zza = zzbppVar;
        zzbpp zzbppVar2 = new zzbpp("RESULT_SUCCESS", 1, "success", "state successful");
        zzb = zzbppVar2;
        zzbpp zzbppVar3 = new zzbpp("RESULT_SKIPPED", 2, "skipped", "state skipped");
        zzc = zzbppVar3;
        zzbpp zzbppVar4 = new zzbpp("RESULT_FAILURE", 3, "failed", "state failed");
        zzd = zzbppVar4;
        zzbpp zzbppVar5 = new zzbpp("RESULT_BACK", 4, "navigate_back", "state navigated back");
        zze = zzbppVar5;
        zzbpp zzbppVar6 = new zzbpp("RESULT_ABORT", 5, "abort", "state aborted");
        zzf = zzbppVar6;
        zzbpp zzbppVar7 = new zzbpp("RESULT_STOP", 6, "stop", "state stopped");
        zzg = zzbppVar7;
        zzbpp[] zzbppVarArr = {zzbppVar, zzbppVar2, zzbppVar3, zzbppVar4, zzbppVar5, zzbppVar6, zzbppVar7};
        zzj = zzbppVarArr;
        zzk = EnumEntriesKt.enumEntries(zzbppVarArr);
    }

    private zzbpp(String str, int i, String str2, String str3) {
        this.zzh = str2;
        this.zzi = str3;
    }

    public static zzbpp[] values() {
        return (zzbpp[]) zzj.clone();
    }

    public final String zza() {
        return this.zzh;
    }

    public final String zzb() {
        return this.zzi;
    }
}
