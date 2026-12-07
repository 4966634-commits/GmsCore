package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes9.dex */
public class vv0 {
    public static final py1 a = new py1() { // from class: com.oplus.aiunit.vision.uv0
        @Override // com.oplus.aiunit.vision.py1
        public final boolean getAsBoolean() {
            return vv0.a();
        }
    };

    public static /* synthetic */ boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean b() {
        return tv0.a(a);
    }
}
