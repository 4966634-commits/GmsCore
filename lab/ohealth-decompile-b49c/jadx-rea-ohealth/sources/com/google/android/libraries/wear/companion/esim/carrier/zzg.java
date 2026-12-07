package com.google.android.libraries.wear.companion.esim.carrier;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zzg {
    public static final zzg zza;
    public static final zzg zzb;
    public static final zzg zzc;
    public static final zzg zzd;
    public static final zzg zze;
    private static final /* synthetic */ zzg[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzg zzgVar = new zzg("NONE", 0);
        zza = zzgVar;
        zzg zzgVar2 = new zzg("TS43", 1);
        zzb = zzgVar2;
        zzg zzgVar3 = new zzg("MVS", 2);
        zzc = zzgVar3;
        zzg zzgVar4 = new zzg("Ericsson", 3);
        zzd = zzgVar4;
        zzg zzgVar5 = new zzg("Samsung", 4);
        zze = zzgVar5;
        zzg[] zzgVarArr = {zzgVar, zzgVar2, zzgVar3, zzgVar4, zzgVar5};
        zzf = zzgVarArr;
        zzg = EnumEntriesKt.enumEntries(zzgVarArr);
    }

    private zzg(String str, int i) {
    }

    public static zzg[] values() {
        return (zzg[]) zzf.clone();
    }
}
