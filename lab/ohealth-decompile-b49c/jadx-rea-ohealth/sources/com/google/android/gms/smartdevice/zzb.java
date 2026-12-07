package com.google.android.gms.smartdevice;

import com.oplus.aiunit.vision.ej3;

/* loaded from: classes3.dex */
public class zzb extends ej3 {
    public static String getStatusCodeString(int i) {
        switch (i) {
            case 10500:
                return "SERVER_ERROR";
            case 10501:
                return "ACCOUNT_UNSUPPORTED";
            case 10502:
                return "INVALID_TOKEN_RESPONSE";
            default:
                return ej3.getStatusCodeString(i);
        }
    }
}
