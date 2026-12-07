package com.google.android.gms.internal.wearable_oem;

import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzbf {
    public static List zza(long... jArr) {
        int length = jArr.length;
        return length == 0 ? Collections.EMPTY_LIST : new zzbe(jArr, 0, length);
    }

    public static /* synthetic */ int zzb(long[] jArr, long j, int i, int i2) {
        while (i < i2) {
            if (jArr[i] == j) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
