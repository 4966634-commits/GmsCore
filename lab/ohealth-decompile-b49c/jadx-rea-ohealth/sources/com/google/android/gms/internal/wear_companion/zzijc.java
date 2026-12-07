package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzijc {
    public static final zzijc zza;
    public static final zzijc zzb;
    public static final zzijc zzc;
    private static final /* synthetic */ zzijc[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzijc zzijcVar = new zzijc("CHANNEL_FAILED", 0);
        zza = zzijcVar;
        zzijc zzijcVar2 = new zzijc("RESPONSE_TIMED_OUT", 1);
        zzb = zzijcVar2;
        zzijc zzijcVar3 = new zzijc("REQUEST_WRITE_ERROR", 2);
        zzc = zzijcVar3;
        zzijc[] zzijcVarArr = {zzijcVar, zzijcVar2, zzijcVar3};
        zzd = zzijcVarArr;
        zze = EnumEntriesKt.enumEntries(zzijcVarArr);
    }

    private zzijc(String str, int i) {
    }

    public static zzijc[] values() {
        return (zzijc[]) zzd.clone();
    }
}
