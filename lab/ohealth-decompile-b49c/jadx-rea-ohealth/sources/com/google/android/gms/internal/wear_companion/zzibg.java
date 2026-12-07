package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzibg {
    public static final zzibg zza;
    public static final zzibg zzb;
    public static final zzibg zzc;
    public static final zzibg zzd;
    public static final zzibg zze;
    private static final /* synthetic */ zzibg[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        zzibg zzibgVar = new zzibg("UNKNOWN_REASON", 0);
        zza = zzibgVar;
        zzibg zzibgVar2 = new zzibg("OTHER_SESSION_IN_PROGRESS", 1);
        zzb = zzibgVar2;
        zzibg zzibgVar3 = new zzibg("INVALID_ARGUMENTS_PASSED", 2);
        zzc = zzibgVar3;
        zzibg zzibgVar4 = new zzibg("COULD_NOT_BIND_TO_WATCH_FACE", 3);
        zzd = zzibgVar4;
        zzibg zzibgVar5 = new zzibg("HEADLESS_WATCH_FACE_NOT_AVAILABLE", 4);
        zze = zzibgVar5;
        zzibg[] zzibgVarArr = {zzibgVar, zzibgVar2, zzibgVar3, zzibgVar4, zzibgVar5};
        zzf = zzibgVarArr;
        zzg = EnumEntriesKt.enumEntries(zzibgVarArr);
    }

    private zzibg(String str, int i) {
    }

    public static zzibg[] values() {
        return (zzibg[]) zzf.clone();
    }
}
