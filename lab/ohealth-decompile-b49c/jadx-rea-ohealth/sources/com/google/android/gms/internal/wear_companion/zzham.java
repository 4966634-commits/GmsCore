package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzham {
    public static final zzham zza;
    public static final zzham zzb;
    public static final zzham zzc;
    public static final zzham zzd;
    private static final /* synthetic */ zzham[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zzham zzhamVar = new zzham("NOT_INITIALIZED", 0);
        zza = zzhamVar;
        zzham zzhamVar2 = new zzham("NOT_REQUIRED", 1);
        zzb = zzhamVar2;
        zzham zzhamVar3 = new zzham("PIN_OR_PATTERN_NEEDED", 2);
        zzc = zzhamVar3;
        zzham zzhamVar4 = new zzham("ACCOUNT_TRANSFER_NEEDED", 3);
        zzd = zzhamVar4;
        zzham[] zzhamVarArr = {zzhamVar, zzhamVar2, zzhamVar3, zzhamVar4};
        zze = zzhamVarArr;
        zzf = EnumEntriesKt.enumEntries(zzhamVarArr);
    }

    private zzham(String str, int i) {
    }

    public static zzham[] values() {
        return (zzham[]) zze.clone();
    }
}
