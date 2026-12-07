package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.flow.ericsson.model.WebSheetInfo;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlement;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhq implements zzjxu {
    final /* synthetic */ zzfht zza;

    public zzfhq(zzfht zzfhtVar) {
        this.zza = zzfhtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfht zzfhtVar = this.zza;
        zzfhtVar.mEsErrorCode = zzfelVar;
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzk);
        zzfhtVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ServiceEntitlementStatus Request failed");
                zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ServiceEntitlementStatusResponse is successful");
            for (ServiceEntitlementStatusResponse serviceEntitlementStatusResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(serviceEntitlementStatusResponse));
                zzfhtVar.mEsErrorCode.zzf(String.valueOf(serviceEntitlementStatusResponse.getResponseCode()));
                if (serviceEntitlementStatusResponse.getResponseCode() == 1000 && serviceEntitlementStatusResponse.getMessageId() == 1231) {
                    List<ServiceEntitlement> serviceEntitlements = serviceEntitlementStatusResponse.getServiceEntitlements();
                    if (serviceEntitlements != null) {
                        if (serviceEntitlementStatusResponse.isEnableNotifications()) {
                            zzfhtVar.mFlowHandler.sendEmptyMessage(12);
                        }
                        for (ServiceEntitlement serviceEntitlement : serviceEntitlements) {
                            if (serviceEntitlement.getServiceName().equals("esim")) {
                                zzfhtVar.mEsErrorCode.zzf(String.valueOf(serviceEntitlement.getEntitlementStatus()));
                                zzfhtVar.zzc = serviceEntitlement.getEntitlementStatus();
                                if (serviceEntitlement.getEntitlementStatus() == 1000 || serviceEntitlement.getEntitlementStatus() == 1047) {
                                    OdsaLog.d("eSIM ServiceEntitlementStatus is entitled");
                                    if (!serviceEntitlement.isWebSheetPreActivation()) {
                                        OdsaLog.e("no preActivation websheet flag");
                                        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                                        return;
                                    }
                                    OdsaLog.d("make preActivation webSheetInfo");
                                    WebSheetInfo.WebSheetInfoBuilder webSheetInfoBuilderBuilder = WebSheetInfo.builder();
                                    webSheetInfoBuilderBuilder.webSheetPreActivation(serviceEntitlement.isWebSheetPreActivation());
                                    webSheetInfoBuilderBuilder.webSheetPreActivationUrl(serviceEntitlement.getWebsheetPreActivationUrl());
                                    webSheetInfoBuilderBuilder.managementWebSheetUrl(serviceEntitlement.getManagementWebsheetUrl());
                                    webSheetInfoBuilderBuilder.tcUrl(serviceEntitlement.getTcUrl());
                                    zzfhtVar.zzb = webSheetInfoBuilderBuilder.build();
                                    int i = zzfhtVar.mUIMediatorRequest;
                                    if (i == 13) {
                                        zzfhtVar.sendResponse(zzfeo.SUCCESS, 3011);
                                        return;
                                    }
                                    if (i != 15) {
                                        zzfhtVar.mFlowHandler.sendEmptyMessage(19);
                                        return;
                                    } else if (serviceEntitlement.isManagementWebsheet()) {
                                        zzfhtVar.mFlowHandler.sendEmptyMessage(19);
                                        return;
                                    } else {
                                        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
                                        return;
                                    }
                                }
                            }
                        }
                        OdsaLog.d("eSIM ServiceEntitlementStatus is not entitled");
                        zzfhtVar.sendResponse(zzfeo.FAIL, 3010);
                        return;
                    }
                } else if (serviceEntitlementStatusResponse.getResponseCode() == 1026 || serviceEntitlementStatusResponse.getResponseCode() == 1001 || serviceEntitlementStatusResponse.getResponseCode() == 1005 || serviceEntitlementStatusResponse.getResponseCode() == 1003 || serviceEntitlementStatusResponse.getResponseCode() == 1111) {
                    zzfhtVar.zzm(zzfjm.zzk, zzjxrVar, this, zzkacVar);
                    return;
                }
            }
            zzfhtVar.mEsErrorCode.zzf(null);
            zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("ServiceEntitlementStatus Response is not correct : ".concat(String.valueOf(e.getMessage())));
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
        zzfhtVar.mEsErrorCode.zze(zzfjm.zzk);
        zzfhtVar.mEsErrorCode.zzg(th.getMessage());
        zzfhtVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
