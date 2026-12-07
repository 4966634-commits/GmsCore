package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcou {
    public static final zzcou zza;
    public static final zzcou zzb;
    private static final /* synthetic */ zzcou[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzcou zzcouVar = new zzcou("ACQUIRE_FAILED", 0);
        zza = zzcouVar;
        zzcou zzcouVar2 = new zzcou("CONNECTION_LOST", 1);
        zzb = zzcouVar2;
        zzcou[] zzcouVarArr = {zzcouVar, zzcouVar2};
        zzc = zzcouVarArr;
        zzd = EnumEntriesKt.enumEntries(zzcouVarArr);
    }

    private zzcou(String str, int i) {
    }

    public static zzcou[] values() {
        return (zzcou[]) zzc.clone();
    }
}
