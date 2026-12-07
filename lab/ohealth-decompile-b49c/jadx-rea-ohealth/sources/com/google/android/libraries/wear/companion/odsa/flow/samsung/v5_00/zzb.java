package com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00;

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
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.HashMap;

/* loaded from: classes4.dex */
final class zzb implements zzjxu {
    final /* synthetic */ FlowTS43 zza;

    public zzb(FlowTS43 flowTS43) {
        this.zza = flowTS43;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("ManageSubscription");
        ((zzfgz) flowTS43).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ManageSubscription Request failed : " + zzkacVar.zzd());
                flowTS43.errorHandle("ManageSubscription", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowTS43.parseResponseBody(zzkacVar) != 1) {
                OdsaLog.d("ManageSubscription response is not OPERATION_RESULT_SUCCESS");
                flowTS43.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ManageSubscription response : OPERATION_RESULT_SUCCESS");
            if (((FlowSamsung) flowTS43).mSubscriptionResult != 1) {
                if (((FlowSamsung) flowTS43).mSubscriptionResult != 2) {
                    OdsaLog.d("content body is not correct");
                    flowTS43.sendResponse(zzfeo.FAIL, 4001);
                    return;
                } else if (((zzfgz) flowTS43).mDownloadInfo != null) {
                    flowTS43.sendResponse(zzfeo.SUCCESS, 1004);
                    return;
                } else {
                    OdsaLog.d("DownloadInfo is Empty");
                    flowTS43.sendResponse(zzfeo.FAIL, 4001);
                    return;
                }
            }
            HashMap<String, String> map = new HashMap<>();
            if (TextUtils.isEmpty(((FlowSamsung) flowTS43).mSubscriptionServiceContentsType)) {
                map.put("Content-type", "text/plain; charset=UTF-8");
                zzfew.zza zzaVarZza = zzfew.zza();
                zzaVarZza.zza(zzfem.GET);
                zzaVarZza.zzc(map);
                zzaVarZza.zzb(flowTS43.makeSubscriptionUrl());
                ((zzfgz) flowTS43).mWebViewData = zzaVarZza.zzf();
            } else {
                if (((FlowSamsung) flowTS43).mSubscriptionServiceContentsType.equals("json")) {
                    map.put("Content-type", FileSyncModel.JsonMime);
                } else {
                    map.put("Content-type", "text/xml; charset=UTF-8");
                }
                String strExtractEncodedBody = flowTS43.extractEncodedBody(((FlowSamsung) flowTS43).mSubscriptionServiceUrlParams);
                OdsaLog.s("Extracted susbcriptionServiceUrlParams : " + strExtractEncodedBody);
                zzfew.zza zzaVarZza2 = zzfew.zza();
                zzaVarZza2.zza(zzfem.POST);
                zzaVarZza2.zzc(map);
                zzaVarZza2.zzb(((FlowSamsung) flowTS43).mSubscriptionServiceUrl);
                zzaVarZza2.zzd(strExtractEncodedBody);
                ((zzfgz) flowTS43).mWebViewData = zzaVarZza2.zzf();
            }
            flowTS43.sendResponse(zzfeo.SUCCESS, 1003);
        } catch (Exception e) {
            OdsaLog.d("ManageSubscription Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.errorHandle("ManageSubscription", zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowTS43 flowTS43 = this.zza;
        ((zzfgz) flowTS43).mEsErrorCode = zzfelVar;
        ((zzfgz) flowTS43).mEsErrorCode.zze("ManageSubscription");
        ((zzfgz) flowTS43).mEsErrorCode.zzg(th.getMessage());
        flowTS43.sendResponse(zzfeo.FAIL, 4001);
    }
}
