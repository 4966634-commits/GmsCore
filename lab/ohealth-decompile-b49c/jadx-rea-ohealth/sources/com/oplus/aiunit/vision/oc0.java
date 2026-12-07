package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.oc0;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public final class oc0 {
    public static final fqh a = eeh.d(new Callable() { // from class: com.oplus.aiunit.vision.nc0
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return oc0.a.a;
        }
    });

    public static final class a {
        public static final fqh a = new so8(new Handler(Looper.getMainLooper()), true);
    }

    public static fqh b() {
        return eeh.e(a);
    }
}
