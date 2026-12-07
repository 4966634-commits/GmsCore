package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzgpt {
    public static final zzgpt zza;
    public static final zzgpt zzb;
    public static final zzgpt zzc;
    private static final /* synthetic */ zzgpt[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzgpt zzgptVar = new zzgpt("STARTED", 0);
        zza = zzgptVar;
        zzgpt zzgptVar2 = new zzgpt("FINISHED", 1);
        zzb = zzgptVar2;
        zzgpt zzgptVar3 = new zzgpt("ABORTED", 2);
        zzc = zzgptVar3;
        zzgpt[] zzgptVarArr = {zzgptVar, zzgptVar2, zzgptVar3};
        zzd = zzgptVarArr;
        zze = EnumEntriesKt.enumEntries(zzgptVarArr);
    }

    private zzgpt(String str, int i) {
    }

    public static zzgpt[] values() {
        return (zzgpt[]) zzd.clone();
    }
}
