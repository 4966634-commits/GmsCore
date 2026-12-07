package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcei {
    public static final zzcei zza;
    public static final zzcei zzb;
    public static final zzcei zzc;
    private static final /* synthetic */ zzcei[] zze;
    private static final /* synthetic */ EnumEntries zzf;
    private final int zzd;

    static {
        zzcei zzceiVar = new zzcei("STARTED", 0, 1);
        zza = zzceiVar;
        zzcei zzceiVar2 = new zzcei("COMPLETED", 1, 2);
        zzb = zzceiVar2;
        zzcei zzceiVar3 = new zzcei("NOT_STARTED", 2, 3);
        zzc = zzceiVar3;
        zzcei[] zzceiVarArr = {zzceiVar, zzceiVar2, zzceiVar3};
        zze = zzceiVarArr;
        zzf = EnumEntriesKt.enumEntries(zzceiVarArr);
    }

    private zzcei(String str, int i, int i2) {
        this.zzd = i2;
    }

    public static zzcei[] values() {
        return (zzcei[]) zze.clone();
    }

    public final int zza() {
        return this.zzd;
    }
}
