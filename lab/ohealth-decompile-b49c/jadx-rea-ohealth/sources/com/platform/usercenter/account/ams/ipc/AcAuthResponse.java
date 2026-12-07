package com.platform.usercenter.account.ams.ipc;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@Keep
/* loaded from: classes12.dex */
public class AcAuthResponse {

    @NonNull
    private String accessToken;

    @Nullable
    private Long accessTokenExp;

    @Nullable
    private Long accessTokenRfAdv;

    @NonNull
    private String deviceId;

    @Nullable
    private String extraDataJson;

    @NonNull
    private String host;

    @Nullable
    private String id;

    @NonNull
    private String idToken;

    @NonNull
    private String pkgSign;

    @NonNull
    private String refreshToken;

    @Nullable
    private Long refreshTokenExp;

    @Nullable
    private Long refreshTokenRfAdv;
    private long serverDiffTime;

    public AcAuthResponse(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, Long l5) {
        this.idToken = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.pkgSign = str4;
        this.deviceId = str5;
        this.host = str6;
        this.accessTokenExp = l;
        this.refreshTokenExp = l2;
        this.accessTokenRfAdv = l3;
        this.refreshTokenRfAdv = l4;
        this.serverDiffTime = l5.longValue();
    }

    @NonNull
    public String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public Long getAccessTokenExp() {
        return this.accessTokenExp;
    }

    @Nullable
    public Long getAccessTokenRfAdv() {
        return this.accessTokenRfAdv;
    }

    @NonNull
    public String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public String getExtraDataJson() {
        return this.extraDataJson;
    }

    @NonNull
    public String getHost() {
        return this.host;
    }

    public String getId() {
        return this.id;
    }

    @NonNull
    public String getIdToken() {
        return this.idToken;
    }

    @NonNull
    public String getPkgSign() {
        return this.pkgSign;
    }

    @NonNull
    public String getRefreshToken() {
        return this.refreshToken;
    }

    @Nullable
    public Long getRefreshTokenExp() {
        return this.refreshTokenExp;
    }

    @Nullable
    public Long getRefreshTokenRfAdv() {
        return this.refreshTokenRfAdv;
    }

    public long getServerDiffTime() {
        return this.serverDiffTime;
    }

    public void setAccessToken(@NonNull String str) {
        this.accessToken = str;
    }

    public void setAccessTokenExp(@Nullable Long l) {
        this.accessTokenExp = l;
    }

    public void setAccessTokenRfAdv(@Nullable Long l) {
        this.accessTokenRfAdv = l;
    }

    public void setDeviceId(@NonNull String str) {
        this.deviceId = str;
    }

    public void setExtraDataJson(@Nullable String str) {
        this.extraDataJson = str;
    }

    public void setHost(@NonNull String str) {
        this.host = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIdToken(@NonNull String str) {
        this.idToken = str;
    }

    public void setPkgSign(@NonNull String str) {
        this.pkgSign = str;
    }

    public void setRefreshToken(@NonNull String str) {
        this.refreshToken = str;
    }

    public void setRefreshTokenExp(@Nullable Long l) {
        this.refreshTokenExp = l;
    }

    public void setRefreshTokenRfAdv(Long l) {
        this.refreshTokenRfAdv = l;
    }

    public void setServerDiffTime(long j) {
        this.serverDiffTime = j;
    }

    public AcAuthResponse(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4) {
        this.idToken = str;
        this.accessToken = str2;
        this.refreshToken = str3;
        this.pkgSign = str4;
        this.deviceId = str5;
        this.host = str6;
        this.accessTokenExp = l;
        this.refreshTokenExp = l2;
        this.accessTokenRfAdv = l3;
        this.refreshTokenRfAdv = l4;
    }
}
