package com.heytap.health;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class EcgProcessHelper {
    public static final int ECG_USER_MODE_2MIN = 2;
    public static final int ECG_USER_MODE_OFF = 1;
    public static final int ECG_USER_MODE_ON = 0;

    static {
        System.loadLibrary("ecgprocess");
    }

    public static native int offline_QRSDet_process(int[] iArr, int[] iArr2, int[] iArr3, int i, int i2, int i3, int i4, int i5, EcgResult ecgResult);
}
