package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcsy {
    public static final zzcsy zza;
    public static final zzcsy zzb;
    public static final zzcsy zzc;
    private static final /* synthetic */ zzcsy[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzcsy zzcsyVar = new zzcsy("TRUE", 0);
        zza = zzcsyVar;
        zzcsy zzcsyVar2 = new zzcsy("FALSE", 1);
        zzb = zzcsyVar2;
        zzcsy zzcsyVar3 = new zzcsy("CDM_UNAVAILABLE", 2);
        zzc = zzcsyVar3;
        zzcsy[] zzcsyVarArr = {zzcsyVar, zzcsyVar2, zzcsyVar3};
        zzd = zzcsyVarArr;
        zze = EnumEntriesKt.enumEntries(zzcsyVarArr);
    }

    private zzcsy(String str, int i) {
    }

    public static zzcsy[] values() {
        return (zzcsy[]) zzd.clone();
    }
}
