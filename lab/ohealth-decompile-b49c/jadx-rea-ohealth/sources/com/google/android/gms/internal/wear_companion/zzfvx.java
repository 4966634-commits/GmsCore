package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzfvx {
    public static final zzfvx zza;
    public static final zzfvx zzb;
    public static final zzfvx zzc;
    private static final /* synthetic */ zzfvx[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzfvx zzfvxVar = new zzfvx("TCP", 0);
        zza = zzfvxVar;
        zzfvx zzfvxVar2 = new zzfvx("UDP", 1);
        zzb = zzfvxVar2;
        zzfvx zzfvxVar3 = new zzfvx("UDP_V2", 2);
        zzc = zzfvxVar3;
        zzfvx[] zzfvxVarArr = {zzfvxVar, zzfvxVar2, zzfvxVar3};
        zzd = zzfvxVarArr;
        zze = EnumEntriesKt.enumEntries(zzfvxVarArr);
    }

    private zzfvx(String str, int i) {
    }

    public static zzfvx[] values() {
        return (zzfvx[]) zzd.clone();
    }
}
