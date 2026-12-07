package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzgcr {
    public static final zzgcr zza;
    public static final zzgcr zzb;
    private static final /* synthetic */ zzgcr[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzgcr zzgcrVar = new zzgcr("INSTALLED", 0);
        zza = zzgcrVar;
        zzgcr zzgcrVar2 = new zzgcr("UNINSTALLED", 1);
        zzb = zzgcrVar2;
        zzgcr[] zzgcrVarArr = {zzgcrVar, zzgcrVar2};
        zzc = zzgcrVarArr;
        zzd = EnumEntriesKt.enumEntries(zzgcrVarArr);
    }

    private zzgcr(String str, int i) {
    }

    public static zzgcr[] values() {
        return (zzgcr[]) zzc.clone();
    }
}
