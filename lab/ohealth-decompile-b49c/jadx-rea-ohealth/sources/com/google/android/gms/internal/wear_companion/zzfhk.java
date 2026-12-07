package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhk implements zzjxu {
    final /* synthetic */ zzfhp zza;

    public zzfhk(zzfhp zzfhpVar) {
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzi);
        zzfhpVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            OdsaLog.d("registeredDevices() - state : " + zzfhpVar.mFlowHandler.getState());
            if (!zzkacVar.zzg()) {
                OdsaLog.d("registeredDevices Request failed");
                zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("RegisteredDevicesResponse is successful");
            for (RegisteredDevicesResponse registeredDevicesResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(registeredDevicesResponse));
                zzfhpVar.mEsErrorCode.zzf(String.valueOf(registeredDevicesResponse.getResponseCode()));
                if (registeredDevicesResponse.getResponseCode() == 1000 && registeredDevicesResponse.getMessageId() == 1232) {
                    int i = zzfhpVar.mUIMediatorRequest;
                    if (i != 3) {
                        if (i == 7) {
                            zzfhpVar.mFlowHandler.sendEmptyMessage(13);
                            return;
                        }
                        if (i == 9) {
                            zzfhpVar.zzc(registeredDevicesResponse);
                            return;
                        }
                        if (i != 15) {
                            return;
                        }
                        String strZzf = zzfhpVar.zzf(registeredDevicesResponse);
                        if (strZzf != null) {
                            zzfhpVar.zzh(strZzf);
                            return;
                        } else {
                            zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                            return;
                        }
                    }
                    if (zzfhpVar.zzbd(registeredDevicesResponse)) {
                        zzfhpVar.mProvisioningRequired = false;
                        zzfhpVar.sendResponse(zzfeo.SUCCESS, 1004);
                        return;
                    }
                    if (zzfhpVar.zzb.hasWebSheetPreActivationField()) {
                        OdsaLog.d("WebSheetPreActivationField is exist");
                        zzfhpVar.mFlowHandler.sendEmptyMessage(13);
                        return;
                    } else if (!zzfhpVar.zzb.hasTcUrl()) {
                        OdsaLog.d("unexpected server response");
                        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                        return;
                    } else {
                        OdsaLog.d("TcUrl is exist");
                        zzfhpVar.zzd = true;
                        zzfhpVar.mProvisioningRequired = true;
                        zzfhpVar.sendResponse(zzfeo.SUCCESS, 1006);
                        return;
                    }
                }
                if (registeredDevicesResponse.getResponseCode() == 1026 || registeredDevicesResponse.getResponseCode() == 1001 || registeredDevicesResponse.getResponseCode() == 1005 || registeredDevicesResponse.getResponseCode() == 1003 || registeredDevicesResponse.getResponseCode() == 1111) {
                    zzfhpVar.zzm(zzfjm.zzi, zzjxrVar, this, zzkacVar);
                    return;
                }
            }
            zzfhpVar.mEsErrorCode.zzf(null);
            zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("RegisteredDevices Response is not correct : ".concat(String.valueOf(e.getMessage())));
            zzfhp zzfhpVar2 = this.zza;
            zzfhpVar2.mEsErrorCode.zzg(e.getMessage());
            zzfhpVar2.sendResponse(zzfeo.FAIL, 4001);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("The Ericsson server connection failed");
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzi);
        zzfhpVar.mEsErrorCode.zzg(th.getMessage());
        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
