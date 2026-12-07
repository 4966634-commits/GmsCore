package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzdqq {
    public static final zzdqq zza;
    public static final zzdqq zzb;
    public static final zzdqq zzc;
    public static final zzdqq zzd;
    public static final zzdqq zze;
    private static final /* synthetic */ zzdqq[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzdqq zzdqqVar = new zzdqq("ERROR_CONNECTION_CONFIGS_NOT_FOUND", 0);
        zza = zzdqqVar;
        zzdqq zzdqqVar2 = new zzdqq("ERROR_CONNECTION_CONFIG_FOR_DEVICE_NOT_FOUND", 1);
        zzb = zzdqqVar2;
        zzdqq zzdqqVar3 = new zzdqq("ERROR_ADDRESS_FOR_DEVICE_NOT_FOUND", 2);
        zzc = zzdqqVar3;
        zzdqq zzdqqVar4 = new zzdqq("ERROR_ASSOCIATING_ACCOUNT_FOR_FAST_PAIR", 3);
        zzd = zzdqqVar4;
        zzdqq zzdqqVar5 = new zzdqq("ERROR_INVALID_ADDRESS", 4);
        zze = zzdqqVar5;
        zzdqq[] zzdqqVarArr = {zzdqqVar, zzdqqVar2, zzdqqVar3, zzdqqVar4, zzdqqVar5};
        zzf = zzdqqVarArr;
        zzg = EnumEntriesKt.enumEntries(zzdqqVarArr);
    }

    private zzdqq(String str, int i) {
    }

    public static zzdqq[] values() {
        return (zzdqq[]) zzf.clone();
    }
}
