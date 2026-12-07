package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbuv {
    public static final zzbuv zza;
    public static final zzbuv zzb;
    public static final zzbuv zzc;
    public static final zzbuv zzd;
    public static final zzbuv zze;
    private static final /* synthetic */ zzbuv[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzbuv zzbuvVar = new zzbuv("NOT_STARTED", 0);
        zza = zzbuvVar;
        zzbuv zzbuvVar2 = new zzbuv("STARTED", 1);
        zzb = zzbuvVar2;
        zzbuv zzbuvVar3 = new zzbuv("PAUSED", 2);
        zzc = zzbuvVar3;
        zzbuv zzbuvVar4 = new zzbuv("RESUMED", 3);
        zzd = zzbuvVar4;
        zzbuv zzbuvVar5 = new zzbuv("FINISHED", 4);
        zze = zzbuvVar5;
        zzbuv[] zzbuvVarArr = {zzbuvVar, zzbuvVar2, zzbuvVar3, zzbuvVar4, zzbuvVar5};
        zzf = zzbuvVarArr;
        zzg = EnumEntriesKt.enumEntries(zzbuvVarArr);
    }

    private zzbuv(String str, int i) {
    }

    public static zzbuv[] values() {
        return (zzbuv[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return name();
    }
}
