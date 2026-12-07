package com.oplus.accountsdk.open.core.constants;

import com.platform.account.webview.constant.Constants;

/* loaded from: classes11.dex */
public enum AcOpenTraceConstant$AuthorizeNetScene {
    EXPIRED("expired"),
    LOGIN("login"),
    SILENCE("silence"),
    REFRESH(Constants.JsbConstants.METHOD_REFRESH);

    public final String scene;

    AcOpenTraceConstant$AuthorizeNetScene(String str) {
        this.scene = str;
    }
}
