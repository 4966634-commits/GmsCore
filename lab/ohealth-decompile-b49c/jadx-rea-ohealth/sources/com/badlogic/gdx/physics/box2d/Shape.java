package com.badlogic.gdx.physics.box2d;

import com.oplus.aiunit.vision.dc6;

/* loaded from: classes9.dex */
public abstract class Shape implements dc6 {
    public long i;

    public enum Type {
        Circle,
        Edge,
        Polygon,
        Chain
    }

    private native void jniDispose(long j);

    private native void jniSetRadius(long j, float f);

    public void b(float f) {
        jniSetRadius(this.i, f);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        jniDispose(this.i);
    }
}
