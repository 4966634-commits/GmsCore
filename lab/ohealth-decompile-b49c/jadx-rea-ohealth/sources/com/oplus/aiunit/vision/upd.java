package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes9.dex */
public class upd extends lr2 {
    public float o = 1.0f;
    public final Vector3 p = new Vector3();

    public upd() {
        this.h = 0.0f;
    }

    @Override // com.oplus.aiunit.vision.lr2
    public void a() {
        b(true);
    }

    public void b(boolean z) {
        Matrix4 matrix4 = this.d;
        float f = this.o;
        float f2 = this.j;
        float f3 = this.k;
        matrix4.setToOrtho(((-f2) * f) / 2.0f, (f2 / 2.0f) * f, (-(f3 / 2.0f)) * f, (f * f3) / 2.0f, this.h, this.i);
        this.e.setToLookAt(this.b, this.c);
        Matrix4 matrix42 = this.e;
        Vector3 vector3 = this.a;
        matrix42.translate(-vector3.x, -vector3.y, -vector3.z);
        this.f.set(this.d);
        Matrix4.mul(this.f.val, this.e.val);
        if (z) {
            this.g.set(this.f);
            Matrix4.inv(this.g.val);
            this.l.a(this.g);
        }
    }
}
