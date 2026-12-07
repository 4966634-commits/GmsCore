package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.BufferUtils;
import com.oplus.aiunit.vision.bia;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.dtn;
import com.oplus.aiunit.vision.jab;
import com.oplus.aiunit.vision.qp7;
import com.oplus.aiunit.vision.wv7;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes9.dex */
public class Body {
    public long a;
    public final float[] b = new float[4];
    public final ByteBuffer c;
    public final long d;
    public final World e;
    public bn0<Fixture> f;
    public bn0<bia> g;
    public Object h;
    public final dtn i;
    public final Vector2 j;
    public final Vector2 k;
    public final Vector2 l;
    public final Vector2 m;
    public final jab n;
    public final Vector2 o;
    public final Vector2 p;
    public final Vector2 q;
    public final Vector2 r;
    public final Vector2 s;
    public final Vector2 t;

    public Body(World world, long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(8).order(ByteOrder.nativeOrder());
        this.c = byteBufferOrder;
        this.d = BufferUtils.c(byteBufferOrder);
        this.f = new bn0<>(2);
        this.g = new bn0<>(2);
        this.i = new dtn();
        this.j = new Vector2();
        this.k = new Vector2();
        this.l = new Vector2();
        this.m = new Vector2();
        this.n = new jab();
        this.o = new Vector2();
        this.p = new Vector2();
        this.q = new Vector2();
        this.r = new Vector2();
        this.s = new Vector2();
        this.t = new Vector2();
        this.e = world;
        this.a = j;
    }

    private native long jniCreateFixture(long j, long j2, float f);

    private native long jniCreateFixture(long j, long j2, float f, float f2, float f3, boolean z, short s, short s2, short s3);

    private native float jniGetAngle(long j);

    private native void jniGetLinearVelocity(long j, long j2);

    private native void jniGetPosition(long j, long j2);

    private native boolean jniIsAwake(long j);

    private native void jniSetAngularVelocity(long j, float f);

    private native void jniSetAwake(long j, boolean z);

    public Fixture a(Shape shape, float f) {
        long jJniCreateFixture = jniCreateFixture(this.a, shape.i, f);
        Fixture fixtureE = this.e.j.e();
        fixtureE.c(this, jJniCreateFixture);
        this.e.m.f(fixtureE.b, fixtureE);
        this.f.a(fixtureE);
        return fixtureE;
    }

    public Fixture b(wv7 wv7Var) {
        long j = this.a;
        long j2 = wv7Var.a.i;
        float f = wv7Var.b;
        float f2 = wv7Var.c;
        float f3 = wv7Var.d;
        boolean z = wv7Var.e;
        qp7 qp7Var = wv7Var.f;
        long jJniCreateFixture = jniCreateFixture(j, j2, f, f2, f3, z, qp7Var.a, qp7Var.b, qp7Var.c);
        Fixture fixtureE = this.e.j.e();
        fixtureE.c(this, jJniCreateFixture);
        this.e.m.f(fixtureE.b, fixtureE);
        this.f.a(fixtureE);
        return fixtureE;
    }

    public float c() {
        return jniGetAngle(this.a);
    }

    public bn0<Fixture> d() {
        return this.f;
    }

    public bn0<bia> e() {
        return this.g;
    }

    public Vector2 f() {
        jniGetLinearVelocity(this.a, this.d);
        this.m.x = this.c.getFloat(0);
        this.m.y = this.c.getFloat(4);
        return this.m;
    }

    public Vector2 g() {
        jniGetPosition(this.a, this.d);
        this.j.x = this.c.getFloat(0);
        this.j.y = this.c.getFloat(4);
        return this.j;
    }

    public Object h() {
        return this.h;
    }

    public boolean i() {
        return jniIsAwake(this.a);
    }

    public void j(long j) {
        this.a = j;
        this.h = null;
        int i = 0;
        while (true) {
            bn0<Fixture> bn0Var = this.f;
            if (i >= bn0Var.j) {
                bn0Var.clear();
                this.g.clear();
                return;
            } else {
                this.e.j.b(bn0Var.get(i));
                i++;
            }
        }
    }

    public void k(float f) {
        jniSetAngularVelocity(this.a, f);
    }

    public void l(boolean z) {
        jniSetAwake(this.a, z);
    }

    public void m(Object obj) {
        this.h = obj;
    }
}
