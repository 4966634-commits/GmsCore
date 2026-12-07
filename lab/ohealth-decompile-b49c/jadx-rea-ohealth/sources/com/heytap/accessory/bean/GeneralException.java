package com.heytap.accessory.bean;

/* loaded from: classes3.dex */
public class GeneralException extends Exception {
    private int mErrorCode;

    public GeneralException() {
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public GeneralException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }

    public GeneralException(int i, Throwable th) {
        super(th);
    }

    public GeneralException(int i, String str, Throwable th) {
        super(str, th);
        this.mErrorCode = i;
    }
}
