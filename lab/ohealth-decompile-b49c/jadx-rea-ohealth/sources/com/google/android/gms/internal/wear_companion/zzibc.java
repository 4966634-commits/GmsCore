package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzibc {
    public static final zzibc zza;
    public static final zzibc zzb;
    public static final zzibc zzc;
    public static final zzibc zzd;
    public static final zzibc zze;
    public static final zzibc zzf;
    public static final zzibc zzg;
    private static final /* synthetic */ zzibc[] zzh;
    private static final /* synthetic */ EnumEntries zzi;

    static {
        zzibc zzibcVar = new zzibc("UNKNOWN_STATUS", 0);
        zza = zzibcVar;
        zzibc zzibcVar2 = new zzibc("NO_SESSION_IN_PROGRESS", 1);
        zzb = zzibcVar2;
        zzibc zzibcVar3 = new zzibc("COMMITTED", 2);
        zzc = zzibcVar3;
        zzibc zzibcVar4 = new zzibc("ABORTED_UNKNOWN_ERROR", 3);
        zzd = zzibcVar4;
        zzibc zzibcVar5 = new zzibc("ABORTED_PREEMPTED", 4);
        zze = zzibcVar5;
        zzibc zzibcVar6 = new zzibc("ABORTED_MANUALLY", 5);
        zzf = zzibcVar6;
        zzibc zzibcVar7 = new zzibc("ABORTED_WHILE_SESSION_STARTING", 6);
        zzg = zzibcVar7;
        zzibc[] zzibcVarArr = {zzibcVar, zzibcVar2, zzibcVar3, zzibcVar4, zzibcVar5, zzibcVar6, zzibcVar7};
        zzh = zzibcVarArr;
        zzi = EnumEntriesKt.enumEntries(zzibcVarArr);
    }

    private zzibc(String str, int i) {
    }

    public static zzibc[] values() {
        return (zzibc[]) zzh.clone();
    }
}
