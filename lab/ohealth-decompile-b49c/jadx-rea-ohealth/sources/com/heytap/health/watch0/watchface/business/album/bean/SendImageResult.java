package com.heytap.health.watch0.watchface.business.album.bean;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class SendImageResult {
    private int mFailedCount;
    private int mSuccessCount;
    private String mSuccessResult;
    private int mTotalCount;

    public int getFailedCount() {
        return this.mFailedCount;
    }

    public int getSuccessCount() {
        return this.mSuccessCount;
    }

    public String getSuccessResult() {
        return this.mSuccessResult;
    }

    public int getTotalCount() {
        return this.mTotalCount;
    }

    public void setFailedCount(int i) {
        this.mFailedCount = i;
    }

    public void setSuccessCount(int i) {
        this.mSuccessCount = i;
    }

    public void setSuccessResult(String str) {
        this.mSuccessResult = str;
    }

    public void setTotalCount(int i) {
        this.mTotalCount = i;
    }

    public String toString() {
        return "SendImageResult{mTotalCount=" + this.mTotalCount + ", mSuccessCount=" + this.mSuccessCount + ", mFailedCount=" + this.mFailedCount + ", mSuccessResult='" + this.mSuccessResult + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
