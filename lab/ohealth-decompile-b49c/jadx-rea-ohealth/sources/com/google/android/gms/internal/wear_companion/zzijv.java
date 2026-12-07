package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
final class zzijv {
    public static final zzijv zza;
    public static final zzijv zzb;
    public static final zzijv zzc;
    private static final /* synthetic */ zzijv[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzijv zzijvVar = new zzijv("NOT_STARTED", 0);
        zza = zzijvVar;
        zzijv zzijvVar2 = new zzijv("IN_PROGRESS", 1);
        zzb = zzijvVar2;
        zzijv zzijvVar3 = new zzijv("FINISHED", 2);
        zzc = zzijvVar3;
        zzijv[] zzijvVarArr = {zzijvVar, zzijvVar2, zzijvVar3};
        zzd = zzijvVarArr;
        zze = EnumEntriesKt.enumEntries(zzijvVarArr);
    }

    private zzijv(String str, int i) {
    }

    public static zzijv[] values() {
        return (zzijv[]) zzd.clone();
    }
}
