package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapAkaTokenMessage;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialRequest;

/* loaded from: classes3.dex */
public class zzffx extends zzffs {
    private zzfjq zza;

    public zzffx(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zzffp zzm() {
        return !Build.MANUFACTURER.equals("samsung") ? zzffp.OAUTH2 : zzffp.EAP_AKA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String zzn(EapPayldResponse eapPayldResponse, String str, String str2) {
        return new zzjal().zzd(new EapAkaTokenMessage(eapPayldResponse, str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzo(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.zza.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffu
    public void eapPayloadAuthN(int i, String str) {
        String strZzi;
        zzffw zzffwVar = new zzffw(this);
        try {
            if (zzfhd.zza().zzp()) {
                strZzi = str;
            } else {
                strZzi = this.mTelephonyManagerWrapper.zzi(str);
                OdsaLog.d("EAP Response: " + strZzi);
            }
            this.zza.zzg(EapPayldRequest.make(2, getDeviceId(), this.mTelephonyManagerWrapper.zzh(), strZzi), zzffwVar);
        } catch (zzfgd unused) {
            retryEapAkaWithUsim(i, str);
        } catch (Exception e) {
            OdsaLog.d("Ericsson - EapPayldRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffu
    public void initialAuthN() {
        try {
            this.zza.zze(InitialRequest.make(1, getDeviceId(), this.mTelephonyManagerWrapper.zzh()), new zzffv(this));
        } catch (Exception e) {
            OdsaLog.d("Ericsson - InitialRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.zza = (zzfjq) zzfjhVar;
    }
}
