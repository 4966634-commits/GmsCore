package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbjg {
    public static final zzbjg zza;
    public static final zzbjg zzb;
    private static final /* synthetic */ zzbjg[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzbjg zzbjgVar = new zzbjg("EXACT", 0);
        zza = zzbjgVar;
        zzbjg zzbjgVar2 = new zzbjg("PREFIX", 1);
        zzb = zzbjgVar2;
        zzbjg[] zzbjgVarArr = {zzbjgVar, zzbjgVar2};
        zzc = zzbjgVarArr;
        zzd = EnumEntriesKt.enumEntries(zzbjgVarArr);
    }

    private zzbjg(String str, int i) {
    }

    public static zzbjg[] values() {
        return (zzbjg[]) zzc.clone();
    }
}
