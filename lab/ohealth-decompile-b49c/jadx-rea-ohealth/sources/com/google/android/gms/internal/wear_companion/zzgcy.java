package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzgcy {
    public static final zzgcy zza;
    public static final zzgcy zzb;
    private static final /* synthetic */ zzgcy[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzgcy zzgcyVar = new zzgcy("INSTALLED", 0);
        zza = zzgcyVar;
        zzgcy zzgcyVar2 = new zzgcy("UNINSTALLED", 1);
        zzb = zzgcyVar2;
        zzgcy[] zzgcyVarArr = {zzgcyVar, zzgcyVar2};
        zzc = zzgcyVarArr;
        zzd = EnumEntriesKt.enumEntries(zzgcyVarArr);
    }

    private zzgcy(String str, int i) {
    }

    public static zzgcy[] values() {
        return (zzgcy[]) zzc.clone();
    }
}
