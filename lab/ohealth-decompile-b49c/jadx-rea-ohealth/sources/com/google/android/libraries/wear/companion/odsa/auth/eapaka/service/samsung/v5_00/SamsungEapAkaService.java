package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v5_00;

import android.os.Handler;
import com.google.android.gms.internal.wear_companion.zzfgd;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjx;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequestTs43;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.InitialRequestTs43;

/* loaded from: classes4.dex */
public class SamsungEapAkaService extends com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService {
    protected zzjxu<EapRelayPacket> mInitialAuthNTs43Callback;

    public SamsungEapAkaService(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
        this.mInitialAuthNTs43Callback = new zza(this);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService, com.google.android.gms.internal.wear_companion.zzffu
    public void eapPayloadAuthN(int i, String str) {
        try {
            this.mRestService.zzj(EapPayldRequestTs43.make(zzfhd.zza().zzp() ? str : this.mTelephonyManagerWrapper.zzi(str)), new zzb(this));
        } catch (zzfgd unused) {
            retryEapAkaWithUsim(i, str);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - EapPayldRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11.SamsungEapAkaService, com.google.android.gms.internal.wear_companion.zzffu
    public void initialAuthN() {
        OdsaLog.d("SAMSUNG - v5_00/SamsungEapAkaService");
        try {
            this.mRestService.zzh(InitialRequestTs43.make(getDeviceId(), this.mTelephonyManagerWrapper.zzh()), this.mInitialAuthNTs43Callback);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - InitialRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }
}
