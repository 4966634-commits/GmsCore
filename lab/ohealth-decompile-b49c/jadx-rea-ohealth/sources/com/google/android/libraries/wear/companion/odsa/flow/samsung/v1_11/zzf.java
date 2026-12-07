package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import com.google.android.gms.internal.wear_companion.zzfef;
import com.google.android.gms.internal.wear_companion.zzffo;
import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;

/* loaded from: classes4.dex */
final /* synthetic */ class zzf {
    static final /* synthetic */ int[] zza;
    static final /* synthetic */ int[] zzb;
    static final /* synthetic */ int[] zzc;
    static final /* synthetic */ int[] zzd;
    static final /* synthetic */ int[] zze;

    static {
        int[] iArr = new int[zzfef.values().length];
        zze = iArr;
        try {
            iArr[zzfef.ONE_NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zze[zzfef.FAMILY_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[FlowSamsung.CharacteristicTypes.values().length];
        zzd = iArr2;
        try {
            iArr2[FlowSamsung.CharacteristicTypes.DownloadInfo.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzd[FlowSamsung.CharacteristicTypes.CompanionConfigurations.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            zzd[FlowSamsung.CharacteristicTypes.TOKEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zzd[FlowSamsung.CharacteristicTypes.APPLICATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[FlowSamsung.ResponseParmTypes.values().length];
        zzc = iArr3;
        try {
            iArr3[FlowSamsung.ResponseParmTypes.ProfileSmdpAddress.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.ProfileActivationCode.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.ProfileIccid.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.ICCID.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.ServiceStatus.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.CallForkStatus.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.MsgSyncStatus.ordinal()] = 7;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.LogSyncStatus.ordinal()] = 8;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.CallFwdSupplStatus.ordinal()] = 9;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.CompanionAppEligibility.ordinal()] = 10;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.NotEnabledURL.ordinal()] = 11;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.NotEnabledUserData.ordinal()] = 12;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.NotEnabledContentsType.ordinal()] = 13;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.AuthenticationErrorURL.ordinal()] = 14;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.AuthenticationErrorUserData.ordinal()] = 15;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.CompanionDeviceServices.ordinal()] = 16;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.OperationResult.ordinal()] = 17;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.SubscriptionServiceURL.ordinal()] = 18;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.SubscriptionServiceUserData.ordinal()] = 19;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.SubscriptionServiceContentsType.ordinal()] = 20;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.SubscriptionResult.ordinal()] = 21;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            zzc[FlowSamsung.ResponseParmTypes.RegisterNotifStatus.ordinal()] = 22;
        } catch (NoSuchFieldError unused28) {
        }
        int[] iArr4 = new int[zzfhg.values().length];
        zzb = iArr4;
        try {
            iArr4[zzfhg.ACTIVATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            zzb[zzfhg.ACTIVATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            zzb[zzfhg.DEACTIVATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            zzb[zzfhg.NOT_SUBSCRIBED.ordinal()] = 4;
        } catch (NoSuchFieldError unused32) {
        }
        int[] iArr5 = new int[zzffo.values().length];
        zza = iArr5;
        try {
            iArr5[zzffo.NOT_VALID_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            zza[zzffo.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            zza[zzffo.AUTH_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            zza[zzffo.SERVER_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            zza[zzffo.WEB_VIEW_REQUIRED.ordinal()] = 5;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            zza[zzffo.MOBILE_DATA_REQUIRED.ordinal()] = 6;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            zza[zzffo.SMS_OTP_MSISDN_REQUIRED.ordinal()] = 7;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            zza[zzffo.SMS_OTP_MSISDN_ERROR.ordinal()] = 8;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            zza[zzffo.SMS_OTP_CODE_REQUIRED.ordinal()] = 9;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            zza[zzffo.SMS_OTP_CODE_ERROR.ordinal()] = 10;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            zza[zzffo.SMS_OTP_SUCCESS_NOTI.ordinal()] = 11;
        } catch (NoSuchFieldError unused43) {
        }
    }
}
