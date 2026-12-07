package com.oplus.aiunit.vision;

import java.nio.ShortBuffer;

/* loaded from: classes9.dex */
public interface d6a extends dc6 {
    ShortBuffer a(boolean z);

    void bind();

    @Override // com.oplus.aiunit.vision.dc6
    void dispose();

    void e(short[] sArr, int i, int i2);

    int f();

    void invalidate();

    int j();

    void unbind();
}
