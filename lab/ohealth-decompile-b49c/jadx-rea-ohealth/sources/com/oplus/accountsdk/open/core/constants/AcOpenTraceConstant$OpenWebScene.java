package com.oplus.accountsdk.open.core.constants;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes11.dex */
public enum AcOpenTraceConstant$OpenWebScene {
    LOGIN("login"),
    OAUTH("oauth"),
    REFRESH(Constants.JsbConstants.METHOD_REFRESH),
    OTHER(Vo2MaxRecord.MeasurementMethod.OTHER);

    public final String scene;

    AcOpenTraceConstant$OpenWebScene(String str) {
        this.scene = str;
    }
}
