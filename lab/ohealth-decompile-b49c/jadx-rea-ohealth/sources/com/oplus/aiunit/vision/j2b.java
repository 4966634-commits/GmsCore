package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class j2b implements l5b {
    public static final Set<String> a = new HashSet();

    @Override // com.oplus.aiunit.vision.l5b
    public void a(String str) {
        c(str, null);
    }

    @Override // com.oplus.aiunit.vision.l5b
    public void b(String str, Throwable th) {
        if (vma.a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.oplus.aiunit.vision.l5b
    public void c(String str, Throwable th) {
        Set<String> set = a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    public void d(String str, Throwable th) {
        if (vma.a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.oplus.aiunit.vision.l5b
    public void debug(String str) {
        d(str, null);
    }
}
