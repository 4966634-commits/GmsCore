package com.heytap.mspsdk.exception;

/* loaded from: classes9.dex */
public class MspProxyException extends MspSdkException {
    public MspProxyException(Throwable th) {
        super(th.getMessage(), th, -1);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        return super.getCause();
    }
}
