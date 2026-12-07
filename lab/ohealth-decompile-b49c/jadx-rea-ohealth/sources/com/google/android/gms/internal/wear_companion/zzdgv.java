package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class zzdgv implements zzckc {
    public static final zzdgd zza;
    public static final zzdgv zzb;
    public static final zzdgv zzc;
    public static final zzdgv zzd;
    public static final zzdgv zze;
    public static final zzdgv zzf;
    public static final zzdgv zzg;
    public static final zzdgv zzh;
    public static final zzdgv zzi;
    public static final zzdgv zzj;
    public static final zzdgv zzk;
    public static final zzdgv zzl;
    public static final zzdgv zzm;
    public static final zzdgv zzn;
    public static final zzdgv zzo;
    public static final zzdgv zzp;
    public static final zzdgv zzq;
    public static final zzdgv zzr;
    private static final /* synthetic */ zzdgv[] zzs;
    private static final /* synthetic */ EnumEntries zzt;

    static {
        final String str = "ESIM_STEP_STARTED";
        final int i = 0;
        zzdgv zzdgvVar = new zzdgv(str, i) { // from class: com.google.android.gms.internal.wear_companion.zzdgr
            private final String zzs;

            {
                super("ESIM_STEP_STARTED", 0, null);
                this.zzs = "esim-step-started";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzb = zzdgvVar;
        final String str2 = "ESIM_STEP_STOPPED";
        final int i2 = 1;
        zzdgv zzdgvVar2 = new zzdgv(str2, i2) { // from class: com.google.android.gms.internal.wear_companion.zzdgs
            private final String zzs;

            {
                super("ESIM_STEP_STOPPED", 1, null);
                this.zzs = "esim-step-stopped";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzc = zzdgvVar2;
        final String str3 = "ESIM_DOWNLOAD_SCREEN";
        final int i3 = 2;
        zzdgv zzdgvVar3 = new zzdgv(str3, i3) { // from class: com.google.android.gms.internal.wear_companion.zzdgn
            private final String zzs;

            {
                super("ESIM_DOWNLOAD_SCREEN", 2, null);
                this.zzs = "esim-download-screen";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzd = zzdgvVar3;
        final String str4 = "ESIM_DOWNLOAD_FROM_DEEPLINK_STARTED";
        final int i4 = 3;
        zzdgv zzdgvVar4 = new zzdgv(str4, i4) { // from class: com.google.android.gms.internal.wear_companion.zzdgk
            private final String zzs;

            {
                super("ESIM_DOWNLOAD_FROM_DEEPLINK_STARTED", 3, null);
                this.zzs = "esim-download-from-deeplink-started";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zze = zzdgvVar4;
        final String str5 = "ESIM_DOWNLOAD_FROM_DEEPLINK_SUCCESS";
        final int i5 = 4;
        zzdgv zzdgvVar5 = new zzdgv(str5, i5) { // from class: com.google.android.gms.internal.wear_companion.zzdgl
            private final String zzs;

            {
                super("ESIM_DOWNLOAD_FROM_DEEPLINK_SUCCESS", 4, null);
                this.zzs = "esim-download-from-deeplink-success";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzf = zzdgvVar5;
        final String str6 = "ESIM_DOWNLOAD_FROM_DEEPLINK_ERROR";
        final int i6 = 5;
        zzdgv zzdgvVar6 = new zzdgv(str6, i6) { // from class: com.google.android.gms.internal.wear_companion.zzdgj
            private final String zzs;

            {
                super("ESIM_DOWNLOAD_FROM_DEEPLINK_ERROR", 5, null);
                this.zzs = "esim-download-from-deeplink-error";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzg = zzdgvVar6;
        final String str7 = "ESIM_FETCH_ACTIVATION_CODE_STEP_TIMER_COUNTER";
        final int i7 = 6;
        zzdgv zzdgvVar7 = new zzdgv(str7, i7) { // from class: com.google.android.gms.internal.wear_companion.zzdgo
            private final String zzs;

            {
                super("ESIM_FETCH_ACTIVATION_CODE_STEP_TIMER_COUNTER", 6, null);
                this.zzs = "fetch-activation-code-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzh = zzdgvVar7;
        final String str8 = "ESIM_ACTIVATION_CODE_SETUP_STEP_TIMER_COUNTER";
        final int i8 = 7;
        zzdgv zzdgvVar8 = new zzdgv(str8, i8) { // from class: com.google.android.gms.internal.wear_companion.zzdge
            private final String zzs;

            {
                super("ESIM_ACTIVATION_CODE_SETUP_STEP_TIMER_COUNTER", 7, null);
                this.zzs = "activation-code-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzi = zzdgvVar8;
        final String str9 = "ESIM_QR_SCANNER_SETUP_STEP_TIMER_COUNTER";
        final int i9 = 8;
        zzdgv zzdgvVar9 = new zzdgv(str9, i9) { // from class: com.google.android.gms.internal.wear_companion.zzdgq
            private final String zzs;

            {
                super("ESIM_QR_SCANNER_SETUP_STEP_TIMER_COUNTER", 8, null);
                this.zzs = "qr-scanner-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzj = zzdgvVar9;
        final String str10 = "ESIM_CARRIER_APP_SETUP_STEP_TIMER_COUNTER";
        final int i10 = 9;
        zzdgv zzdgvVar10 = new zzdgv(str10, i10) { // from class: com.google.android.gms.internal.wear_companion.zzdgf
            private final String zzs;

            {
                super("ESIM_CARRIER_APP_SETUP_STEP_TIMER_COUNTER", 9, null);
                this.zzs = "carrier-app-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzk = zzdgvVar10;
        final String str11 = "ESIM_CONFIRMATION_CODE_SETUP_STEP_TIMER_COUNTER";
        final int i11 = 10;
        zzdgv zzdgvVar11 = new zzdgv(str11, i11) { // from class: com.google.android.gms.internal.wear_companion.zzdgh
            private final String zzs;

            {
                super("ESIM_CONFIRMATION_CODE_SETUP_STEP_TIMER_COUNTER", 10, null);
                this.zzs = "confirmation-code-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzl = zzdgvVar11;
        final String str12 = "ESIM_CONFIRM_DOWNLOAD_SETUP_STEP_TIMER_COUNTER";
        final int i12 = 11;
        zzdgv zzdgvVar12 = new zzdgv(str12, i12) { // from class: com.google.android.gms.internal.wear_companion.zzdgi
            private final String zzs;

            {
                super("ESIM_CONFIRM_DOWNLOAD_SETUP_STEP_TIMER_COUNTER", 11, null);
                this.zzs = "confirm-download-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzm = zzdgvVar12;
        final String str13 = "ESIM_DOWNLOAD_PROFILE_SETUP_STEP_TIMER_COUNTER";
        final int i13 = 12;
        zzdgv zzdgvVar13 = new zzdgv(str13, i13) { // from class: com.google.android.gms.internal.wear_companion.zzdgm
            private final String zzs;

            {
                super("ESIM_DOWNLOAD_PROFILE_SETUP_STEP_TIMER_COUNTER", 12, null);
                this.zzs = "download-profile-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzn = zzdgvVar13;
        final String str14 = "ESIM_CARRIER_OPERATION_SETUP_STEP_TIMER_COUNTER";
        final int i14 = 13;
        zzdgv zzdgvVar14 = new zzdgv(str14, i14) { // from class: com.google.android.gms.internal.wear_companion.zzdgg
            private final String zzs;

            {
                super("ESIM_CARRIER_OPERATION_SETUP_STEP_TIMER_COUNTER", 13, null);
                this.zzs = "carrier-operation-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzo = zzdgvVar14;
        final String str15 = "ESIM_WEB_VIEW_SETUP_STEP_TIMER_COUNTER";
        final int i15 = 14;
        zzdgv zzdgvVar15 = new zzdgv(str15, i15) { // from class: com.google.android.gms.internal.wear_companion.zzdgu
            private final String zzs;

            {
                super("ESIM_WEB_VIEW_SETUP_STEP_TIMER_COUNTER", 14, null);
                this.zzs = "webview-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzp = zzdgvVar15;
        final String str16 = "ESIM_WAIT_PROFILE_SETUP_STEP_TIMER_COUNTER";
        final int i16 = 15;
        zzdgv zzdgvVar16 = new zzdgv(str16, i16) { // from class: com.google.android.gms.internal.wear_companion.zzdgt
            private final String zzs;

            {
                super("ESIM_WAIT_PROFILE_SETUP_STEP_TIMER_COUNTER", 15, null);
                this.zzs = "wait-profile-download-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzq = zzdgvVar16;
        final String str17 = "ESIM_ODSA_COMPLETE_SETUP_STEP_TIMER_COUNTER";
        final int i17 = 16;
        zzdgv zzdgvVar17 = new zzdgv(str17, i17) { // from class: com.google.android.gms.internal.wear_companion.zzdgp
            private final String zzs;

            {
                super("ESIM_ODSA_COMPLETE_SETUP_STEP_TIMER_COUNTER", 16, null);
                this.zzs = "odsa-complete-setup-step-timer";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzs;
            }
        };
        zzr = zzdgvVar17;
        zzdgv[] zzdgvVarArr = {zzdgvVar, zzdgvVar2, zzdgvVar3, zzdgvVar4, zzdgvVar5, zzdgvVar6, zzdgvVar7, zzdgvVar8, zzdgvVar9, zzdgvVar10, zzdgvVar11, zzdgvVar12, zzdgvVar13, zzdgvVar14, zzdgvVar15, zzdgvVar16, zzdgvVar17};
        zzs = zzdgvVarArr;
        zzt = EnumEntriesKt.enumEntries(zzdgvVarArr);
        zza = new zzdgd(null);
    }

    public /* synthetic */ zzdgv(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static zzdgv[] values() {
        return (zzdgv[]) zzs.clone();
    }
}
