package com.google.android.gms.internal.wearable_oem;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbc extends zzbd {
    public static List zza(float... fArr) {
        int length = fArr.length;
        return length == 0 ? Collections.EMPTY_LIST : new zzbb(fArr, 0, length);
    }

    public static /* synthetic */ int zzb(float[] fArr, float f, int i, int i2) {
        while (i < i2) {
            if (fArr[i] == f) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
