package com.heytap.accessory.authcode;

import com.heytap.accessory.CommonStatusCodes;

/* loaded from: classes3.dex */
public class AuthFailureException extends Exception {
    private int mErrorCode;

    public AuthFailureException(int i) {
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMessage() {
        return CommonStatusCodes.getStatusCodeString(this.mErrorCode);
    }
}
