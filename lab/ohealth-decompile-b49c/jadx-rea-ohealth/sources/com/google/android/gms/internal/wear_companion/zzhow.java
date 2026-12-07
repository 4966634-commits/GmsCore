package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@VisibleForTesting
/* loaded from: classes3.dex */
public final class zzhow {
    public static final zzhow zza;
    public static final zzhow zzb;
    public static final zzhow zzc;
    public static final zzhow zzd;
    public static final zzhow zze;
    public static final zzhow zzf;
    public static final zzhow zzg;
    public static final zzhow zzh;
    private static final /* synthetic */ zzhow[] zzi;
    private static final /* synthetic */ EnumEntries zzj;

    static {
        zzhow zzhowVar = new zzhow("CREATE_CONNECTION_CONFIG", 0);
        zza = zzhowVar;
        zzhow zzhowVar2 = new zzhow("FIND_CONNECTION_CONFIG", 1);
        zzb = zzhowVar2;
        zzhow zzhowVar3 = new zzhow("WAIT_FOR_WATCH_READY", 2);
        zzc = zzhowVar3;
        zzhow zzhowVar4 = new zzhow("GET_SETUP_CAPABILITIES", 3);
        zzd = zzhowVar4;
        zzhow zzhowVar5 = new zzhow("SET_TETHER_CONFIG", 4);
        zze = zzhowVar5;
        zzhow zzhowVar6 = new zzhow("SYNC_TIME_ON_WATCH", 5);
        zzf = zzhowVar6;
        zzhow zzhowVar7 = new zzhow("SYNC_LANGUAGE_ON_WATCH", 6);
        zzg = zzhowVar7;
        zzhow zzhowVar8 = new zzhow("REFRESH_WATCH_API", 7);
        zzh = zzhowVar8;
        zzhow[] zzhowVarArr = {zzhowVar, zzhowVar2, zzhowVar3, zzhowVar4, zzhowVar5, zzhowVar6, zzhowVar7, zzhowVar8};
        zzi = zzhowVarArr;
        zzj = EnumEntriesKt.enumEntries(zzhowVarArr);
    }

    private zzhow(String str, int i) {
    }

    public static zzhow[] values() {
        return (zzhow[]) zzi.clone();
    }

    public final int zza() {
        return ((ordinal() + 1) * 100) / values().length;
    }
}
