package com.google.android.libraries.wear.companion.bugreport;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zza {
    public static final zza zza;
    public static final zza zzb;
    private static final /* synthetic */ zza[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zza zzaVar = new zza("ANOTHER_BUGREPORT_IN_PROGRESS", 0);
        zza = zzaVar;
        zza zzaVar2 = new zza("GENERAL_ERROR", 1);
        zzb = zzaVar2;
        zza[] zzaVarArr = {zzaVar, zzaVar2};
        zzc = zzaVarArr;
        zzd = EnumEntriesKt.enumEntries(zzaVarArr);
    }

    private zza(String str, int i) {
    }

    public static zza[] values() {
        return (zza[]) zzc.clone();
    }
}
