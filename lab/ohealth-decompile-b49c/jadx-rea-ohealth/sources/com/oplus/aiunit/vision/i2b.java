package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public class i2b implements pu6 {
    public static final Set<String> a = new HashSet();

    @Override // com.oplus.aiunit.vision.pu6
    public void a(String str) {
        c(str, null);
    }

    @Override // com.oplus.aiunit.vision.pu6
    public void b(String str, Throwable th) {
    }

    @Override // com.oplus.aiunit.vision.pu6
    public void c(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOG_Effective", str, th);
        set.add(str);
    }

    public void d(String str, Throwable th) {
    }

    @Override // com.oplus.aiunit.vision.pu6
    public void debug(String str) {
        d(str, null);
    }
}
