package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcol implements zzckc {
    public static final zzcol zza;
    public static final zzcol zzb;
    public static final zzcol zzc;
    public static final zzcol zzd;
    public static final zzcol zze;
    public static final zzcol zzf;
    public static final zzcol zzg;
    public static final zzcol zzh;
    public static final zzcol zzi;
    public static final zzcol zzj;
    public static final zzcol zzk;
    public static final zzcol zzl;
    public static final zzcol zzm;
    public static final zzcol zzn;
    public static final zzcol zzo;
    public static final zzcol zzp;
    public static final zzcol zzq;
    public static final zzcol zzr;
    public static final zzcol zzs;
    public static final zzcol zzt;
    public static final zzcol zzu;
    public static final zzcol zzv;
    private static final /* synthetic */ zzcol[] zzy;
    private static final /* synthetic */ EnumEntries zzz;
    private final String zzw;
    private final String zzx;

    static {
        zzcol zzcolVar = new zzcol("PHONE_SWITCHING_START_VIA_WATCH_DISCOVERY", 0, "phone-switching-start-via-watch-discovery", "Number of times phone switching started via watch discovery");
        zza = zzcolVar;
        zzcol zzcolVar2 = new zzcol("PHONE_SWITCHING_START_VIA_CDM_DISCOVERY", 1, "phone-switching-start-via-cdm-discovery", "Number of times phone switching started via CDM discovery");
        zzb = zzcolVar2;
        zzcol zzcolVar3 = new zzcol("PHONE_SWITCHING_VIA_COMPANION_SETTINGS", 2, "phone-switching-via-companion-settings", "Number of times phone switching initiated via Companion app settings");
        zzc = zzcolVar3;
        zzcol zzcolVar4 = new zzcol("PHONE_SWITCHING_VIA_PHONE_RESTORE", 3, "phone-switching-via-phone-restore", "Number of times phone switching initiated via watch transfer broadcast from phone restore");
        zzd = zzcolVar4;
        zzcol zzcolVar5 = new zzcol("PHONE_SWITCHING_VIA_FAST_PAIR", 4, "phone-switching-via-fast-pair", "Number of times phone switching initiated via fast pair");
        zze = zzcolVar5;
        zzcol zzcolVar6 = new zzcol("PHONE_SWITCHING_ACCOUNT_MATCH_FAILED", 5, "phone-switching-account-match-failed", "Number of times account match failed during phone switching");
        zzf = zzcolVar6;
        zzcol zzcolVar7 = new zzcol("PHONE_SWITCHING_ACCOUNT_MATCH_SUCCESS", 6, "phone-switching-account-match-success", "Number of times account match succeeded during phone switching");
        zzg = zzcolVar7;
        zzcol zzcolVar8 = new zzcol("PHONE_SWITCHING_CONNECT_SUCCESS", 7, "phone-switching-connect-success", "Number of times phone switching connect is successful");
        zzh = zzcolVar8;
        zzcol zzcolVar9 = new zzcol("PHONE_SWITCHING_SOURCE_CDM_DISCOVERY_WATCH_SETTINGS", 8, "phone-switching-source-cdm-watch-settings", "Number of times phone switching is requested via watch settings and paired via CDM");
        zzi = zzcolVar9;
        zzcol zzcolVar10 = new zzcol("PHONE_SWITCHING_SOURCE_CDM_DISCOVERY_WATCH_TRANSFER", 9, "phone-switching-source-cdm-watch-transfer", "Number of times phone switching is requested via watch transfer flow and paired via CDM");
        zzj = zzcolVar10;
        zzcol zzcolVar11 = new zzcol("PHONE_SWITCHING_SOURCE_CDM_DISCOVERY_COMPANION_SETTINGS", 10, "phone-switching-source-cdm-companion-settings", "Number of times phone switching is requested via companion settings and paired via CDM");
        zzk = zzcolVar11;
        zzcol zzcolVar12 = new zzcol("PHONE_SWITCHING_SOURCE_FAST_PAIR_WATCH_SETTINGS", 11, "phone-switching-source-fastpair-watch-settings", "Number of times phone switching is requested via watch settings and paired via FastPair");
        zzl = zzcolVar12;
        zzcol zzcolVar13 = new zzcol("PHONE_SWITCHING_SOURCE_FAST_PAIR_WATCH_TRANSFER", 12, "phone-switching-source-fastpair-watch-transfer", "Number of times phone switching is requested via watch transfer flow and paired via FastPair");
        zzm = zzcolVar13;
        zzcol zzcolVar14 = new zzcol("PHONE_SWITCHING_SOURCE_FAST_PAIR_COMPANION_SETTINGS", 13, "phone-switching-source-fastpair-companion-settings", "Number of times phone switching is requested via companion settings and paired via FastPair");
        zzn = zzcolVar14;
        zzcol zzcolVar15 = new zzcol("PHONE_SWITCHING_ENABLE_COMPLETE", 14, "phone-switching-enable-complete", "Number of times phone switching is successfully enabled");
        zzo = zzcolVar15;
        zzcol zzcolVar16 = new zzcol("PHONE_SWITCHING_ENABLE_UNAVAILABLE", 15, "phone-switching-enable-error-unavailable", "Number of times phone switching is requested but not enabled because it is unavailable");
        zzp = zzcolVar16;
        zzcol zzcolVar17 = new zzcol("PHONE_SWITCHING_ENABLE_NO_GOOGLE_ACCOUNT", 16, "phone-switching-enable-error-no-google-account", "Number of times phone switching is requested but not enabled because there is no Google account present");
        zzq = zzcolVar17;
        zzcol zzcolVar18 = new zzcol("PHONE_SWITCHING_ENABLE_LOW_BATTERY", 17, "phone-switching-enable-error-low-battery", "Number of times phone switching is requested but not enabled because the battery level is insufficient");
        zzr = zzcolVar18;
        zzcol zzcolVar19 = new zzcol("PHONE_SWITCHING_ENABLE_UNKNOWN", 18, "phone-switching-enable-error-unknown", "Number of times phone switching is requested but not enabled due to an unknown state");
        zzs = zzcolVar19;
        zzcol zzcolVar20 = new zzcol("PHONE_SWITCHING_ENABLE_WATCH_LOCKED", 19, "phone-switching-enable-error-watch-locked", "Number of times phone switching is requested but not enabled because the watch is locked");
        zzt = zzcolVar20;
        zzcol zzcolVar21 = new zzcol("PHONE_SWITCHING_ENABLE_WATCH_FRP_LOCKED", 20, "phone-switching-enable-error-watch-frp-locked", "Number of times phone switching is requested but not enabled because the watch is in FRP locked state");
        zzu = zzcolVar21;
        zzcol zzcolVar22 = new zzcol("PHONE_SWITCHING_ENABLE_USER_DECLINED", 21, "phone-switching-enable-error-user-declined", "Number of times phone switching is requested but not enabled because it was declined by the user on the watch");
        zzv = zzcolVar22;
        zzcol[] zzcolVarArr = {zzcolVar, zzcolVar2, zzcolVar3, zzcolVar4, zzcolVar5, zzcolVar6, zzcolVar7, zzcolVar8, zzcolVar9, zzcolVar10, zzcolVar11, zzcolVar12, zzcolVar13, zzcolVar14, zzcolVar15, zzcolVar16, zzcolVar17, zzcolVar18, zzcolVar19, zzcolVar20, zzcolVar21, zzcolVar22};
        zzy = zzcolVarArr;
        zzz = EnumEntriesKt.enumEntries(zzcolVarArr);
    }

    private zzcol(String str, int i, String str2, String str3) {
        this.zzw = str2;
        this.zzx = str3;
    }

    public static zzcol[] values() {
        return (zzcol[]) zzy.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzw;
    }
}
