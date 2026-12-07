package com.google.android.gms.internal.wear_companion;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcot {
    public static final zzcot zza;
    public static final zzcot zzb;
    private static final /* synthetic */ zzcot[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzcot zzcotVar = new zzcot("IO_ERROR", 0);
        zza = zzcotVar;
        zzcot zzcotVar2 = new zzcot(LanConstants.STATE_DISCONNECTED, 1);
        zzb = zzcotVar2;
        zzcot[] zzcotVarArr = {zzcotVar, zzcotVar2};
        zzc = zzcotVarArr;
        zzd = EnumEntriesKt.enumEntries(zzcotVarArr);
    }

    private zzcot(String str, int i) {
    }

    public static zzcot[] values() {
        return (zzcot[]) zzc.clone();
    }
}
