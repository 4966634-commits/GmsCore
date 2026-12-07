package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class OpenIdTokenRequestWithCode {
    private String code;
    private String redirectUrl;
    private String state;

    private OpenIdTokenRequestWithCode(String str, String str2, String str3) {
        this.redirectUrl = str;
        this.code = str2;
        this.state = str3;
    }

    public static OpenIdTokenRequestWithCode make(String str, @Nullable String str2, @Nullable String str3) throws IllegalArgumentException {
        if (str2 != null) {
            return new OpenIdTokenRequestWithCode(str, str2, str3);
        }
        throw new IllegalArgumentException("authorizationCode is null");
    }

    public String getCode() {
        return this.code;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public String getState() {
        return this.state;
    }
}
