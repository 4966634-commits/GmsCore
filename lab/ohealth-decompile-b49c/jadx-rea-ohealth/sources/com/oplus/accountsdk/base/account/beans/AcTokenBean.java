package com.oplus.accountsdk.base.account.beans;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class AcTokenBean {
    private String accessToken;
    private Long accessTokenExp;
    private Long accessTokenRfAdv;
    private String idToken;
    private String refreshToken;
    private Long refreshTokenExp;
    private Long refreshTokenRfAdv;

    public AcTokenBean(String str, String str2, String str3, Long l, Long l2, Long l3, Long l4) {
        this.idToken = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.accessTokenExp = l;
        this.refreshTokenExp = l2;
        this.accessTokenRfAdv = l3;
        this.refreshTokenRfAdv = l4;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    public Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    public String getIdToken() {
        return this.idToken;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    public Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setAccessTokenExp(Long l) {
        this.accessTokenExp = l;
    }

    public void setAccessTokenRfAdv(Long l) {
        this.accessTokenRfAdv = l;
    }

    public void setIdToken(String str) {
        this.idToken = str;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setRefreshTokenExp(Long l) {
        this.refreshTokenExp = l;
    }

    public void setRefreshTokenRfAdv(Long l) {
        this.refreshTokenRfAdv = l;
    }
}
