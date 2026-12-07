package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbxw {
    public static final zzbxw zza;
    public static final zzbxw zzb;
    private static final /* synthetic */ zzbxw[] zzd;
    private static final /* synthetic */ EnumEntries zze;
    private final String zzc;

    static {
        zzbxw zzbxwVar = new zzbxw("VERSION_1", 0, "v1");
        zza = zzbxwVar;
        zzbxw zzbxwVar2 = new zzbxw("VERSION_2", 1, "v2");
        zzb = zzbxwVar2;
        zzbxw[] zzbxwVarArr = {zzbxwVar, zzbxwVar2};
        zzd = zzbxwVarArr;
        zze = EnumEntriesKt.enumEntries(zzbxwVarArr);
    }

    private zzbxw(String str, int i, String str2) {
        this.zzc = str2;
    }

    public static zzbxw[] values() {
        return (zzbxw[]) zzd.clone();
    }

    public final String zza() {
        return this.zzc;
    }
}
