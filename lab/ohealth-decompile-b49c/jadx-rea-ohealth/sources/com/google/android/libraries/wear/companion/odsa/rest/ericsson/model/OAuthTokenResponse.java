package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class OAuthTokenResponse {

    @zzjbp(zza = zzfjs.zzae)
    private String accessToken;

    @zzjbp(zza = "expires_in")
    private int expiresIn;

    @zzjbp(zza = "refresh_token")
    private String refreshToken;

    @zzjbp(zza = "scope")
    private String scope;

    @zzjbp(zza = "token_type")
    private String tokenType;

    public String getAccessToken() {
        return this.accessToken;
    }

    public int getExpiresIn() {
        return this.expiresIn;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }
}
