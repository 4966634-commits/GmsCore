package com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_13;

import android.os.Handler;
import com.google.android.gms.internal.wear_companion.zzfgl;
import com.google.android.gms.internal.wear_companion.zzfjx;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequestWithCode;

/* loaded from: classes4.dex */
public class SamsungOpenIdService extends com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12.SamsungOpenIdService {
    public SamsungOpenIdService(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12.SamsungOpenIdService, com.google.android.gms.internal.wear_companion.zzfgm
    public void requestAccessToken(zzfgl zzfglVar) {
        OdsaLog.d("SAMSUNG v1_13 - requestOpenIdAccessToken()");
        try {
            this.mRestService.zzs(OpenIdTokenRequestWithCode.make(zzfglVar.zzc(), zzfglVar.zza(), zzfglVar.zzb()), new zza(this));
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - asyncOpenIdTokenRequestWithCode is not correct : ".concat(String.valueOf(e.getMessage())));
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(25);
        }
    }
}
