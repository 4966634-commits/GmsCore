package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class x4f {
    public final boolean a;

    public x4f(boolean z) {
        this.a = z;
    }

    public void a(v2h[] v2hVarArr) {
        if (!this.a || v2hVarArr == null || v2hVarArr.length < 3) {
            return;
        }
        v2h v2hVar = v2hVarArr[0];
        v2hVarArr[0] = v2hVarArr[2];
        v2hVarArr[2] = v2hVar;
    }
}
