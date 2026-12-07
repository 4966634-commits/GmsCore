package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzibo {
    public static final zzibo zza;
    public static final zzibo zzb;
    public static final zzibo zzc;
    private static final /* synthetic */ zzibo[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzibo zziboVar = new zzibo("UNKNOWN_REASON", 0);
        zza = zziboVar;
        zzibo zziboVar2 = new zzibo("NO_SESSION_IN_PROGRESS", 1);
        zzb = zziboVar2;
        zzibo zziboVar3 = new zzibo("PHOTO_IDS_NOT_PERSISTED", 2);
        zzc = zziboVar3;
        zzibo[] zziboVarArr = {zziboVar, zziboVar2, zziboVar3};
        zzd = zziboVarArr;
        zze = EnumEntriesKt.enumEntries(zziboVarArr);
    }

    private zzibo(String str, int i) {
    }

    public static zzibo[] values() {
        return (zzibo[]) zzd.clone();
    }
}
