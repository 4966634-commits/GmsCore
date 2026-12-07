package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzhan {
    public static final zzhan zza;
    public static final zzhan zzb;
    public static final zzhan zzc;
    private static final /* synthetic */ zzhan[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzhan zzhanVar = new zzhan("SUCCESS", 0);
        zza = zzhanVar;
        zzhan zzhanVar2 = new zzhan("FAILED_ACCOUNT_NOT_MATCH", 1);
        zzb = zzhanVar2;
        zzhan zzhanVar3 = new zzhan("FAILED_UNKNOWN", 2);
        zzc = zzhanVar3;
        zzhan[] zzhanVarArr = {zzhanVar, zzhanVar2, zzhanVar3};
        zzd = zzhanVarArr;
        zze = EnumEntriesKt.enumEntries(zzhanVarArr);
    }

    private zzhan(String str, int i) {
    }

    public static zzhan[] values() {
        return (zzhan[]) zzd.clone();
    }
}
