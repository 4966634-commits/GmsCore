package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzgvh implements zzckc {
    public static final zzgvh zza;
    public static final zzgvh zzb;
    public static final zzgvh zzc;
    public static final zzgvh zzd;
    public static final zzgvh zze;
    public static final zzgvh zzf;
    public static final zzgvh zzg;
    public static final zzgvh zzh;
    public static final zzgvh zzi;
    public static final zzgvh zzj;
    public static final zzgvh zzk;
    public static final zzgvh zzl;
    public static final zzgvh zzm;
    public static final zzgvh zzn;
    public static final zzgvh zzo;
    public static final zzgvh zzp;
    private static final /* synthetic */ zzgvh[] zzs;
    private static final /* synthetic */ EnumEntries zzt;
    private final String zzq;
    private final String zzr;

    static {
        zzgvh zzgvhVar = new zzgvh("ACCOUNT_SYNC_ERROR", 0, "account-sync-error", "Number of times there is an error while doing an account sync");
        zza = zzgvhVar;
        zzgvh zzgvhVar2 = new zzgvh("ACCOUNT_SYNC_UNSUCCESSFUL", 1, "account-sync-unsuccessful", "Number of times the account sync is unsuccessful");
        zzb = zzgvhVar2;
        zzgvh zzgvhVar3 = new zzgvh("ACCOUNT_SYNC_ENROLLMENT_UNSUCCESSFUL", 2, "account-sync-enrollment-unsuccessful", "Number of times the account sync enrollment is unsuccessful");
        zzc = zzgvhVar3;
        zzgvh zzgvhVar4 = new zzgvh("ACCOUNT_TRANSFER_START", 3, "account-transfer-start", "Number of times the account sync transfer started");
        zzd = zzgvhVar4;
        zzgvh zzgvhVar5 = new zzgvh("ACCOUNT_TRANSFER_SUCCESSFUL", 4, "account-transfer-successful", "Number of times the account sync transfer is successful");
        zze = zzgvhVar5;
        zzgvh zzgvhVar6 = new zzgvh("ACCOUNT_SYNC_SKIPPED", 5, "account-sync-skipped", "Number of times account sync step is skipped");
        zzf = zzgvhVar6;
        zzgvh zzgvhVar7 = new zzgvh("ACCOUNT_TRANSFER_ABORTED", 6, "account-transfer-aborted", "Number of times account sync step is aborted");
        zzg = zzgvhVar7;
        zzgvh zzgvhVar8 = new zzgvh("ACCOUNT_TRANSFER_ABORTED_NAVIGATED_BACK", 7, "account-transfer-aborted-navigated-back", "Number of times account sync step is aborted and navigated back");
        zzh = zzgvhVar8;
        zzgvh zzgvhVar9 = new zzgvh("LOCK_SCREEN_SKIPPED", 8, "lock-screen-skipped", "Number of times lock screen step is skipped");
        zzi = zzgvhVar9;
        zzgvh zzgvhVar10 = new zzgvh("CDM_STEP_SKIPPED", 9, "cdm-setup-step-skipped", "Number of times CDM step is skipped");
        zzj = zzgvhVar10;
        zzgvh zzgvhVar11 = new zzgvh("CALENDAR_PERMISSION_SKIPPED", 10, "calendar-permission-skipped", "Number of times calendar permission step is skipped");
        zzk = zzgvhVar11;
        zzgvh zzgvhVar12 = new zzgvh("ESIM_SETUP_UNAVAILABLE", 11, "esim-setup-unavailable", "Number of times esim setup step is unavailable");
        zzl = zzgvhVar12;
        zzgvh zzgvhVar13 = new zzgvh("PAY_STEP_CANCELLED", 12, "pay-step-cancelled", "Number of times pay step was cancelled");
        zzm = zzgvhVar13;
        zzgvh zzgvhVar14 = new zzgvh("LOCK_SCREEN_NOT_SETUP_DURING_PAY_SETUP_ERROR", 13, "lock-screen-not-setup-during-pay-setup-error", "Number of times pay setup step got error due to lock screen not being set");
        zzn = zzgvhVar14;
        zzgvh zzgvhVar15 = new zzgvh("WIFI_CONNECTION_STEP_SKIPPED", 14, "wifi-connection-step-skipped", "Number of times Wifi Connection Step is skipped");
        zzo = zzgvhVar15;
        zzgvh zzgvhVar16 = new zzgvh("CRITICAL_PHASE_COMPLETED", 15, "critical-phase-completed", "Number of times Critical Phase of OOBE has completed");
        zzp = zzgvhVar16;
        zzgvh[] zzgvhVarArr = {zzgvhVar, zzgvhVar2, zzgvhVar3, zzgvhVar4, zzgvhVar5, zzgvhVar6, zzgvhVar7, zzgvhVar8, zzgvhVar9, zzgvhVar10, zzgvhVar11, zzgvhVar12, zzgvhVar13, zzgvhVar14, zzgvhVar15, zzgvhVar16};
        zzs = zzgvhVarArr;
        zzt = EnumEntriesKt.enumEntries(zzgvhVarArr);
    }

    private zzgvh(String str, int i, String str2, String str3) {
        this.zzq = str2;
        this.zzr = str3;
    }

    public static zzgvh[] values() {
        return (zzgvh[]) zzs.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzq;
    }
}
