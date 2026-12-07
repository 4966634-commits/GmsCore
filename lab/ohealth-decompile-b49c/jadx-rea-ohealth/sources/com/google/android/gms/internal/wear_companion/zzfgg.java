package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthTokenMessage;

/* loaded from: classes3.dex */
public class zzfgg extends zzfex implements zzfgh {
    private zzfjq zza;
    private zzffh zzb;

    public zzfgg(Context context, Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
        this.zzb = new zzffh(context, handler, zzfjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String zzj(IpAuthResponse ipAuthResponse, String str) {
        return new zzjal().zzd(new IpAuthTokenMessage(ipAuthResponse, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzk(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.zza.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(62);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.zza = (zzfjq) zzfjhVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgh
    public void zza() {
        OdsaLog.d("Ericsson - executeIpAuth()");
        try {
            this.zza.zzf(IpAuthRequest.make(1, getDeviceId()), new zzfgf(this));
        } catch (Exception e) {
            OdsaLog.d("Ericsson - InitialRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            sendMessageToAuthManager(62);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgh
    public void zzb(int i, int i2, int i3) {
        this.zzb.zza(i, i2, i3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgh
    public void zzc() {
        this.zzb.zzb();
    }
}
