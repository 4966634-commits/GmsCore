package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import com.google.android.libraries.wear.companion.odsa.flow.ericsson.model.WebSheetInfo;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlement;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusResponse;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfhj implements zzjxu {
    final /* synthetic */ zzfhp zza;

    public zzfhj(zzfhp zzfhpVar) {
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(@NonNull zzjxr zzjxrVar, @NonNull zzkac zzkacVar) {
        zzfel zzfelVar = new zzfel();
        zzfhp zzfhpVar = this.zza;
        zzfhpVar.mEsErrorCode = zzfelVar;
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzk);
        zzfhpVar.mEsErrorCode.zzf(String.valueOf(zzkacVar.zzd()));
        try {
            if (!zzkacVar.zzg()) {
                OdsaLog.d("ServiceEntitlementStatus Request failed");
                zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                return;
            }
            OdsaLog.d("ServiceEntitlementStatusResponse is successful");
            for (ServiceEntitlementStatusResponse serviceEntitlementStatusResponse : (List) zzkacVar.zzh()) {
                OdsaLog.d(zzfhv.zza(serviceEntitlementStatusResponse));
                zzfhpVar.mEsErrorCode.zzf(String.valueOf(serviceEntitlementStatusResponse.getResponseCode()));
                if (serviceEntitlementStatusResponse.getResponseCode() == 1000 && serviceEntitlementStatusResponse.getMessageId() == 1231) {
                    List<ServiceEntitlement> serviceEntitlements = serviceEntitlementStatusResponse.getServiceEntitlements();
                    if (serviceEntitlements != null) {
                        if (serviceEntitlementStatusResponse.isEnableNotifications()) {
                            zzfhpVar.mFlowHandler.sendEmptyMessage(12);
                        }
                        WebSheetInfo.WebSheetInfoBuilder webSheetInfoBuilderBuilder = WebSheetInfo.builder();
                        webSheetInfoBuilderBuilder.webSheetPreActivation(serviceEntitlements.get(0).isWebSheetPreActivation());
                        webSheetInfoBuilderBuilder.webSheetPreActivationUrl(serviceEntitlements.get(0).getWebsheetPreActivationUrl());
                        webSheetInfoBuilderBuilder.managementWebSheetUrl(serviceEntitlements.get(0).getManagementWebsheetUrl());
                        webSheetInfoBuilderBuilder.tcUrl(serviceEntitlements.get(0).getTcUrl());
                        zzfhpVar.zzb = webSheetInfoBuilderBuilder.build();
                        for (ServiceEntitlement serviceEntitlement : serviceEntitlements) {
                            if (serviceEntitlement.getServiceName().equals("esim")) {
                                zzfhpVar.mEsErrorCode.zzf(String.valueOf(serviceEntitlement.getEntitlementStatus()));
                                zzfhpVar.zzc = serviceEntitlement.getEntitlementStatus();
                                if (serviceEntitlement.getEntitlementStatus() == 1000 || serviceEntitlement.getEntitlementStatus() == 1047) {
                                    OdsaLog.d("eSIM ServiceEntitlementStatus is entitled");
                                    int i = zzfhpVar.mUIMediatorRequest;
                                    if (i == 13) {
                                        zzfhpVar.sendResponse(zzfeo.SUCCESS, 3011);
                                        return;
                                    }
                                    if (i != 15) {
                                        zzfhpVar.mFlowHandler.sendEmptyMessage(19);
                                        return;
                                    } else if (serviceEntitlements.get(0).isManagementWebsheet()) {
                                        zzfhpVar.mFlowHandler.sendEmptyMessage(19);
                                        return;
                                    } else {
                                        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                                        return;
                                    }
                                }
                            }
                        }
                        OdsaLog.d("eSIM ServiceEntitlementStatus is not entitled");
                        zzfhpVar.sendResponse(zzfeo.FAIL, 3010);
                        return;
                    }
                } else if (serviceEntitlementStatusResponse.getResponseCode() == 1026 || serviceEntitlementStatusResponse.getResponseCode() == 1001 || serviceEntitlementStatusResponse.getResponseCode() == 1005 || serviceEntitlementStatusResponse.getResponseCode() == 1003 || serviceEntitlementStatusResponse.getResponseCode() == 1111) {
                    zzfhpVar.zzm(zzfjm.zzk, zzjxrVar, this, zzkacVar);
                    return;
                }
            }
            zzfhpVar.mEsErrorCode.zzf(null);
            zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
            OdsaLog.d("there is no message ID in the response");
        } catch (Exception e) {
            OdsaLog.d("ServiceEntitlementStatus Response is not correct : ".concat(String.valueOf(e.getMessage())));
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
        zzfhpVar.mEsErrorCode.zze(zzfjm.zzk);
        zzfhpVar.mEsErrorCode.zzg(th.getMessage());
        zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
    }
}
