package com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00;

import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
final class zzc implements zzjxu {
    final /* synthetic */ FlowTS43 zza;

    public zzc(FlowTS43 flowTS43) {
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
                OdsaLog.d("For subscription, AcquireConfiguration Response is not correct : " + zzkacVar.zzd());
                flowTS43.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowTS43.parseResponseBody(zzkacVar) != 1) {
                OdsaLog.d("AcquireConfigurationForMdc response is not OPERATION_RESULT_SUCCESS");
                flowTS43.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("AcquireConfigurationForMdc response : OPERATION_RESULT_SUCCESS");
            ((zzfgz) flowTS43).mActivationStatusDataList = flowTS43.populateServiceStatusData();
            zzfhd.zza().zze();
            if (((zzfgz) flowTS43).mActivationStatusDataList == null) {
                flowTS43.sendResponse(zzfeo.SUCCESS, 1013);
            } else {
                flowTS43.sendResponse(zzfeo.SUCCESS, 1000);
            }
        } catch (Exception e) {
            OdsaLog.d("For Service, AcquireConfiguration Request failed : ".concat(String.valueOf(e.getMessage())));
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
