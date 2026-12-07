package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhl implements zzjxu {
    final /* synthetic */ zzfhp zza;

    public zzfhl(zzfhp zzfhpVar) {
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzj);
        zzfhpVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ForWebSheet - ManageServiceRequest is failed");
                zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ManageServiceResponse is successful");
            for (ManageServiceResponse manageServiceResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(manageServiceResponse));
                zzfhpVar.mEsErrorCode.zzf(String.valueOf(manageServiceResponse.getResponseCode()));
                if (manageServiceResponse.getMessageId() == 1233) {
                    if (manageServiceResponse.getResponseCode() != 1000 && manageServiceResponse.getResponseCode() != 1500) {
                        if (manageServiceResponse.getResponseCode() != 1026 && manageServiceResponse.getResponseCode() != 1001 && manageServiceResponse.getResponseCode() != 1005 && manageServiceResponse.getResponseCode() != 1003 && manageServiceResponse.getResponseCode() != 1111) {
                        }
                        zzfhpVar.zzm(zzfjm.zzj, zzjxrVar, this, zzkacVar);
                        return;
                    }
                    int i = zzfhpVar.mUIMediatorRequest;
                    if (i != 3) {
                        if (i == 7) {
                            zzfhpVar.zze(manageServiceResponse);
                            return;
                        }
                    } else if (manageServiceResponse.getResponseCode() == 1000 && manageServiceResponse.hasWebSheetSessionToken()) {
                        zzfhpVar.zzh(manageServiceResponse.getWebSheetSessionToken());
                        return;
                    }
                }
            }
            zzfhpVar.mEsErrorCode.zzf(null);
            zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("ForWebSheet - ManageService Response is not correct : ".concat(String.valueOf(e.getMessage())));
            zzfhp zzfhpVar2 = this.zza;
            zzfhpVar2.mEsErrorCode.zzg(e.getMessage());
            zzfhpVar2.sendResponse(zzfeo.FAIL, 4001);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("The Ericsson server connection failed");
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzj);
        zzfhpVar.mEsErrorCode.zzg(th.getMessage());
        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
