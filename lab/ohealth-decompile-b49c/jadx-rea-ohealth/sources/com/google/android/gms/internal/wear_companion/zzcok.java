package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcok implements zzckc {
    public static final zzcok zza;
    public static final zzcok zzb;
    public static final zzcok zzc;
    public static final zzcok zzd;
    public static final zzcok zze;
    public static final zzcok zzf;
    public static final zzcok zzg;
    public static final zzcok zzh;
    public static final zzcok zzi;
    public static final zzcok zzj;
    public static final zzcok zzk;
    public static final zzcok zzl;
    public static final zzcok zzm;
    public static final zzcok zzn;
    public static final zzcok zzo;
    public static final zzcok zzp;
    private static final /* synthetic */ zzcok[] zzs;
    private static final /* synthetic */ EnumEntries zzt;
    private final String zzq;
    private final String zzr;

    static {
        zzcok zzcokVar = new zzcok("RETRIEVE_ANDROID_ID_SUCCESS", 0, "pay-oobe-android-id-available", "Number of times pay setup step in OOBE had android id available");
        zza = zzcokVar;
        zzcok zzcokVar2 = new zzcok("RETRIEVE_ANDROID_ID_FAILURE", 1, "pay-oobe-android-id-unavailable", "Number of times pay setup step in OOBE had android id unavailable");
        zzb = zzcokVar2;
        zzcok zzcokVar3 = new zzcok("PENDING_INTENT_SUCCESS", 2, "pay-oobe-pending-intent-success", "Number of times getting pending intent was successful");
        zzc = zzcokVar3;
        zzcok zzcokVar4 = new zzcok("PENDING_INTENT_FAILURE", 3, "pay-oobe-pending-intent-failure", "Number of times fetching pending intent failed");
        zzd = zzcokVar4;
        zzcok zzcokVar5 = new zzcok("PHONE_SWITCHING_SESSION", 4, "pay-oobe-phone-switching", "Number of times phone switching flow is detected for gPay step");
        zze = zzcokVar5;
        zzcok zzcokVar6 = new zzcok("NON_PHONE_SWITCHING_SESSION", 5, "pay-oobe-non-phone-switching", "Number of times non phone switching flow is detected for gPay step");
        zzf = zzcokVar6;
        zzcok zzcokVar7 = new zzcok("ACCOUNT_TRANSFERRED", 6, "pay-oobe-account-transferred", "Number of times account was transferred successfully for gPay step");
        zzg = zzcokVar7;
        zzcok zzcokVar8 = new zzcok("ACCOUNT_NOT_TRANSFERRED", 7, "pay-oobe-account-not-transferred", "Number of times transferring account failed for gPay step");
        zzh = zzcokVar8;
        zzcok zzcokVar9 = new zzcok("ACCOUNT_SUPERVISED", 8, "pay-oobe-account-supervised", "Number of times gPay step was skipped because account was supervised");
        zzi = zzcokVar9;
        zzcok zzcokVar10 = new zzcok("ACCOUNT_NOT_SUPERVISED", 9, "pay-oobe-account-not-supervised", "Number of times we detected account was not supervised in gPay step");
        zzj = zzcokVar10;
        zzcok zzcokVar11 = new zzcok("NORMAL_OOBE_SETUP", 10, "pay-oobe-in-normal-setup", "Number of times we detected gPay step was checked in normal OOBE setup");
        zzk = zzcokVar11;
        zzcok zzcokVar12 = new zzcok("RESUMED_OOBE_SETUP", 11, "pay-oobe-in-resumed-setup", "Number of times we detected gPay step was checked in resumed OOBE setup");
        zzl = zzcokVar12;
        zzcok zzcokVar13 = new zzcok("HAS_SUCCEEDED", 12, "pay-oobe-has-succeeded", "Number of times gPay step was skipped because of having succeeded");
        zzm = zzcokVar13;
        zzcok zzcokVar14 = new zzcok("HAS_NOT_SUCCEEDED", 13, "pay-oobe-has-not-succeeded", "Number of times we detected gPay step has not succeeded");
        zzn = zzcokVar14;
        zzcok zzcokVar15 = new zzcok("WALLET_SKIPPED_IN_OOBE", 14, "pay-oobe-wallet_skipped_in_oobe", "Number of times gPay step was skipped in oobe");
        zzo = zzcokVar15;
        zzcok zzcokVar16 = new zzcok("WALLET_DISPLAYED_IN_OOBE", 15, "pay-oobe-wallet_displayed_in_oobe", "Number of times gPay step was displayed in oobe");
        zzp = zzcokVar16;
        zzcok[] zzcokVarArr = {zzcokVar, zzcokVar2, zzcokVar3, zzcokVar4, zzcokVar5, zzcokVar6, zzcokVar7, zzcokVar8, zzcokVar9, zzcokVar10, zzcokVar11, zzcokVar12, zzcokVar13, zzcokVar14, zzcokVar15, zzcokVar16};
        zzs = zzcokVarArr;
        zzt = EnumEntriesKt.enumEntries(zzcokVarArr);
    }

    private zzcok(String str, int i, String str2, String str3) {
        this.zzq = str2;
        this.zzr = str3;
    }

    public static zzcok[] values() {
        return (zzcok[]) zzs.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzq;
    }
}
