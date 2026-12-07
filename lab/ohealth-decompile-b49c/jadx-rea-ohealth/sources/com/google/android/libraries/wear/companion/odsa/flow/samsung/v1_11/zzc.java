package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import android.text.TextUtils;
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
final class zzc implements zzjxu {
    final /* synthetic */ FlowSamsung zza;

    public zzc(FlowSamsung flowSamsung) {
        this.zza = flowSamsung;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("ManageSubscription");
        ((zzfgz) flowSamsung).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ManageSubscription Request failed : " + zzkacVar.zzd());
                flowSamsung.errorHandle("ManageSubscription", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowSamsung.parseResponseBody(zzkacVar) != 1) {
                OdsaLog.d("ManageSubscription response is not OPERATION_RESULT_SUCCESS");
                flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ManageSubscription response : OPERATION_RESULT_SUCCESS");
            int i = flowSamsung.mSubscriptionResult;
            if (i != 1) {
                if (i != 2) {
                    OdsaLog.d("content body is not correct");
                    flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                    return;
                } else if (((zzfgz) flowSamsung).mDownloadInfo != null) {
                    ((zzfgz) flowSamsung).mProvisioningRequired = true;
                    flowSamsung.sendResponse(zzfeo.SUCCESS, 1004);
                    return;
                } else {
                    OdsaLog.d("DownloadInfo is Empty");
                    flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                    return;
                }
            }
            HashMap<String, String> map = new HashMap<>();
            if (TextUtils.isEmpty(flowSamsung.mSubscriptionServiceContentsType)) {
                map.put("Content-type", "text/plain; charset=UTF-8");
                zzfew.zza zzaVarZza = zzfew.zza();
                zzaVarZza.zza(zzfem.GET);
                zzaVarZza.zzc(map);
                zzaVarZza.zzb(flowSamsung.makeSubscriptionUrl());
                ((zzfgz) flowSamsung).mWebViewData = zzaVarZza.zzf();
            } else {
                if (flowSamsung.mSubscriptionServiceContentsType.equals("json")) {
                    map.put("Content-type", FileSyncModel.JsonMime);
                } else {
                    map.put("Content-type", "text/xml; charset=UTF-8");
                }
                String strExtractEncodedBody = flowSamsung.extractEncodedBody(flowSamsung.mSubscriptionServiceUrlParams);
                OdsaLog.s("Extracted susbcriptionServiceUrlParams : " + strExtractEncodedBody);
                zzfew.zza zzaVarZza2 = zzfew.zza();
                zzaVarZza2.zza(zzfem.POST);
                zzaVarZza2.zzc(map);
                zzaVarZza2.zzb(flowSamsung.mSubscriptionServiceUrl);
                zzaVarZza2.zzd(strExtractEncodedBody);
                ((zzfgz) flowSamsung).mWebViewData = zzaVarZza2.zzf();
            }
            ((zzfgz) flowSamsung).mProvisioningRequired = true;
            flowSamsung.sendResponse(zzfeo.SUCCESS, 1003);
        } catch (Exception e) {
            OdsaLog.d("ManageSubscription Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.errorHandle("ManageSubscription", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("ManageSubscription");
        ((zzfgz) flowSamsung).mEsErrorCode.zzg(th.getMessage());
        flowSamsung.sendResponse(zzfeo.FAIL, 4001);
    }
}
