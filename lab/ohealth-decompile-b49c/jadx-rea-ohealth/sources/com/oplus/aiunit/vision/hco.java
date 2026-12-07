package com.oplus.aiunit.vision;

import java.nio.FloatBuffer;

/* loaded from: classes9.dex */
public interface hco extends dc6 {
    FloatBuffer a(boolean z);

    int c();

    void d(m8i m8iVar, int[] iArr);

    @Override // com.oplus.aiunit.vision.dc6
    void dispose();

    dco getAttributes();

    void invalidate();

    void k(m8i m8iVar, int[] iArr);

    void l(float[] fArr, int i, int i2);
}
