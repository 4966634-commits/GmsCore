package com.google.android.libraries.wear.companion.odsa.auth.oauth2.model;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class AppMetaData {

    @zzjbp(zza = "carrier-authentication-portal")
    private String mCarrierAuthenticationPortal;

    @zzjbp(zza = "client-id")
    private String mClientId;

    @zzjbp(zza = "client-secret")
    private String mClientSecret;

    @zzjbp(zza = "redirect-uri")
    private String mRedirectUri;

    @zzjbp(zza = "scope")
    private String mScope;

    @zzjbp(zza = zzfjm.zzW)
    private String mServiceName;

    public String getCarrierAuthenticationPortal() {
        return this.mCarrierAuthenticationPortal;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public String getClientSecret() {
        return this.mClientSecret;
    }

    public String getRedirectUri() {
        return this.mRedirectUri;
    }

    public String getScope() {
        return this.mScope;
    }

    public String getServiceName() {
        return this.mServiceName;
    }
}
