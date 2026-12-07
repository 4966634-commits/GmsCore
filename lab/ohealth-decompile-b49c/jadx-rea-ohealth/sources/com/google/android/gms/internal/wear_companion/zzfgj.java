package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.libraries.wear.companion.odsa.auth.oauth2.model.AppMetaData;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.AuthorizeDeviceMessage;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenRequest;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class zzfgj extends zzfex implements zzfgk {
    private zzfjq zza;

    public zzfgj(Handler handler, zzfjx zzfjxVar) {
        super(handler, zzfjxVar);
    }

    private String zzj() {
        HashMap map = new HashMap();
        AppMetaData appMetaDataZzk = zzk();
        map.put("response_type", "code");
        map.put("client_id", appMetaDataZzk.getClientId());
        map.put("redirect_uri", appMetaDataZzk.getRedirectUri());
        map.put("scope", appMetaDataZzk.getScope());
        StringBuilder sb = new StringBuilder(appMetaDataZzk.getCarrierAuthenticationPortal());
        sb.append("?");
        for (Map.Entry entry : map.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(zzfjs.zzaO);
            sb.append((String) entry.getValue());
            sb.append(SmartXAxisRenderer.STR);
        }
        sb.deleteCharAt(sb.lastIndexOf(SmartXAxisRenderer.STR));
        OdsaLog.d("url : ".concat(sb.toString()));
        return sb.toString();
    }

    private AppMetaData zzk() {
        return (AppMetaData) new zzjal().zzi(zzfit.zzs(), zzjgu.zzd(AppMetaData.class));
    }

    private HashMap<String, String> zzl() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Accept-Language", "en-us");
        map.put("User-Agent", System.getProperty("http.agent"));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String zzm(String str) {
        return new zzjal().zzd(new AuthorizeDeviceMessage(str));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfji
    public void setRestBase(zzfjh zzfjhVar) {
        this.zza = (zzfjq) zzfjhVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgk
    public void zza() {
        OdsaLog.d("Ericsson - executeOAuth2()");
        try {
            zzffn.zza zzaVarZza = zzffn.zza();
            zzaVarZza.zza(zzffo.WEB_VIEW_REQUIRED);
            zzfew.zza zzaVarZza2 = zzfew.zza();
            zzaVarZza2.zza(zzfem.GET);
            zzaVarZza2.zzb(zzj());
            zzaVarZza2.zzc(zzl());
            zzaVarZza.zzb(zzaVarZza2.zzf());
            sendMessageToAuthManager(31, zzaVarZza.zze());
        } catch (Exception e) {
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(34);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgk
    public void zzb(String str) {
        OdsaLog.d("Ericsson - requestToken");
        zzfgi zzfgiVar = new zzfgi(this);
        try {
            AppMetaData appMetaDataZzk = zzk();
            this.zza.zzh(OAuthTokenRequest.make(str, appMetaDataZzk.getRedirectUri(), appMetaDataZzk.getClientId()), zzfgiVar, appMetaDataZzk.getClientId(), appMetaDataZzk.getClientSecret());
        } catch (Exception e) {
            OdsaLog.d(e.getMessage());
            sendMessageToAuthManager(34);
        }
    }
}
