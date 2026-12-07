package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzibk {
    public static final zzibk zza;
    public static final zzibk zzb;
    public static final zzibk zzc;
    public static final zzibk zzd;
    public static final zzibk zze;
    private static final /* synthetic */ zzibk[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzibk zzibkVar = new zzibk("UNKNOWN_REASON", 0);
        zza = zzibkVar;
        zzibk zzibkVar2 = new zzibk("OTHER_SESSION_IN_PROGRESS", 1);
        zzb = zzibkVar2;
        zzibk zzibkVar3 = new zzibk("INVALID_ARGUMENTS_PASSED", 2);
        zzc = zzibkVar3;
        zzibk zzibkVar4 = new zzibk("COULD_NOT_BIND_TO_WATCH_FACE", 3);
        zzd = zzibkVar4;
        zzibk zzibkVar5 = new zzibk("HEADLESS_WATCH_FACE_NOT_AVAILABLE", 4);
        zze = zzibkVar5;
        zzibk[] zzibkVarArr = {zzibkVar, zzibkVar2, zzibkVar3, zzibkVar4, zzibkVar5};
        zzf = zzibkVarArr;
        zzg = EnumEntriesKt.enumEntries(zzibkVarArr);
    }

    private zzibk(String str, int i) {
    }

    public static zzibk[] values() {
        return (zzibk[]) zzf.clone();
    }
}
