package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zzg {
    public static final zzg zza;
    public static final zzg zzb;
    private static final /* synthetic */ zzg[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzg zzgVar = new zzg("IOS", 0);
        zza = zzgVar;
        zzg zzgVar2 = new zzg("ANDROID", 1);
        zzb = zzgVar2;
        zzg[] zzgVarArr = {zzgVar, zzgVar2};
        zzc = zzgVarArr;
        zzd = EnumEntriesKt.enumEntries(zzgVarArr);
    }

    private zzg(String str, int i) {
    }

    public static zzg[] values() {
        return (zzg[]) zzc.clone();
    }
}
