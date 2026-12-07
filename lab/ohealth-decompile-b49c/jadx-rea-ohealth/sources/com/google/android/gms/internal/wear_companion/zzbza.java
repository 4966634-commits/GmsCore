package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbza {
    public static final zzbyz zza;
    public static final zzbza zzb;
    public static final zzbza zzc;
    public static final zzbza zzd;
    private static final /* synthetic */ zzbza[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zzbza zzbzaVar = new zzbza("ON", 0);
        zzb = zzbzaVar;
        zzbza zzbzaVar2 = new zzbza("OFF", 1);
        zzc = zzbzaVar2;
        zzbza zzbzaVar3 = new zzbza("ERROR", 2);
        zzd = zzbzaVar3;
        zzbza[] zzbzaVarArr = {zzbzaVar, zzbzaVar2, zzbzaVar3};
        zze = zzbzaVarArr;
        zzf = EnumEntriesKt.enumEntries(zzbzaVarArr);
        zza = new zzbyz(null);
    }

    private zzbza(String str, int i) {
    }

    public static zzbza[] values() {
        return (zzbza[]) zze.clone();
    }
}
