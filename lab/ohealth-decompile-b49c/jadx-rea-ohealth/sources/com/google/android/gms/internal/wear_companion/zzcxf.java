package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcxf {
    public static final zzcxf zza;
    public static final zzcxf zzb;
    public static final zzcxf zzc;
    private static final /* synthetic */ zzcxf[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzcxf zzcxfVar = new zzcxf("PROFILE_ID", 0);
        zza = zzcxfVar;
        zzcxf zzcxfVar2 = new zzcxf("REGULAR_CONTACT_ID", 1);
        zzb = zzcxfVar2;
        zzcxf zzcxfVar3 = new zzcxf("REGULAR_RAW_CONTACT_ID", 2);
        zzc = zzcxfVar3;
        zzcxf[] zzcxfVarArr = {zzcxfVar, zzcxfVar2, zzcxfVar3};
        zzd = zzcxfVarArr;
        zze = EnumEntriesKt.enumEntries(zzcxfVarArr);
    }

    private zzcxf(String str, int i) {
    }

    public static zzcxf[] values() {
        return (zzcxf[]) zzd.clone();
    }
}
