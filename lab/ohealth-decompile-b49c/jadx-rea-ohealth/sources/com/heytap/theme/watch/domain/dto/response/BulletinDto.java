package com.heytap.theme.watch.domain.dto.response;

import com.oplus.aiunit.vision.tjm;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class BulletinDto {

    @tjm(1)
    private String bulletinUrl;

    @tjm(2)
    private String explainIPUrl;

    @tjm(10)
    private String historyUserAgreeUrl;

    @tjm(5)
    private String notesUrl;

    @tjm(3)
    private String priPolicyUrl;

    @tjm(7)
    private String themeWatchH5Url;

    @tjm(4)
    private String userAgreeUrl;

    @tjm(9)
    private long userAgreeUrlVersion;

    @tjm(6)
    private String vipNotesUrl;

    public String getBulletinUrl() {
        return this.bulletinUrl;
    }

    public String getExplainIPUrl() {
        return this.explainIPUrl;
    }

    public String getHistoryUserAgreeUrl() {
        return this.historyUserAgreeUrl;
    }

    public String getNotesUrl() {
        return this.notesUrl;
    }

    public String getPriPolicyUrl() {
        return this.priPolicyUrl;
    }

    public String getThemeWatchH5Url() {
        return this.themeWatchH5Url;
    }

    public String getUserAgreeUrl() {
        return this.userAgreeUrl;
    }

    public long getUserAgreeUrlVersion() {
        return this.userAgreeUrlVersion;
    }

    public String getVipNotesUrl() {
        return this.vipNotesUrl;
    }

    public void setBulletinUrl(String str) {
        this.bulletinUrl = str;
    }

    public void setExplainIPUrl(String str) {
        this.explainIPUrl = str;
    }

    public void setHistoryUserAgreeUrl(String str) {
        this.historyUserAgreeUrl = str;
    }

    public void setNotesUrl(String str) {
        this.notesUrl = str;
    }

    public void setPriPolicyUrl(String str) {
        this.priPolicyUrl = str;
    }

    public void setThemeWatchH5Url(String str) {
        this.themeWatchH5Url = str;
    }

    public void setUserAgreeUrl(String str) {
        this.userAgreeUrl = str;
    }

    public void setUserAgreeUrlVersion(long j) {
        this.userAgreeUrlVersion = j;
    }

    public void setVipNotesUrl(String str) {
        this.vipNotesUrl = str;
    }

    public String toString() {
        return "BulletinDto{bulletinUrl='" + this.bulletinUrl + "', explainIPUrl='" + this.explainIPUrl + "', priPolicyUrl='" + this.priPolicyUrl + "', userAgreeUrl='" + this.userAgreeUrl + "', notesUrl='" + this.notesUrl + "', vipNotesUrl='" + this.vipNotesUrl + "', themeWatchH5Url='" + this.themeWatchH5Url + "', userAgreeUrlVersion='" + this.userAgreeUrlVersion + "', historyUserAgreeUrl='" + this.historyUserAgreeUrl + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
