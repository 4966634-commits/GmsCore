package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapPayldRequestTs43;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.EapRelayPacket;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdAccessTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.OpenIdTokenRequestWithCode;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.SmsOtpSecondRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public class zzfjt {
    private zzfjw zza;
    private String zzb;

    public zzfjt(String str, zzfjw zzfjwVar) {
        this.zzb = str;
        this.zza = zzfjwVar;
    }

    private HashMap<String, String> zzt() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Accept", zzfhd.zza().zzJ() == 3 ? "application/xml, text/xml, text/vnd.wap.connectivity-xml" : "application/xml, text/xml");
        map.put("Accept-Language", "en-US,en;q=0.5");
        map.put("User-Agent", zzfhd.zza().zzas());
        return map;
    }

    private HashMap<String, String> zzu(String str) {
        HashMap<String, String> mapZzt = zzt();
        mapZzt.put("Device-Ip", str);
        return mapZzt;
    }

    private HashMap<String, String> zzv() {
        HashMap<String, String> map = new HashMap<>();
        String strZzL = zzfhd.zza().zzL();
        if (!TextUtils.isEmpty(strZzL)) {
            map.put("Host", strZzL);
        }
        map.put("Accept", "application/vnd.gsma.eap-relay.v1.0+json");
        map.put("Accept-Language", "en-US,en;q=0.5");
        map.put("User-Agent", zzfhd.zza().zzas());
        return map;
    }

    private HashMap<String, String> zzw() {
        HashMap<String, String> map = new HashMap<>();
        String strZzL = zzfhd.zza().zzL();
        if (!TextUtils.isEmpty(strZzL)) {
            map.put("Host", strZzL);
        }
        map.put(FileSyncModel.ContentTypeHeader, "application/vnd.gsma.eap-relay.v1.0+json");
        map.put("Accept", "application/vnd.gsma.eap-relay.v1.0+json, text/vnd.wap.connectivity-xml");
        map.put("Accept-Language", "en-US,en;q=0.5");
        map.put("User-Agent", zzfhd.zza().zzas());
        return map;
    }

    public void zza(zzfjw zzfjwVar) {
        this.zza = zzfjwVar;
    }

    public zzjxr<?> zzb(zzjxu<Void> zzjxuVar) {
        zzjxr<Void> zzjxrVarZza = this.zza.zza(this.zzb, zzt());
        zzjxrVarZza.zza(zzjxuVar);
        return zzjxrVarZza;
    }

    public zzjxr<?> zzc(String str, zzjxu<Void> zzjxuVar) {
        zzjxr<Void> zzjxrVarZza = this.zza.zza(this.zzb, zzu(str));
        zzjxrVarZza.zza(zzjxuVar);
        return zzjxrVarZza;
    }

    public zzjxr<?> zzd(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzb = this.zza.zzb(this.zzb, zzt(), map);
        zzjxrVarZzb.zza(zzjxuVar);
        return zzjxrVarZzb;
    }

    public zzjxr<?> zze(Map<String, Object> map, zzjxu<Void> zzjxuVar) {
        zzjxr<Void> zzjxrVarZzc = this.zza.zzc(this.zzb, zzt(), map);
        zzjxrVarZzc.zza(zzjxuVar);
        return zzjxrVarZzc;
    }

    public zzjxr<?> zzf(SmsOtpSecondRequest smsOtpSecondRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzd = this.zza.zzd(this.zzb, zzt(), smsOtpSecondRequest.getTerminal_id(), smsOtpSecondRequest.getOtp());
        zzjxrVarZzd.zza(zzjxuVar);
        return zzjxrVarZzd;
    }

    public zzjxr<?> zzg(OpenIdRequest openIdRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZze = this.zza.zze(this.zzb, zzt(), openIdRequest.getTerminal_id(), openIdRequest.getTerminal_vendor(), openIdRequest.getTerminal_model(), openIdRequest.getTerminal_sw_version(), openIdRequest.getApp(), openIdRequest.getVers(), openIdRequest.getEntitlement_version(), openIdRequest.getCompanion_terminal_id());
        zzjxrVarZze.zza(zzjxuVar);
        return zzjxrVarZze;
    }

    public zzjxr<?> zzh(OpenIdAccessTokenRequest openIdAccessTokenRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzf = this.zza.zzf(this.zzb, zzt(), openIdAccessTokenRequest.getTerminal_id(), openIdAccessTokenRequest.getAuthorizationCode(), openIdAccessTokenRequest.getTerminal_vendor(), openIdAccessTokenRequest.getTerminal_model(), openIdAccessTokenRequest.getTerminal_sw_version(), openIdAccessTokenRequest.getApp(), openIdAccessTokenRequest.getVers());
        zzjxrVarZzf.zza(zzjxuVar);
        return zzjxrVarZzf;
    }

    public zzjxr<?> zzi(OpenIdTokenRequest openIdTokenRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzf = this.zza.zzf(this.zzb, zzt(), openIdTokenRequest.getTerminal_id(), openIdTokenRequest.getAccess_token(), openIdTokenRequest.getTerminal_vendor(), openIdTokenRequest.getTerminal_model(), openIdTokenRequest.getTerminal_sw_version(), openIdTokenRequest.getApp(), openIdTokenRequest.getVers());
        zzjxrVarZzf.zza(zzjxuVar);
        return zzjxrVarZzf;
    }

    public zzjxr<?> zzj(OpenIdTokenRequestWithCode openIdTokenRequestWithCode, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzg = openIdTokenRequestWithCode.getRedirectUrl() == null ? this.zza.zzg(this.zzb, zzt(), openIdTokenRequestWithCode.getCode(), openIdTokenRequestWithCode.getState()) : this.zza.zzh(openIdTokenRequestWithCode.getRedirectUrl(), zzt());
        zzjxrVarZzg.zza(zzjxuVar);
        return zzjxrVarZzg;
    }

    public zzjxr<?> zzk(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzi = this.zza.zzi(this.zzb, zzt(), map);
        zzjxrVarZzi.zza(zzjxuVar);
        return zzjxrVarZzi;
    }

    public zzjxr<?> zzl(Map<String, Object> map, zzjxu<EapRelayPacket> zzjxuVar) {
        zzjxr<EapRelayPacket> zzjxrVarZzj = this.zza.zzj(this.zzb, zzv(), map);
        zzjxrVarZzj.zza(zzjxuVar);
        return zzjxrVarZzj;
    }

    public zzjxr<?> zzm(EapPayldRequest eapPayldRequest, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzk = this.zza.zzk(this.zzb, zzt(), eapPayldRequest.getTerminal_id(), eapPayldRequest.getEap_payld(), eapPayldRequest.getApp(), eapPayldRequest.getTerminal_vendor(), eapPayldRequest.getTerminal_model(), eapPayldRequest.getTerminal_sw_version(), eapPayldRequest.getVers());
        zzjxrVarZzk.zza(zzjxuVar);
        return zzjxrVarZzk;
    }

    public zzjxr<?> zzn(EapPayldRequestTs43 eapPayldRequestTs43, zzjxu<ResponseBody> zzjxuVar) {
        zzjxr<ResponseBody> zzjxrVarZzl = this.zza.zzl(this.zzb, zzw(), eapPayldRequestTs43);
        zzjxrVarZzl.zza(zzjxuVar);
        return zzjxrVarZzl;
    }

    public zzjxr<?> zzo(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzm = this.zza.zzm(this.zzb, zzt(), map);
        zzjxrVarZzm.zza(zzjxuVar);
        return zzjxrVarZzm;
    }

    public zzjxr<?> zzp(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzn = this.zza.zzn(this.zzb, zzt(), map);
        zzjxrVarZzn.zza(zzjxuVar);
        return zzjxrVarZzn;
    }

    public zzjxr<?> zzq(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzo = this.zza.zzo(this.zzb, zzt(), map);
        Object obj = map.get("companion_device_service");
        Objects.toString(obj);
        OdsaLog.d("Companion_device_service : ".concat(String.valueOf(obj)));
        zzjxrVarZzo.zza(zzjxuVar);
        return zzjxrVarZzo;
    }

    public zzjxr<?> zzr(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzp = this.zza.zzp(this.zzb, zzt(), map);
        zzjxrVarZzp.zza(zzjxuVar);
        return zzjxrVarZzp;
    }

    public zzjxr<?> zzs(Map<String, Object> map, zzjxu<Rcc14Response> zzjxuVar) {
        zzjxr<Rcc14Response> zzjxrVarZzq = this.zza.zzq(this.zzb, zzt(), map);
        zzjxrVarZzq.zza(zzjxuVar);
        return zzjxrVarZzq;
    }
}
