package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManagePushTokenResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhm implements zzjxu {
    final /* synthetic */ zzfhp zza;

    public zzfhm(zzfhp zzfhpVar) {
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzl);
        zzfhpVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        if (!zzkacVar.zzg()) {
            zzfit.zzC(null);
            if (zzfhpVar.mUIMediatorRequest == 19) {
                zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            return;
        }
        OdsaLog.d("ManagePushTokenResponse is successful");
        for (ManagePushTokenResponse managePushTokenResponse : (List) zzkacVar.zzh()) {
            OdsaLog.d(zzfhv.zza(managePushTokenResponse));
            zzfhpVar.mEsErrorCode.zzf(String.valueOf(managePushTokenResponse.getResponseCode()));
            if (managePushTokenResponse.getMessageId() == 1200) {
                if (managePushTokenResponse.getResponseCode() == 1000) {
                    zzfit.zzC(zzfhd.zza().zzx());
                    if (zzfhpVar.mUIMediatorRequest == 19) {
                        zzfhpVar.sendResponse(zzfeo.SUCCESS, 1000);
                        return;
                    }
                    return;
                }
                if (managePushTokenResponse.getResponseCode() == 1080) {
                    zzfhpVar.mFlowHandler.sendEmptyMessage(20);
                    return;
                }
                zzfit.zzC(null);
                if (zzfhpVar.mUIMediatorRequest == 19) {
                    zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                    return;
                }
                return;
            }
        }
        zzfhpVar.mEsErrorCode.zzf(null);
        zzfit.zzC(null);
        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
        throw new IllegalArgumentException("there is no message ID in the response");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        zzfit.zzC(null);
        zzfhp zzfhpVar = this.zza;
        if (zzfhpVar.mUIMediatorRequest == 19) {
            zzfhpVar.mEsErrorCode = new zzfel();
            zzfhpVar.mEsErrorCode.zze(zzfjm.zzl);
            zzfhpVar.mEsErrorCode.zzg(th.getMessage());
            zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
        }
    }
}
