package com.google.android.libraries.wear.protogen.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zze {
    public static final zze zza;
    public static final zze zzb;
    public static final zze zzc;
    private static final /* synthetic */ zze[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zze zzeVar = new zze("UNKNOWN", 0);
        zza = zzeVar;
        zze zzeVar2 = new zze("LOCAL", 1);
        zzb = zzeVar2;
        zze zzeVar3 = new zze("REMOTE", 2);
        zzc = zzeVar3;
        zze[] zzeVarArr = {zzeVar, zzeVar2, zzeVar3};
        zzd = zzeVarArr;
        zze = EnumEntriesKt.enumEntries(zzeVarArr);
    }

    private zze(String str, int i) {
    }

    public static zze[] values() {
        return (zze[]) zzd.clone();
    }

    public final SettingResult zza(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return SettingResult.INSTANCE.present(this, value);
    }
}
