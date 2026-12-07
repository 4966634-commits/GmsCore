package com.heytap.health.core.webservice.url;

import com.oplus.aiunit.vision.f2b;
import com.platform.account.webview.constant.Constants;
import java.util.List;

/* loaded from: classes10.dex */
public class UrlTree {
    private final String TAG = UrlTree.class.getSimpleName();
    private UrlInfo mCurrentUrlInfo;
    private UrlInfo mRootUrlInfo;

    public UrlInfo getCurrentUrlInfo() {
        return this.mCurrentUrlInfo;
    }

    public void next() {
        List<UrlInfo> subUrlInfoList;
        f2b.c(this.TAG, Constants.JS_VIP_NEXT_BTN_PRESS);
        UrlInfo urlInfo = this.mCurrentUrlInfo;
        if (urlInfo != null && (subUrlInfoList = urlInfo.getSubUrlInfoList()) != null) {
            this.mCurrentUrlInfo = subUrlInfoList.get(0);
        }
        String str = this.TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("next---:getUrl ");
        UrlInfo urlInfo2 = this.mCurrentUrlInfo;
        sb.append(urlInfo2 == null ? " " : urlInfo2.getUrl());
        f2b.c(str, sb.toString());
    }

    public void pre() {
        UrlInfo parentUrlInfo;
        f2b.c(this.TAG, "pre");
        UrlInfo urlInfo = this.mCurrentUrlInfo;
        if (urlInfo != null && (parentUrlInfo = urlInfo.getParentUrlInfo()) != null) {
            parentUrlInfo.removeSubInfo(this.mCurrentUrlInfo);
            parentUrlInfo.addSubInfo(this.mCurrentUrlInfo);
            this.mCurrentUrlInfo = parentUrlInfo;
        }
        String str = this.TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("pre---:getUrl ");
        UrlInfo urlInfo2 = this.mCurrentUrlInfo;
        sb.append(urlInfo2 == null ? " " : urlInfo2.getUrl());
        f2b.c(str, sb.toString());
    }

    public void push(UrlInfo urlInfo) {
        f2b.c(this.TAG, "push: " + urlInfo);
        if (urlInfo == null) {
            return;
        }
        if (this.mRootUrlInfo == null) {
            this.mRootUrlInfo = urlInfo;
            this.mCurrentUrlInfo = urlInfo;
            return;
        }
        List<UrlInfo> subUrlInfoList = this.mCurrentUrlInfo.getSubUrlInfoList();
        urlInfo.setParentUrlInfo(this.mCurrentUrlInfo);
        if (!subUrlInfoList.contains(urlInfo)) {
            this.mCurrentUrlInfo.addSubInfo(urlInfo);
        }
        this.mCurrentUrlInfo = urlInfo;
    }
}
