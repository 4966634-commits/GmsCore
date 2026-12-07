package com.heytap.health.core.webservice.url;

import androidx.annotation.NonNull;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class UrlInfo {
    public static final int LOAD_DATA = 100;
    private String extra;
    private UrlInfo parentUrlInfo;
    private List<UrlInfo> subUrlInfoList = new LinkedList();
    private int type;
    private String url;

    public UrlInfo(String str) {
        this.url = str;
    }

    public void addSubInfo(UrlInfo urlInfo) {
        this.subUrlInfoList.add(0, urlInfo);
    }

    public String getExtra() {
        return this.extra;
    }

    public UrlInfo getParentUrlInfo() {
        return this.parentUrlInfo;
    }

    public List<UrlInfo> getSubUrlInfoList() {
        return this.subUrlInfoList;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void removeSubInfo(UrlInfo urlInfo) {
        if (this.subUrlInfoList.contains(urlInfo)) {
            this.subUrlInfoList.remove(urlInfo);
        }
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setParentUrlInfo(UrlInfo urlInfo) {
        this.parentUrlInfo = urlInfo;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @NonNull
    public String toString() {
        return "UrlInfo---url: " + getUrl() + ", type: " + getType() + ", extra: " + getExtra();
    }

    public UrlInfo(String str, int i, String str2) {
        this.url = str;
        this.type = i;
        this.extra = str2;
    }
}
