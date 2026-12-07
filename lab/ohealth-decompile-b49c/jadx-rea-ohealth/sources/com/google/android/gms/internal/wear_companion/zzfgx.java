package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.auth.smsotp.model.SmsOtpResult;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00.FlowTS43;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.SmsOtpInitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.SmsOtpSecondRequest;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfgx extends zzfgs implements zzfgy {
    private zzfjv zzb;

    public zzfgx(Context context, Handler handler, zzfjx zzfjxVar) {
        super(context, handler, zzfjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SmsOtpResult zzl(List<Rcc14Response.Characteristic> list) {
        SmsOtpResult smsOtpResult = new SmsOtpResult();
        Iterator<Rcc14Response.Characteristic> it = list.iterator();
        while (it.hasNext()) {
            List<Rcc14Response.Parm> parms = it.next().getParms();
            if (parms != null) {
                for (Rcc14Response.Parm parm : parms) {
                    String name = parm.getName();
                    if (name.hashCode() == 110541305 && name.equals(zzfjs.zzad)) {
                        smsOtpResult.setToken(parm.getValue());
                    }
                }
            }
        }
        if (smsOtpResult.getToken() != null) {
            return smsOtpResult;
        }
        OdsaLog.d("SMS OTP - Second Response does not contain token");
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzm(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.zzb.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(56);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.zzb = (zzfjv) zzfjhVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgy
    public void zza() {
        zzb(null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgy
    public void zzb(String str) {
        zzfgv zzfgvVar = new zzfgv(this);
        try {
            String strZzf = zzfkj.zzf(getImsiInNai());
            if (zzfhd.zza().zzJ() == 3 && !FlowTS43.TS43_IMSI_NAI.equals(zzfhd.zza().zzae())) {
                strZzf = getSubscriberID();
            }
            this.zzb.zzn(SmsOtpInitialRequest.make(getDeviceId(), getSubscriberID(), strZzf, str), zzfgvVar);
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - SMS OTP InitRequest failed : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(56);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgy
    public void zzc(String str) {
        try {
            this.zzb.zzo(SmsOtpSecondRequest.make(getDeviceId(), str), new zzfgw(this));
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - SMS OTP SecondRequest failed : ".concat(String.valueOf(e.getMessage())));
            this.zza.zzb();
            sendMessageToAuthManager(56);
        }
    }
}
