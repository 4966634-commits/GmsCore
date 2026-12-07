package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
final class zze implements zzjxu {
    final /* synthetic */ FlowSamsung zza;

    public zze(FlowSamsung flowSamsung) {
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
                OdsaLog.d("For subscription, AcquireConfiguration Response is not correct : " + zzkacVar.zzd());
                flowSamsung.errorHandle("AcquireConfiguration", zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowSamsung.parseResponseBody(zzkacVar) != 1) {
                OdsaLog.d("AcquireConfigurationForMdc response is not OPERATION_RESULT_SUCCESS");
                flowSamsung.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("AcquireConfigurationForMdc response : OPERATION_RESULT_SUCCESS");
            ((zzfgz) flowSamsung).mActivationStatusDataList = flowSamsung.compareServiceConfiguration();
            zzfhd.zza().zze();
            if (((zzfgz) flowSamsung).mActivationStatusDataList == null) {
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1013);
            } else {
                flowSamsung.sendResponse(zzfeo.SUCCESS, 1000);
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
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze("AcquireConfiguration");
        ((zzfgz) flowSamsung).mEsErrorCode.zzg(th.getMessage());
        flowSamsung.sendResponse(zzfeo.FAIL, 4001);
    }
}
