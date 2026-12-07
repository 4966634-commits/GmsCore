package com.google.android.gms.internal.wear_companion;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzenv {
    public static final zzenv zza;
    public static final zzenv zzb;
    public static final zzenv zzc;
    public static final zzenv zzd;
    public static final zzenv zze;
    public static final zzenv zzf;
    public static final zzenv zzg;
    public static final zzenv zzh;
    public static final zzenv zzi;
    private static final /* synthetic */ zzenv[] zzk;
    private static final /* synthetic */ EnumEntries zzl;
    private final int zzj;

    static {
        zzenv zzenvVar = new zzenv(LanConstants.STATE_DISCONNECTED, 0, -1);
        zza = zzenvVar;
        zzenv zzenvVar2 = new zzenv("CELLULAR", 1, 0);
        zzb = zzenvVar2;
        zzenv zzenvVar3 = new zzenv("WIFI", 2, 1);
        zzc = zzenvVar3;
        zzenv zzenvVar4 = new zzenv("BLUETOOTH", 3, 2);
        zzd = zzenvVar4;
        zzenv zzenvVar5 = new zzenv("ETHERNET", 4, 3);
        zze = zzenvVar5;
        zzenv zzenvVar6 = new zzenv("VPN", 5, 4);
        zzf = zzenvVar6;
        zzenv zzenvVar7 = new zzenv("WIFI_AWARE", 6, 5);
        zzg = zzenvVar7;
        zzenv zzenvVar8 = new zzenv("LOWPAN", 7, 6);
        zzh = zzenvVar8;
        zzenv zzenvVar9 = new zzenv("UNKNOWN", 8, Integer.MAX_VALUE);
        zzi = zzenvVar9;
        zzenv[] zzenvVarArr = {zzenvVar, zzenvVar2, zzenvVar3, zzenvVar4, zzenvVar5, zzenvVar6, zzenvVar7, zzenvVar8, zzenvVar9};
        zzk = zzenvVarArr;
        zzl = EnumEntriesKt.enumEntries(zzenvVarArr);
    }

    private zzenv(String str, int i, int i2) {
        this.zzj = i2;
    }

    public static zzenv[] values() {
        return (zzenv[]) zzk.clone();
    }

    public final int zza() {
        return this.zzj;
    }
}
