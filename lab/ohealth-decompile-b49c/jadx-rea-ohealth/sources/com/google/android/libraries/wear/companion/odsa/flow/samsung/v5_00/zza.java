package com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00;

import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
final class zza implements zzjxu {
    final /* synthetic */ FlowTS43 zza;

    public zza(FlowTS43 flowTS43) {
        this.zza = flowTS43;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("AcquireConfiguration");
        ((zzfgz) flowTS43).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("For subscription, AcquireConfiguration Request failed : " + zzkacVar.zzd());
                flowTS43.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowTS43.parseResponseBody(zzkacVar) != 1) {
                if (((FlowSamsung) flowTS43).mParseResponseBodyResult == 3) {
                    ((zzfgz) flowTS43).mFlowHandler.sendEmptyMessage(22);
                    return;
                } else {
                    OdsaLog.d("AcquireConfigurationForSubscription response is not OPERATION_RESULT_SUCCESS");
                    flowTS43.sendResponse(zzfeo.FAIL, 4001);
                    return;
                }
            }
            OdsaLog.d("AcquireConfigurationForSubscription response : OPERATION_RESULT_SUCCESS");
            if (((zzfgz) flowTS43).mUIMediatorRequest == 19) {
                flowTS43.sendResponse(zzfeo.SUCCESS, 1000);
                return;
            }
            if (((zzfgz) flowTS43).mUIMediatorRequest == 3) {
                if (((zzfgz) flowTS43).mDownloadInfo != null) {
                    ((zzfgz) flowTS43).mProvisioningRequired = false;
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1004);
                    return;
                }
                zzfhg zzfhgVarCompareSecondaryDeviceIccidsTs43 = flowTS43.compareSecondaryDeviceIccidsTs43();
                zzfhd.zza().zze();
                OdsaLog.d("compareSecondaryDeviceIccids : " + zzfhgVarCompareSecondaryDeviceIccidsTs43);
                int i = zzd.zza[zzfhgVarCompareSecondaryDeviceIccidsTs43.ordinal()];
                if (i == 1) {
                    ((zzfgz) flowTS43).mProvisioningRequired = false;
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1005);
                    return;
                }
                if (i == 2) {
                    ((zzfgz) flowTS43).mProvisioningRequired = false;
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1007);
                    return;
                }
                if (i == 3) {
                    ((zzfgz) flowTS43).mProvisioningRequired = true;
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1002);
                    return;
                } else if (i == 4) {
                    flowTS43.excludeDeactivatedNoReuseICCID();
                    flowTS43.manageSubscription();
                    return;
                } else {
                    if (i != 5) {
                        return;
                    }
                    flowTS43.manageSubscription();
                    return;
                }
            }
            if (((zzfgz) flowTS43).mUIMediatorRequest == 19) {
                flowTS43.sendResponse(zzfeo.SUCCESS, 1000);
                return;
            }
            if (((zzfgz) flowTS43).mUIMediatorRequest == 11) {
                if (((zzfgz) flowTS43).mDownloadInfo != null) {
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1012);
                    return;
                } else {
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1011);
                    return;
                }
            }
            zzfhg zzfhgVarCompareSecondaryDeviceIccidsTs432 = flowTS43.compareSecondaryDeviceIccidsTs43();
            OdsaLog.d("compareSecondaryDeviceIccids : " + zzfhgVarCompareSecondaryDeviceIccidsTs432);
            ((zzfgz) flowTS43).mActivationStatusDataList = null;
            int i2 = zzd.zza[zzfhgVarCompareSecondaryDeviceIccidsTs432.ordinal()];
            if (i2 == 1 || i2 == 2) {
                ((zzfgz) flowTS43).mActivationStatusDataList = flowTS43.compareServiceConfiguration();
                flowTS43.sendResponse(zzfeo.SUCCESS, 1000);
            } else if (i2 == 3) {
                flowTS43.manageService();
            } else if (i2 == 4 || i2 == 5) {
                ((zzfgz) flowTS43).mActivationStatusDataList = flowTS43.compareServiceConfiguration();
                if (((zzfgz) flowTS43).mActivationStatusDataList == null) {
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1013);
                } else {
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1000);
                }
            }
            zzfhd.zza().zze();
            zzfhd.zza().zzh();
        } catch (Exception e) {
            OdsaLog.d("For subscription, AcquireConfiguration Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("AcquireConfiguration");
        ((zzfgz) flowTS43).mEsErrorCode.zzg(th.getMessage());
        flowTS43.sendResponse(zzfeo.FAIL, 4001);
    }
}
