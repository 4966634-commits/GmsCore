package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzghj {
    public static final zzghj zza;
    public static final zzghj zzb;
    public static final zzghj zzc;
    public static final zzghj zzd;
    public static final zzghj zze;
    private static final /* synthetic */ zzghj[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzghj zzghjVar = new zzghj("CONFIG_NOT_LOADED", 0);
        zza = zzghjVar;
        zzghj zzghjVar2 = new zzghj("CONFIG_NOT_FOUND", 1);
        zzb = zzghjVar2;
        zzghj zzghjVar3 = new zzghj("CONFIG_UPDATE_ERROR", 2);
        zzc = zzghjVar3;
        zzghj zzghjVar4 = new zzghj("CONFIG_DISABLE_ERROR", 3);
        zzd = zzghjVar4;
        zzghj zzghjVar5 = new zzghj("CONFIG_RE_ENABLE_ERROR", 4);
        zze = zzghjVar5;
        zzghj[] zzghjVarArr = {zzghjVar, zzghjVar2, zzghjVar3, zzghjVar4, zzghjVar5};
        zzf = zzghjVarArr;
        zzg = EnumEntriesKt.enumEntries(zzghjVarArr);
    }

    private zzghj(String str, int i) {
    }

    public static zzghj[] values() {
        return (zzghj[]) zzf.clone();
    }
}
