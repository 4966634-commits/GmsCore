package com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00;

import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;

/* loaded from: classes4.dex */
final /* synthetic */ class zzd {
    static final /* synthetic */ int[] zza;
    static final /* synthetic */ int[] zzb;
    static final /* synthetic */ int[] zzc;

    static {
        int[] iArr = new int[FlowSamsung.CharacteristicTypes.values().length];
        zzc = iArr;
        try {
            iArr[FlowSamsung.CharacteristicTypes.DownloadInfo.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zzc[FlowSamsung.CharacteristicTypes.CompanionConfigurations.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[FlowSamsung.ResponseParmTypes.values().length];
        zzb = iArr2;
        try {
            iArr2[FlowSamsung.ResponseParmTypes.ICCID.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            zzb[FlowSamsung.ResponseParmTypes.CompanionDeviceService.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            zzb[FlowSamsung.ResponseParmTypes.ServiceStatus.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            zzb[FlowSamsung.ResponseParmTypes.PollingInterval.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[zzfhg.values().length];
        zza = iArr3;
        try {
            iArr3[zzfhg.ACTIVATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            zza[zzfhg.ACTIVATING.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            zza[zzfhg.DEACTIVATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            zza[zzfhg.DEACTIVATED_NO_REUSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            zza[zzfhg.NOT_SUBSCRIBED.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
