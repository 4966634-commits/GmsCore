package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zze {
    public static final zze zza;
    public static final zze zzb;
    public static final zze zzc;
    public static final zze zzd;
    private static final /* synthetic */ zze[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zze zzeVar = new zze("UNKNOWN", 0);
        zza = zzeVar;
        zze zzeVar2 = new zze(DeviceTypes.WATCH, 1);
        zzb = zzeVar2;
        zze zzeVar3 = new zze("WATCH_TRANSFER", 2);
        zzc = zzeVar3;
        zze zzeVar4 = new zze("COMPANION", 3);
        zzd = zzeVar4;
        zze[] zzeVarArr = {zzeVar, zzeVar2, zzeVar3, zzeVar4};
        zze = zzeVarArr;
        zzf = EnumEntriesKt.enumEntries(zzeVarArr);
    }

    private zze(String str, int i) {
    }

    public static zze[] values() {
        return (zze[]) zze.clone();
    }
}
