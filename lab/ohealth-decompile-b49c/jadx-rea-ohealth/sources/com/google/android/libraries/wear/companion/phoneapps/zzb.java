package com.google.android.libraries.wear.companion.phoneapps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zzb {
    public static final zzb zza;
    public static final zzb zzb;
    private static final /* synthetic */ zzb[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzb zzbVar = new zzb("INSTALLED", 0);
        zza = zzbVar;
        zzb zzbVar2 = new zzb("UNINSTALLED", 1);
        zzb = zzbVar2;
        zzb[] zzbVarArr = {zzbVar, zzbVar2};
        zzc = zzbVarArr;
        zzd = EnumEntriesKt.enumEntries(zzbVarArr);
    }

    private zzb(String str, int i) {
    }

    public static zzb[] values() {
        return (zzb[]) zzc.clone();
    }
}
