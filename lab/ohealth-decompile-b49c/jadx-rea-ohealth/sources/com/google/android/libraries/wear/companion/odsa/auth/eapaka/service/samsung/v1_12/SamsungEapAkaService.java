package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_12;

import android.os.Handler;
import com.google.android.gms.internal.wear_companion.zzfft;
import com.google.android.gms.internal.wear_companion.zzfjx;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.InitialRequest;

/* loaded from: classes4.dex */
public class SamsungEapAkaService extends com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService {
    public SamsungEapAkaService(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService, com.google.android.gms.internal.wear_companion.zzffu
    public void initialAuthN() {
        OdsaLog.d("SAMSUNG - v1_12/SamsungEapAkaService");
        try {
            this.mRestService.zzg(InitialRequest.make(getDeviceId(), zzfkj.zzf(zzfft.zzb(this.mTelephonyManagerWrapper.zzh()))), this.mInitialAuthNCallback);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - InitialRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }
}
