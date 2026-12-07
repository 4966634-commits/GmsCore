package com.google.android.libraries.wear.companion.odsa.auth.eapaka.service.samsung.v1_11;

import android.os.Handler;
import com.google.android.gms.internal.wear_companion.zzffs;
import com.google.android.gms.internal.wear_companion.zzfft;
import com.google.android.gms.internal.wear_companion.zzfgd;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjh;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfjv;
import com.google.android.gms.internal.wear_companion.zzfjx;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.InitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class SamsungEapAkaService extends zzffs {
    protected zzjxu<Rcc14Response> mInitialAuthNCallback;
    protected zzfjv mRestService;

    public SamsungEapAkaService(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
        this.mInitialAuthNCallback = new zza(this);
    }

    public void authErrorHandle(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.mRestService.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffu
    public void eapPayloadAuthN(int i, String str) {
        String strZzi;
        zzb zzbVar = new zzb(this);
        try {
            if (zzfhd.zza().zzp()) {
                strZzi = str;
            } else {
                strZzi = this.mTelephonyManagerWrapper.zzi(str);
                OdsaLog.d("EAP Response: " + strZzi);
            }
            this.mRestService.zzi(EapPayldRequest.make(getDeviceId(), strZzi), zzbVar);
        } catch (zzfgd unused) {
            retryEapAkaWithUsim(i, str);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - EapPayldRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EapAkaResult extractAuthResult(List<Rcc14Response.Characteristic> list) {
        char c;
        EapAkaResult eapAkaResult = new EapAkaResult();
        Iterator<Rcc14Response.Characteristic> it = list.iterator();
        while (it.hasNext()) {
            List<Rcc14Response.Parm> parms = it.next().getParms();
            if (parms != null) {
                for (Rcc14Response.Parm parm : parms) {
                    String name = parm.getName();
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1090777631) {
                        c = (iHashCode == 110541305 && name.equals(zzfjs.zzad)) ? (char) 0 : (char) 65535;
                    } else if (name.equals(zzfjs.zzag)) {
                        c = 1;
                    }
                    if (c == 0) {
                        eapAkaResult.setAccessToken(parm.getValue());
                        return eapAkaResult;
                    }
                    if (c == 1) {
                        eapAkaResult.setAkaChallenge(parm.getValue());
                        return eapAkaResult;
                    }
                }
            }
        }
        if (eapAkaResult.getAccessToken() != null && eapAkaResult.getAkaChallenge() != null) {
            return eapAkaResult;
        }
        OdsaLog.d("eapAkaAuthNResponse does not contain token or challenge");
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzffu
    public void initialAuthN() {
        OdsaLog.d("SAMSUNG - v1_11/SamsungEapAkaService");
        try {
            if (!zzfhd.zza().zzW()) {
                this.mRestService.zzg(InitialRequest.make(getDeviceId(), this.mTelephonyManagerWrapper.zzh()), this.mInitialAuthNCallback);
            } else {
                this.mRestService.zzg(InitialRequest.make(getDeviceId(), zzfkj.zzf(zzfft.zzb(this.mTelephonyManagerWrapper.zzh()))), this.mInitialAuthNCallback);
            }
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - InitialRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(13);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.mRestService = (zzfjv) zzfjhVar;
    }
}
