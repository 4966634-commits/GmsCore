package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13;

import android.annotation.SuppressLint;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfem;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.HashMap;

/* loaded from: classes4.dex */
final class zza implements zzjxu {
    final /* synthetic */ FlowSamsung zza;

    public zza(FlowSamsung flowSamsung) {
        this.zza = flowSamsung;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    @SuppressLint({"MissingPermission"})
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("CheckEligibility");
        ((zzfgz) flowSamsung).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("CheckEligibility Request failed : " + zzkacVar.zzd());
                flowSamsung.errorHandle("CheckEligibility", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowSamsung.parseResponseBody(zzkacVar) != 1) {
                if (((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mParseResponseBodyResult == 3) {
                    ((zzfgz) flowSamsung).mFlowHandler.sendEmptyMessage(22);
                    return;
                }
                OdsaLog.d("CheckEligibility response is not OPERATION_RESULT_SUCCESS");
                ((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mCompanionAppEligibility = 2;
                flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("CheckEligibility response : OPERATION_RESULT_SUCCESS");
            if (((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mCompanionAppEligibility == 1) {
                if (((zzfgz) flowSamsung).mUIMediatorRequest == 19) {
                    flowSamsung.sendResponse(zzfeo.SUCCESS, 1000);
                    return;
                } else if (((zzfgz) flowSamsung).mUIMediatorRequest == 13) {
                    flowSamsung.sendResponse(zzfeo.SUCCESS, 3011);
                    return;
                } else {
                    ((zzfgz) flowSamsung).mFlowHandler.sendEmptyMessage(19);
                    return;
                }
            }
            HashMap<String, String> map = new HashMap<>();
            if (((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mNotEnabledURL != null) {
                if (((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mNotEnabledContentsType == null) {
                    map.put("Content-type", "text/plain; charset=UTF-8");
                    zzfew.zza zzaVarZza = zzfew.zza();
                    zzaVarZza.zza(zzfem.GET);
                    zzaVarZza.zzc(map);
                    zzaVarZza.zzb(flowSamsung.makeNotEnabledUrl());
                    ((zzfgz) flowSamsung).mWebViewData = zzaVarZza.zzf();
                } else {
                    if (((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mNotEnabledContentsType.equals("json")) {
                        map.put("Content-type", FileSyncModel.JsonMime);
                    } else {
                        map.put("Content-type", "text/xml; charset=UTF-8");
                    }
                    String strExtractEncodedBody = flowSamsung.extractEncodedBody(((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mNotEnabledUserData);
                    OdsaLog.s("Extracted body : " + strExtractEncodedBody);
                    zzfew.zza zzaVarZza2 = zzfew.zza();
                    zzaVarZza2.zza(zzfem.POST);
                    zzaVarZza2.zzc(map);
                    zzaVarZza2.zzb(((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung).mNotEnabledURL);
                    zzaVarZza2.zzd(strExtractEncodedBody);
                    ((zzfgz) flowSamsung).mWebViewData = zzaVarZza2.zzf();
                }
            }
            flowSamsung.sendResponse(zzfeo.FAIL, 3010);
        } catch (Exception e) {
            OdsaLog.d("CheckEligibility Response is not correct : ".concat(String.valueOf(e.getMessage())));
            FlowSamsung flowSamsung2 = this.zza;
            ((com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung) flowSamsung2).mCompanionAppEligibility = 2;
            flowSamsung2.errorHandle("CheckEligibility", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("CheckEligibility");
        ((zzfgz) flowSamsung).mEsErrorCode.zzg(th.getMessage());
        flowSamsung.sendResponse(zzfeo.FAIL, 4001);
    }
}
