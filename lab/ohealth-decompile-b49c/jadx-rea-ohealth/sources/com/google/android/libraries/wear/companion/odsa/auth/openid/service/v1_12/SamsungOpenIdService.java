package com.google.android.libraries.wear.companion.odsa.auth.openid.service.v1_12;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzfem;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.gms.internal.wear_companion.zzfex;
import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.gms.internal.wear_companion.zzffo;
import com.google.android.gms.internal.wear_companion.zzfgl;
import com.google.android.gms.internal.wear_companion.zzfgm;
import com.google.android.gms.internal.wear_companion.zzfjh;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfjv;
import com.google.android.gms.internal.wear_companion.zzfjx;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdAccessTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class SamsungOpenIdService extends zzfex implements zzfgm {
    protected zzfjv mRestService;

    public SamsungOpenIdService(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String extractAccessToken(@NonNull List<Rcc14Response.Characteristic> list) {
        Iterator<Rcc14Response.Characteristic> it = list.iterator();
        while (it.hasNext()) {
            List<Rcc14Response.Parm> parms = it.next().getParms();
            if (parms != null) {
                for (Rcc14Response.Parm parm : parms) {
                    if (parm.getName().equals(zzfjs.zzae)) {
                        return parm.getValue();
                    }
                }
            }
        }
        OdsaLog.d("OpenId Response does not contain the access_token");
        throw new IllegalArgumentException();
    }

    private HashMap<String, String> makeHeaders() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Accept-Language", "en-us");
        map.put("User-Agent", System.getProperty("http.agent"));
        return map;
    }

    public void authErrorHandle(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mAuthRetryCount++;
        OdsaLog.d("authErrorHandle : retrycnt : " + this.mAuthRetryCount);
        if (!isAuthRetryMaxCountReached()) {
            this.mRestService.zzd(zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendMessageToAuthManager(25);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgm
    public void executeOpenId() {
        OdsaLog.d("SAMSUNG - executeOpenId()");
        try {
            this.mRestService.zzp(OpenIdRequest.make(getDeviceId()), new zza(this));
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - OpenIdRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(25);
        }
    }

    public String extractToken(@NonNull List<Rcc14Response.Characteristic> list) {
        Iterator<Rcc14Response.Characteristic> it = list.iterator();
        while (it.hasNext()) {
            List<Rcc14Response.Parm> parms = it.next().getParms();
            if (parms != null) {
                for (Rcc14Response.Parm parm : parms) {
                    if (parm.getName().equals(zzfjs.zzad)) {
                        return parm.getValue();
                    }
                }
            }
        }
        OdsaLog.d("OpenId Response does not contain the token");
        throw new IllegalArgumentException();
    }

    public void handleOpenIdRedirect(zzkac<Rcc14Response> zzkacVar) {
        String str = zzkacVar.zzf().get("Location");
        OdsaLog.d("redirectUrl : ".concat(String.valueOf(str)));
        zzfew.zza zzaVarZza = zzfew.zza();
        zzaVarZza.zza(zzfem.GET);
        zzaVarZza.zzb(str);
        zzaVarZza.zzc(makeHeaders());
        zzfew zzfewVarZzf = zzaVarZza.zzf();
        zzffn.zza zzaVarZza2 = zzffn.zza();
        zzaVarZza2.zza(zzffo.WEB_VIEW_REQUIRED);
        zzaVarZza2.zzb(zzfewVarZzf);
        sendMessageToAuthManager(21, zzaVarZza2.zze());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgm
    public void requestAccessToken(zzfgl zzfglVar) {
        OdsaLog.d("SAMSUNG v1_12 - requestOpenIdAccessToken()");
        try {
            this.mRestService.zzq(OpenIdAccessTokenRequest.make(getDeviceId(), zzfglVar.zza()), new zzb(this));
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - OpenIdAccessTokenRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(25);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgm
    public void requestToken(String str) {
        OdsaLog.d("SAMSUNG - requestOpenIdToken()");
        try {
            this.mRestService.zzr(OpenIdTokenRequest.make(getDeviceId(), str), new zzc(this));
        } catch (Exception e) {
            OdsaLog.d("SAMSUNG - OpenIdTokenRequest is not correct : ".concat(String.valueOf(e.getMessage())));
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(25);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.mRestService = (zzfjv) zzfjhVar;
    }
}
