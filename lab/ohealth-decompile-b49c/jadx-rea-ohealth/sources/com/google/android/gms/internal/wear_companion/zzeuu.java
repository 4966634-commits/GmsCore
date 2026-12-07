package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzeuu {
    public static final zzeuu zza;
    public static final zzeuu zzb;
    public static final zzeuu zzc;
    public static final zzeuu zzd;
    public static final zzeuu zze;
    public static final zzeuu zzf;
    public static final zzeuu zzg;
    public static final zzeuu zzh;
    public static final zzeuu zzi;
    public static final zzeuu zzj;
    public static final zzeuu zzk;
    private static final /* synthetic */ zzeuu[] zzl;
    private static final /* synthetic */ EnumEntries zzm;

    static {
        zzeuu zzeuuVar = new zzeuu("BRIDGING_DISABLED_BY_APP", 0);
        zza = zzeuuVar;
        zzeuu zzeuuVar2 = new zzeuu("DEFAULT_BLOCKED_APP", 1);
        zzb = zzeuuVar2;
        zzeuu zzeuuVar3 = new zzeuu("DUPLICATE_NOTIFICATION_UPDATE", 2);
        zzc = zzeuuVar3;
        zzeuu zzeuuVar4 = new zzeuu("LOCAL_ONLY_NOTIFICATION", 3);
        zzd = zzeuuVar4;
        zzeuu zzeuuVar5 = new zzeuu("MEDIA_NOTIFICATION", 4);
        zze = zzeuuVar5;
        zzeuu zzeuuVar6 = new zzeuu("NON_CLEARABLE_NOTIFICATION", 5);
        zzf = zzeuuVar6;
        zzeuu zzeuuVar7 = new zzeuu("NO_BRIDGEABLE_CONTENT", 6);
        zzg = zzeuuVar7;
        zzeuu zzeuuVar8 = new zzeuu("PRIVATE_SPACE_NOTIFICATION", 7);
        zzh = zzeuuVar8;
        zzeuu zzeuuVar9 = new zzeuu("SILENT_NOTIFICATION", 8);
        zzi = zzeuuVar9;
        zzeuu zzeuuVar10 = new zzeuu("SUSPENDED_APP", 9);
        zzj = zzeuuVar10;
        zzeuu zzeuuVar11 = new zzeuu("USER_MUTED_APP", 10);
        zzk = zzeuuVar11;
        zzeuu[] zzeuuVarArr = {zzeuuVar, zzeuuVar2, zzeuuVar3, zzeuuVar4, zzeuuVar5, zzeuuVar6, zzeuuVar7, zzeuuVar8, zzeuuVar9, zzeuuVar10, zzeuuVar11};
        zzl = zzeuuVarArr;
        zzm = EnumEntriesKt.enumEntries(zzeuuVarArr);
    }

    private zzeuu(String str, int i) {
    }

    public static zzeuu[] values() {
        return (zzeuu[]) zzl.clone();
    }
}
