package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhs implements zzjxu {
    final /* synthetic */ zzfht zza;

    public zzfhs(zzfht zzfhtVar) {
        this.zza = zzfhtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfht zzfhtVar = this.zza;
        zzfhtVar.mEsErrorCode = zzfelVar;
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzj);
        zzfhtVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ForWebSheet - ManageServiceRequest is failed");
                zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ManageServiceResponse is successful");
            for (ManageServiceResponse manageServiceResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(manageServiceResponse));
                zzfhtVar.mEsErrorCode.zzf(String.valueOf(manageServiceResponse.getResponseCode()));
                if (manageServiceResponse.getMessageId() == 1233) {
                    if (manageServiceResponse.getResponseCode() != 1000 && manageServiceResponse.getResponseCode() != 1500) {
                        if (manageServiceResponse.getResponseCode() == 1055) {
                            zzfhtVar.sendResponse(zzfeo.FAIL, 4010);
                            return;
                        }
                        if (manageServiceResponse.getResponseCode() != 1026 && manageServiceResponse.getResponseCode() != 1001 && manageServiceResponse.getResponseCode() != 1005 && manageServiceResponse.getResponseCode() != 1003 && manageServiceResponse.getResponseCode() != 1111) {
                            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                            return;
                        }
                        zzfhtVar.zzm(zzfjm.zzj, zzjxrVar, this, zzkacVar);
                        return;
                    }
                    if (!manageServiceResponse.hasWebSheetSessionToken()) {
                        OdsaLog.d("WebSheetSessionToken is not exist");
                        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                        return;
                    }
                    if (zzfhtVar.mUIMediatorRequest == 7 && !zzfhtVar.isFailureCase) {
                        zzfhtVar.mActivationStatusDataList.add(zzfhtVar.zzk(3, zzfhd.zza().zzA().get(0)));
                    }
                    zzfhtVar.zzh(manageServiceResponse.getWebSheetSessionToken());
                    return;
                }
            }
            zzfhtVar.mEsErrorCode.zzf(null);
            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("ForWebSheet - ManageService Response is not correct : ".concat(String.valueOf(e.getMessage())));
            zzfht zzfhtVar2 = this.zza;
            zzfhtVar2.mEsErrorCode.zzg(e.getMessage());
            zzfhtVar2.sendResponse(zzfeo.FAIL, 4001);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, Throwable th) {
        OdsaLog.d("The Ericsson server connection failed");
        zzfel zzfelVar = new zzfel();
        zzfht zzfhtVar = this.zza;
        zzfhtVar.mEsErrorCode = zzfelVar;
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzj);
        zzfhtVar.mEsErrorCode.zzg(th.getMessage());
        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
