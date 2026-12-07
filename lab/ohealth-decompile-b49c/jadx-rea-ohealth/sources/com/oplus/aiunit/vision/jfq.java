package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* loaded from: classes3.dex */
public final class jfq {
    public final SparseIntArray a = new SparseIntArray();
    public com.google.android.gms.common.b b;

    public jfq(@NonNull com.google.android.gms.common.b bVar) {
        ise.l(bVar);
        this.b = bVar;
    }

    public final int a(@NonNull Context context, @NonNull a.f fVar) {
        ise.l(context);
        ise.l(fVar);
        int iH = 0;
        if (!fVar.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = fVar.getMinApkVersion();
        int iB = b(context, minApkVersion);
        if (iB != -1) {
            return iB;
        }
        SparseIntArray sparseIntArray = this.a;
        synchronized (sparseIntArray) {
            int i = 0;
            while (true) {
                try {
                    if (i >= sparseIntArray.size()) {
                        iH = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > minApkVersion && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iH == -1) {
                iH = this.b.h(context, minApkVersion);
            }
            sparseIntArray.put(minApkVersion, iH);
        }
        return iH;
    }

    public final int b(Context context, int i) {
        int i2;
        SparseIntArray sparseIntArray = this.a;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void c() {
        SparseIntArray sparseIntArray = this.a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
    }
}
