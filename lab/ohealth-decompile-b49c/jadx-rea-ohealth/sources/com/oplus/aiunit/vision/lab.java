package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class lab {
    public final fbo a = new fbo();
    public final fbo b = new fbo();

    public static final void b(lab labVar, fbo fboVar, fbo fboVar2) {
        fbo fboVar3 = labVar.a;
        float f = fboVar3.a * fboVar.a;
        fbo fboVar4 = labVar.b;
        float f2 = fboVar4.a;
        float f3 = fboVar.b;
        fboVar2.a = f + (f2 * f3);
        fboVar2.b = (fboVar3.b * fboVar.a) + (fboVar4.b * f3);
    }

    public final lab a() {
        fbo fboVar = this.a;
        float f = fboVar.a;
        fbo fboVar2 = this.b;
        float f2 = fboVar2.a;
        float f3 = fboVar.b;
        float f4 = fboVar2.b;
        float f5 = (f * f4) - (f2 * f3);
        if (f5 != 0.0f) {
            f5 = 1.0f / f5;
        }
        fboVar.a = f4 * f5;
        float f6 = -f5;
        fboVar2.a = f2 * f6;
        fboVar.b = f6 * f3;
        fboVar2.b = f5 * f;
        return this;
    }
}
