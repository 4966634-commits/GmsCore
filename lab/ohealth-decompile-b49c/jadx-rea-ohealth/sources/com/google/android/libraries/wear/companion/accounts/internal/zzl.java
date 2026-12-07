package com.google.android.libraries.wear.companion.accounts.internal;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class zzl {
    public static final zzl zza;
    public static final zzl zzb;
    public static final zzl zzc;
    private static final /* synthetic */ zzl[] zzd;
    private static final /* synthetic */ EnumEntries zze;

    static {
        zzl zzlVar = new zzl("UNKNOWN", 0);
        zza = zzlVar;
        zzl zzlVar2 = new zzl("IO_ERROR", 1);
        zzb = zzlVar2;
        zzl zzlVar3 = new zzl(LanConstants.STATE_DISCONNECTED, 2);
        zzc = zzlVar3;
        zzl[] zzlVarArr = {zzlVar, zzlVar2, zzlVar3};
        zzd = zzlVarArr;
        zze = EnumEntriesKt.enumEntries(zzlVarArr);
    }

    private zzl(String str, int i) {
    }

    public static zzl[] values() {
        return (zzl[]) zzd.clone();
    }
}
