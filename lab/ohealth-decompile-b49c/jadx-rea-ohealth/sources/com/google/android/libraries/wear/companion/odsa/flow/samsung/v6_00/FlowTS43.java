package com.google.android.libraries.wear.companion.odsa.flow.samsung.v6_00;

import android.content.Context;
import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfem;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class FlowTS43 extends com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43 {
    public static final zzfkg VERSION = new zzfkg("6.00");
    protected String mAuthenticationErrorURL;
    protected String mAuthenticationErrorUserData;

    public FlowTS43(Context context, int i, zzfhd zzfhdVar, zzfkg zzfkgVar) {
        super(context, i, zzfhdVar, zzfkgVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean checkCompanionServices() {
        OdsaLog.d("CheckEligibility - companion services returned [" + this.mCompanionDeviceServices + "]. Companion service requested = " + this.mCompanionServiceType);
        if (!TextUtils.isEmpty(this.mCompanionServiceType) && !TextUtils.isEmpty(this.mCompanionDeviceServices)) {
            return Boolean.valueOf(this.mCompanionDeviceServices.contains(this.mCompanionServiceType));
        }
        OdsaLog.d("CheckEligibility - cannot determine companion services, allow to continue");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCompanionAppCompatible() {
        int i = this.mUIMediatorRequest;
        if (i == 19) {
            sendResponse(zzfeo.SUCCESS, 1000);
        } else if (i == 13) {
            sendResponse(zzfeo.SUCCESS, 3011);
        } else {
            this.mFlowHandler.sendEmptyMessage(19);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCompanionAppNotCompatible() {
        HashMap<String, String> map = new HashMap<>();
        if (this.mNotEnabledURL != null) {
            String str = this.mNotEnabledContentsType;
            if (str == null) {
                map.put("Content-type", "text/plain; charset=UTF-8");
                zzfew.zza zzaVarZza = zzfew.zza();
                zzaVarZza.zza(zzfem.GET);
                zzaVarZza.zzc(map);
                zzaVarZza.zzb(makeNotEnabledUrl());
                this.mWebViewData = zzaVarZza.zzf();
            } else {
                if (str.equals("json")) {
                    map.put("Content-type", FileSyncModel.JsonMime);
                } else {
                    map.put("Content-type", "text/xml; charset=UTF-8");
                }
                String strExtractEncodedBody = extractEncodedBody(this.mNotEnabledUserData);
                OdsaLog.s("Extracted body : ".concat(String.valueOf(strExtractEncodedBody)));
                zzfew.zza zzaVarZza2 = zzfew.zza();
                zzaVarZza2.zza(zzfem.POST);
                zzaVarZza2.zzc(map);
                zzaVarZza2.zzb(this.mNotEnabledURL);
                zzaVarZza2.zzd(strExtractEncodedBody);
                this.mWebViewData = zzaVarZza2.zzf();
            }
        } else if (!TextUtils.isEmpty(this.mAuthenticationErrorURL)) {
            String str2 = this.mAuthenticationErrorURL;
            if (!TextUtils.isEmpty(this.mAuthenticationErrorUserData)) {
                str2 = str2 + "?" + this.mAuthenticationErrorUserData;
            }
            zzfew.zza zzaVarZza3 = zzfew.zza();
            zzaVarZza3.zza(zzfem.GET);
            zzaVarZza3.zzc(map);
            zzaVarZza3.zzb(str2);
            this.mWebViewData = zzaVarZza3.zzf();
        }
        sendResponse(zzfeo.FAIL, 3010);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public zzjxu<Rcc14Response> checkEligibilityCallback() {
        OdsaLog.d("SAMSUNG - v6_00/FlowTS43");
        return new zza(this);
    }
}
