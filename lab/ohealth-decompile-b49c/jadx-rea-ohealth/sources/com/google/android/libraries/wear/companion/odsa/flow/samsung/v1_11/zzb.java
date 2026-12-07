package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
final class zzb implements zzjxu {
    final /* synthetic */ FlowSamsung zza;

    public zzb(FlowSamsung flowSamsung) {
        this.zza = flowSamsung;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("AcquireConfiguration");
        ((zzfgz) flowSamsung).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("For subscription, AcquireConfiguration Request failed : " + zzkacVar.zzd());
                flowSamsung.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowSamsung.parseResponseBody(zzkacVar) != 1) {
                if (flowSamsung.mParseResponseBodyResult == 3) {
                    ((zzfgz) flowSamsung).mFlowHandler.sendEmptyMessage(22);
                    return;
                } else {
                    OdsaLog.d("AcquireConfigurationForSubscription response is not OPERATION_RESULT_SUCCESS");
                    flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                    return;
                }
            }
            OdsaLog.d("AcquireConfigurationForSubscription response : OPERATION_RESULT_SUCCESS");
            if (((zzfgz) flowSamsung).mUIMediatorRequest == 19) {
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1000);
                return;
            }
            if (((zzfgz) flowSamsung).mUIMediatorRequest != 3) {
                zzfhg zzfhgVarCompareSecondaryDeviceIccids = flowSamsung.compareSecondaryDeviceIccids();
                OdsaLog.d("compareSecondaryDeviceIccids : " + zzfhgVarCompareSecondaryDeviceIccids);
                ((zzfgz) flowSamsung).mActivationStatusDataList = null;
                int i = zzf.zzb[zzfhgVarCompareSecondaryDeviceIccids.ordinal()];
                if (i == 1 || i == 2) {
                    ((zzfgz) flowSamsung).mActivationStatusDataList = flowSamsung.compareServiceConfiguration();
                    flowSamsung.sendResponse(zzfeo.SUCCESS, 1000);
                } else if (i == 3) {
                    flowSamsung.manageService();
                } else if (i == 4) {
                    ((zzfgz) flowSamsung).mActivationStatusDataList = flowSamsung.compareServiceConfiguration();
                    if (((zzfgz) flowSamsung).mActivationStatusDataList == null) {
                        flowSamsung.sendResponse(zzfeo.SUCCESS, 1013);
                    } else {
                        flowSamsung.sendResponse(zzfeo.SUCCESS, 1000);
                    }
                }
                zzfhd.zza().zze();
                return;
            }
            zzfhg zzfhgVarCompareSecondaryDeviceIccids2 = flowSamsung.compareSecondaryDeviceIccids();
            zzfhd.zza().zze();
            OdsaLog.d("compareSecondaryDeviceIccids : " + zzfhgVarCompareSecondaryDeviceIccids2);
            int i2 = zzf.zzb[zzfhgVarCompareSecondaryDeviceIccids2.ordinal()];
            if (i2 == 1) {
                ((zzfgz) flowSamsung).mProvisioningRequired = false;
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1005);
                return;
            }
            if (i2 == 2) {
                ((zzfgz) flowSamsung).mProvisioningRequired = false;
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1007);
            } else if (i2 == 3) {
                ((zzfgz) flowSamsung).mProvisioningRequired = true;
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1002);
            } else {
                if (i2 != 4) {
                    return;
                }
                flowSamsung.manageSubscription();
            }
        } catch (Exception e) {
            OdsaLog.d("For subscription, AcquireConfiguration Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("AcquireConfiguration");
        ((zzfgz) flowSamsung).mEsErrorCode.zzg(th.getMessage());
        flowSamsung.sendResponse(zzfeo.FAIL, 4001);
    }
}
