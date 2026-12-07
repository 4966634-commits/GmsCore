package com.google.android.gms.internal.wear_companion;

import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapPayldResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.InitialResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.IpAuthResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManagePushTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.OAuthTokenResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RequestBase;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusResponse;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfjo {
    private zzfjn zza;
    private String zzb;

    public zzfjo(String str, zzfjn zzfjnVar) {
        this.zzb = str;
        this.zza = zzfjnVar;
    }

    private HashMap<String, String> zzj() {
        HashMap<String, String> map = new HashMap<>();
        map.put(FileSyncModel.ContentTypeHeader, FileSyncModel.JsonMime);
        map.put("Accept", FileSyncModel.JsonMime);
        map.put("x-generic-protocol-version", "1.0");
        map.put("x-application-category", "WearOSSubscription");
        if (zzfit.zzl() == zzffr.OAUTH_2.ordinal()) {
            map.put("authorization", "Bearer ".concat(String.valueOf(zzfit.zzf())));
        }
        return map;
    }

    public void zza(zzfjn zzfjnVar) {
        this.zza = zzfjnVar;
    }

    public zzjxr<?> zzb(List<InitialRequest> list, zzjxu<List<InitialResponse>> zzjxuVar) {
        zzjxr<List<InitialResponse>> zzjxrVarZza = this.zza.zza(this.zzb, zzj(), list);
        zzjxrVarZza.zza(zzjxuVar);
        return zzjxrVarZza;
    }

    public zzjxr<?> zzc(List<IpAuthRequest> list, zzjxu<List<IpAuthResponse>> zzjxuVar) {
        zzjxr<List<IpAuthResponse>> zzjxrVarZzc = this.zza.zzc(this.zzb, zzj(), list);
        zzjxrVarZzc.zza(zzjxuVar);
        return zzjxrVarZzc;
    }

    public zzjxr<?> zzd(List<EapPayldRequest> list, zzjxu<List<EapPayldResponse>> zzjxuVar) {
        zzjxr<List<EapPayldResponse>> zzjxrVarZzb = this.zza.zzb(this.zzb, zzj(), list);
        zzjxrVarZzb.zza(zzjxuVar);
        return zzjxrVarZzb;
    }

    public zzjxr<?> zze(OAuthTokenRequest oAuthTokenRequest, zzjxu<OAuthTokenResponse> zzjxuVar, String str, String str2) {
        String path;
        HashMap map = new HashMap();
        map.put("Accept", FileSyncModel.JsonMime);
        try {
            path = new URL(oAuthTokenRequest.getRedirectUri()).getPath();
            try {
                if (path.startsWith("/") && path.length() > 1) {
                    path = path.substring(1, path.length());
                }
            } catch (MalformedURLException unused) {
            }
        } catch (MalformedURLException unused2) {
            path = "/token";
        }
        zzjxr<OAuthTokenResponse> zzjxrVarZzd = this.zza.zzd(path, map, oAuthTokenRequest.getGrantType(), oAuthTokenRequest.getCode(), oAuthTokenRequest.getRedirectUri(), oAuthTokenRequest.getClientId());
        zzjxrVarZzd.zza(zzjxuVar);
        return zzjxrVarZzd;
    }

    public zzjxr<?> zzf(List<RequestBase> list, zzjxu<List<RegisteredDevicesResponse>> zzjxuVar) {
        zzjxr<List<RegisteredDevicesResponse>> zzjxrVarZze = this.zza.zze(this.zzb, zzj(), list);
        zzjxrVarZze.zza(zzjxuVar);
        return zzjxrVarZze;
    }

    public zzjxr<?> zzg(List<RequestBase> list, zzjxu<List<ServiceEntitlementStatusResponse>> zzjxuVar) {
        zzjxr<List<ServiceEntitlementStatusResponse>> zzjxrVarZzf = this.zza.zzf(this.zzb, zzj(), list);
        zzjxrVarZzf.zza(zzjxuVar);
        return zzjxrVarZzf;
    }

    public zzjxr<?> zzh(List<RequestBase> list, zzjxu<List<ManagePushTokenResponse>> zzjxuVar) {
        zzjxr<List<ManagePushTokenResponse>> zzjxrVarZzg = this.zza.zzg(this.zzb, zzj(), list);
        zzjxrVarZzg.zza(zzjxuVar);
        return zzjxrVarZzg;
    }

    public zzjxr<?> zzi(List<RequestBase> list, zzjxu<List<ManageServiceResponse>> zzjxuVar) {
        zzjxr<List<ManageServiceResponse>> zzjxrVarZzh = this.zza.zzh(this.zzb, zzj(), list);
        zzjxrVarZzh.zza(zzjxuVar);
        return zzjxrVarZzh;
    }
}
