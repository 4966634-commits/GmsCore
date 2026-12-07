package com.heytap.mspsdk.exception;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class MspSdkException extends RuntimeException {
    private int code;

    public MspSdkException(int i, String str) {
        super(str);
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "MspSdkException{code=" + this.code + ",message=" + super.toString() + AbstractJsonLexerKt.END_OBJ;
    }

    public MspSdkException(String str, Throwable th, int i) {
        super(str, th);
        this.code = i;
    }
}
