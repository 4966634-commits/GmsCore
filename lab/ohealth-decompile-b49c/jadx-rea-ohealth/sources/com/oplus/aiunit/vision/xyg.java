package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class xyg extends qd1<xyg> {
    @NonNull
    @CheckResult
    public static xyg w0(@NonNull gtn<Bitmap> gtnVar) {
        return new xyg().s0(gtnVar);
    }

    @NonNull
    @CheckResult
    public static xyg x0(@NonNull Class<?> cls) {
        return new xyg().e(cls);
    }

    @NonNull
    @CheckResult
    public static xyg y0(@NonNull ta6 ta6Var) {
        return new xyg().f(ta6Var);
    }

    @NonNull
    @CheckResult
    public static xyg z0(@NonNull nka nkaVar) {
        return new xyg().m0(nkaVar);
    }

    @Override // com.oplus.aiunit.vision.qd1
    public boolean equals(Object obj) {
        return (obj instanceof xyg) && super.equals(obj);
    }

    @Override // com.oplus.aiunit.vision.qd1
    public int hashCode() {
        return super.hashCode();
    }
}
