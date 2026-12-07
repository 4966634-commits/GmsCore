package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzfvh {
    public static final zzfvh zza;
    public static final zzfvh zzb;
    public static final zzfvh zzc;
    private static final /* synthetic */ zzfvh[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzfvh zzfvhVar = new zzfvh("ACCEPTING_HANDSHAKE", 0);
        zza = zzfvhVar;
        zzfvh zzfvhVar2 = new zzfvh("ACKNOWLEDGED", 1);
        zzb = zzfvhVar2;
        zzfvh zzfvhVar3 = new zzfvh("PASSED", 2);
        zzc = zzfvhVar3;
        zzfvh[] zzfvhVarArr = {zzfvhVar, zzfvhVar2, zzfvhVar3};
        zzd = zzfvhVarArr;
        zze = EnumEntriesKt.enumEntries(zzfvhVarArr);
    }

    private zzfvh(String str, int i) {
    }

    public static zzfvh[] values() {
        return (zzfvh[]) zzd.clone();
    }
}
