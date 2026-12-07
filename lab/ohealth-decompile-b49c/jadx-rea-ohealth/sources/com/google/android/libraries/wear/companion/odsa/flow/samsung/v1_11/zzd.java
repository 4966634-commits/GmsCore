package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import android.annotation.SuppressLint;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
final class zzd implements zzjxu {
    final /* synthetic */ FlowSamsung zza;

    public zzd(FlowSamsung flowSamsung) {
        this.zza = flowSamsung;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    @SuppressLint({"MissingPermission"})
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze(zzfjs.zzL);
        ((zzfgz) flowSamsung).mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ManageService Request failed : " + zzkacVar.zzd());
                flowSamsung.errorHandle(zzfjs.zzL, zzjxrVar, this, zzkacVar);
                return;
            }
            if (flowSamsung.parseResponseBody(zzkacVar) == 1) {
                OdsaLog.d("ManageService response : OPERATION_RESULT_SUCCESS");
                flowSamsung.acquireConfiguration();
            } else {
                OdsaLog.d("ManageService Response is not correct");
                flowSamsung.sendResponse(zzfeo.FAIL, 4001);
            }
        } catch (Exception e) {
            OdsaLog.d("ManageService Response is not correct : ".concat(String.valueOf(e.getMessage())));
            this.zza.errorHandle(zzfjs.zzL, zzjxrVar, this, zzkacVar);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("ES connection failed : ".concat(String.valueOf(th.getMessage())));
        zzfel zzfelVar = new zzfel();
        FlowSamsung flowSamsung = this.zza;
        ((zzfgz) flowSamsung).mEsErrorCode = zzfelVar;
        ((zzfgz) flowSamsung).mEsErrorCode.zze(zzfjs.zzL);
        ((zzfgz) flowSamsung).mEsErrorCode.zzg(th.getMessage());
        flowSamsung.sendResponse(zzfeo.FAIL, 4001);
    }
}
