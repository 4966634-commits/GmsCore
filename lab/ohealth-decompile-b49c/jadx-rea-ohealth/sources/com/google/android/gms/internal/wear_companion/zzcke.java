package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcke implements zzckc {
    public static final zzcke zza;
    private static final /* synthetic */ zzcke[] zzc;
    private static final /* synthetic */ EnumEntries zzd;
    private final String zzb = "setup-session-timer";

    static {
        zzcke zzckeVar = new zzcke("COMPANION_SETUP_SESSION_TIMER", 0, "setup-session-timer", "Timer for how long users take to complete the setup session");
        zza = zzckeVar;
        zzcke[] zzckeVarArr = {zzckeVar};
        zzc = zzckeVarArr;
        zzd = EnumEntriesKt.enumEntries(zzckeVarArr);
    }

    private zzcke(String str, int i, String str2, String str3) {
    }

    public static zzcke[] values() {
        return (zzcke[]) zzc.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzb;
    }
}
