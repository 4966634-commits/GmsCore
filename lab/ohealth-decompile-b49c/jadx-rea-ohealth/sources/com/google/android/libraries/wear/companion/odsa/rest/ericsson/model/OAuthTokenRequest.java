package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class OAuthTokenRequest {

    @zzjbp(zza = "client_id")
    private String clientId;

    @zzjbp(zza = "code")
    private String code;

    @zzjbp(zza = "grant_type")
    private String grantType = "authorization_code";

    @zzjbp(zza = "redirect_uri")
    private String redirectUri;

    private OAuthTokenRequest(String str, String str2, String str3) {
        this.code = str;
        this.redirectUri = str2;
        this.clientId = str3;
    }

    public static OAuthTokenRequest make(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str == null) {
            throw new IllegalArgumentException("code is null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("redirectUri is null");
        }
        if (str3 != null) {
            return new OAuthTokenRequest(str, str2, str3);
        }
        throw new IllegalArgumentException("clientId is null");
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getCode() {
        return this.code;
    }

    public String getGrantType() {
        return this.grantType;
    }

    public String getRedirectUri() {
        return this.redirectUri;
    }
}
