package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zziaz {
    public static final zziaz zza;
    public static final zziaz zzb;
    private static final /* synthetic */ zziaz[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zziaz zziazVar = new zziaz("CHANNEL_FAILED", 0);
        zza = zziazVar;
        zziaz zziazVar2 = new zziaz("RESPONSE_TIMED_OUT", 1);
        zzb = zziazVar2;
        zziaz[] zziazVarArr = {zziazVar, zziazVar2};
        zzc = zziazVarArr;
        zzd = EnumEntriesKt.enumEntries(zziazVarArr);
    }

    private zziaz(String str, int i) {
    }

    public static zziaz[] values() {
        return (zziaz[]) zzc.clone();
    }
}
