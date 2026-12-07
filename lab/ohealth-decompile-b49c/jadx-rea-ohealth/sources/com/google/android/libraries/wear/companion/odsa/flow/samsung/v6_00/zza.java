package com.google.android.libraries.wear.companion.odsa.flow.samsung.v6_00;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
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
    @SuppressLint({"MissingPermission"})
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("CheckEligibility");
        ((zzfgz) flowTS43).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("CheckEligibility Request failed : " + zzkacVar.zzd());
                flowTS43.errorHandle("CheckEligibility", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowTS43.parseResponseBody(zzkacVar) != 1) {
                if (((FlowSamsung) flowTS43).mParseResponseBodyResult == 3) {
                    ((zzfgz) flowTS43).mFlowHandler.sendEmptyMessage(22);
                    return;
                }
                OdsaLog.d("CheckEligibility response is not OPERATION_RESULT_SUCCESS");
                ((FlowSamsung) flowTS43).mCompanionAppEligibility = 2;
                flowTS43.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("CheckEligibility response : OPERATION_RESULT_SUCCESS");
            if (flowTS43.checkCompanionServices().booleanValue()) {
                if (((FlowSamsung) flowTS43).mCompanionAppEligibility == 1) {
                    flowTS43.handleCompanionAppCompatible();
                    return;
                } else {
                    flowTS43.handleCompanionAppNotCompatible();
                    return;
                }
            }
            OdsaLog.d("CheckEligibility response does not support companion service " + ((FlowSamsung) flowTS43).mCompanionServiceType);
            flowTS43.sendResponse(zzfeo.FAIL, 3010);
        } catch (Exception e) {
            OdsaLog.d("CheckEligibility Response is not correct : ".concat(String.valueOf(e.getMessage())));
            FlowTS43 flowTS432 = this.zza;
            ((FlowSamsung) flowTS432).mCompanionAppEligibility = 2;
            flowTS432.errorHandle("CheckEligibility", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("CheckEligibility");
        ((zzfgz) flowTS43).mEsErrorCode.zzg(th.getMessage());
        flowTS43.sendResponse(zzfeo.FAIL, 4001);
    }
}
