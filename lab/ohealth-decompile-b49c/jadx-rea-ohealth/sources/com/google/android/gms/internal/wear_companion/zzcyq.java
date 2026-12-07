package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcyq {
    public static final zzcyq zza;
    public static final zzcyq zzb;
    public static final zzcyq zzc;
    public static final zzcyq zzd;
    public static final zzcyq zze;
    private static final /* synthetic */ zzcyq[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzcyq zzcyqVar = new zzcyq("UNKNOWN", 0);
        zza = zzcyqVar;
        zzcyq zzcyqVar2 = new zzcyq(zza.zzb.zzh, 1);
        zzb = zzcyqVar2;
        zzcyq zzcyqVar3 = new zzcyq("CANCELLED", 2);
        zzc = zzcyqVar3;
        zzcyq zzcyqVar4 = new zzcyq("TARGET_NODE_NOT_CONNECTED", 3);
        zzd = zzcyqVar4;
        zzcyq zzcyqVar5 = new zzcyq("INVALID_TARGET_NODE", 4);
        zze = zzcyqVar5;
        zzcyq[] zzcyqVarArr = {zzcyqVar, zzcyqVar2, zzcyqVar3, zzcyqVar4, zzcyqVar5};
        zzf = zzcyqVarArr;
        zzg = EnumEntriesKt.enumEntries(zzcyqVarArr);
    }

    private zzcyq(String str, int i) {
    }

    public static zzcyq[] values() {
        return (zzcyq[]) zzf.clone();
    }
}
