package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcod implements zzbpk, zzckc {
    public static final zzcod zza;
    public static final zzcod zzb;
    public static final zzcod zzc;
    public static final zzcod zzd;
    private static final /* synthetic */ zzcod[] zzg;
    private static final /* synthetic */ EnumEntries zzh;
    private final String zze;
    private final String zzf;

    static {
        zzcod zzcodVar = new zzcod("NOTIFICATION_FREQUENCY_1MIN_COUNT", 0, "notification-frequency-1min-count", "Counts number of notifications updates in 1 minute intervals");
        zza = zzcodVar;
        zzcod zzcodVar2 = new zzcod("NOTIFICATION_FREQUENCY_5MIN_COUNT", 1, "notification-frequency-5min-count", "Counts number of notifications updates in 5 minute intervals");
        zzb = zzcodVar2;
        zzcod zzcodVar3 = new zzcod("NOTIFICATION_FREQUENCY_15MIN_COUNT", 2, "notification-frequency-15min-count", "Counts number of notifications updates in 15 minute intervals");
        zzc = zzcodVar3;
        zzcod zzcodVar4 = new zzcod("NOTIFICATION_FREQUENCY_60MIN_COUNT", 3, "notification-frequency-60min-count", "Counts number of notifications updates in 60 minute intervals");
        zzd = zzcodVar4;
        zzcod[] zzcodVarArr = {zzcodVar, zzcodVar2, zzcodVar3, zzcodVar4};
        zzg = zzcodVarArr;
        zzh = EnumEntriesKt.enumEntries(zzcodVarArr);
    }

    private zzcod(String str, int i, String str2, String str3) {
        this.zze = str2;
        this.zzf = str3;
    }

    public static zzcod[] values() {
        return (zzcod[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpk
    public final String zza() {
        return "companion-sdk-android:".concat(String.valueOf(this.zze));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpk
    public final zzbpl zzc() {
        return zzbpl.zza;
    }
}
