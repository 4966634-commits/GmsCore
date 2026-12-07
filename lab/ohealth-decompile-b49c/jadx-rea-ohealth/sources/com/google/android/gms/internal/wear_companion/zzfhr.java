package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhr implements zzjxu {
    final /* synthetic */ zzfht zza;

    public zzfhr(zzfht zzfhtVar) {
        this.zza = zzfhtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfht zzfhtVar = this.zza;
        zzfhtVar.mEsErrorCode = zzfelVar;
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzi);
        zzfhtVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            OdsaLog.d("registeredDevices() - state : " + zzfhtVar.mFlowHandler.getState());
            if (!zzkacVar.zzg()) {
                OdsaLog.d("registeredDevices Request failed");
                zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("RegisteredDevicesResponse is successful");
            for (RegisteredDevicesResponse registeredDevicesResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(registeredDevicesResponse));
                zzfhtVar.mEsErrorCode.zzf(String.valueOf(registeredDevicesResponse.getResponseCode()));
                if (registeredDevicesResponse.getResponseCode() == 1000 && registeredDevicesResponse.getMessageId() == 1232) {
                    List listZzcz = zzfhtVar.zzcz(registeredDevicesResponse);
                    int i = zzfhtVar.mUIMediatorRequest;
                    if (i == 3) {
                        if (!listZzcz.isEmpty()) {
                            int iZzcA = zzfhtVar.zzcA(listZzcz);
                            OdsaLog.d("euiccState : " + iZzcA);
                            switch (iZzcA) {
                                case -1:
                                    OdsaLog.d("default state");
                                    zzfhtVar.isFailureCase = false;
                                    break;
                                case 0:
                                case 4:
                                case 5:
                                    zzfhtVar.isFailureCase = true;
                                    OdsaLog.d("send manageService for showing error page");
                                    break;
                                case 1:
                                    OdsaLog.d("profile is already activated");
                                    zzfhtVar.sendResponse(zzfeo.SUCCESS, 1005);
                                    return;
                                case 2:
                                    OdsaLog.d("profile is under activating");
                                    zzfhtVar.sendResponse(zzfeo.SUCCESS, 1007);
                                    return;
                                case 3:
                                    OdsaLog.d("new subscription");
                                    zzfhtVar.isFailureCase = false;
                                    break;
                            }
                        } else {
                            OdsaLog.d("not found serviceInstance for this EID");
                            zzfhtVar.isFailureCase = true;
                        }
                        if (zzfhtVar.zzb.hasWebSheetPreActivationField()) {
                            OdsaLog.d("WebSheetPreActivationField is exist");
                            zzfhtVar.mFlowHandler.sendEmptyMessage(13);
                            return;
                        } else {
                            OdsaLog.d("WebSheetPreActivationField is not exist");
                            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                            return;
                        }
                    }
                    if (i != 7) {
                        if (i == 9) {
                            zzfhtVar.zzcC(listZzcz);
                            return;
                        }
                        if (i != 15) {
                            return;
                        }
                        String strZzf = zzfhtVar.zzf(registeredDevicesResponse);
                        if (strZzf != null) {
                            zzfhtVar.zzh(strZzf);
                            return;
                        } else {
                            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                            return;
                        }
                    }
                    if (!listZzcz.isEmpty()) {
                        int iZzcA2 = zzfhtVar.zzcA(listZzcz);
                        OdsaLog.d("euiccState : " + iZzcA2);
                        switch (iZzcA2) {
                            case -1:
                                OdsaLog.d("default state");
                                zzfhtVar.isFailureCase = false;
                                break;
                            case 0:
                            case 4:
                            case 5:
                                zzfhtVar.isFailureCase = true;
                                OdsaLog.d("send manageService for showing error page");
                                break;
                            case 1:
                                OdsaLog.d("profile is already activated");
                                zzfhtVar.sendResponse(zzfeo.SUCCESS, 1000);
                                return;
                            case 2:
                                OdsaLog.d("profile is under activating");
                                zzfhtVar.sendResponse(zzfeo.SUCCESS, 1000);
                                return;
                            case 3:
                                OdsaLog.d("new subscription");
                                zzfhtVar.isFailureCase = false;
                                break;
                        }
                    } else {
                        OdsaLog.d("not found serviceInstance for this EID");
                        zzfhtVar.isFailureCase = true;
                    }
                    if (zzfhtVar.zzb.hasWebSheetPreActivationField()) {
                        OdsaLog.d("WebSheetPreActivationField is exist");
                        zzfhtVar.mFlowHandler.sendEmptyMessage(13);
                        return;
                    } else {
                        OdsaLog.d("WebSheetPreActivationField is not exist");
                        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                        return;
                    }
                }
                if (registeredDevicesResponse.getResponseCode() == 1026 || registeredDevicesResponse.getResponseCode() == 1001 || registeredDevicesResponse.getResponseCode() == 1005 || registeredDevicesResponse.getResponseCode() == 1003 || registeredDevicesResponse.getResponseCode() == 1111) {
                    zzfhtVar.zzm(zzfjm.zzi, zzjxrVar, this, zzkacVar);
                    return;
                }
            }
            zzfhtVar.mEsErrorCode.zzf(null);
            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("RegisteredDevices Response is not correct : ".concat(String.valueOf(e.getMessage())));
            zzfht zzfhtVar2 = this.zza;
            zzfhtVar2.mEsErrorCode.zzg(e.getMessage());
            zzfhtVar2.sendResponse(zzfeo.FAIL, 4001);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(@NonNull zzjxr zzjxrVar, @NonNull Throwable th) {
        OdsaLog.d("The Ericsson server connection failed");
        zzfel zzfelVar = new zzfel();
        zzfht zzfhtVar = this.zza;
        zzfhtVar.mEsErrorCode = zzfelVar;
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzi);
        zzfhtVar.mEsErrorCode.zzg(th.getMessage());
        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
