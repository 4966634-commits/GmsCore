package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class t3l {
    public hy1 a;
    public hy1 b;
    public final fbo c;
    public float d;
    public float e;
    public float f;

    public t3l() {
        fbo fboVar = new fbo();
        this.c = fboVar;
        fboVar.d(0.0f, 0.0f);
        this.d = Float.MAX_VALUE;
        this.e = 6.0f;
        this.f = 0.8f;
    }

    public String toString() {
        return "SpringDef{target=" + this.c + ", frequencyHz=" + this.e + ", dampingRatio=" + this.f + "}@" + hashCode();
    }
}
