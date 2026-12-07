package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.f;
import com.badlogic.gdx.utils.m;
import com.oplus.aiunit.vision.bia;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.gre;
import com.oplus.aiunit.vision.qp7;
import com.oplus.aiunit.vision.z14;

/* loaded from: classes9.dex */
public final class World implements dc6 {
    public final long k;
    public boolean p;
    public final bn0<Contact> t;
    public final bn0<Contact> u;
    public final Contact v;
    public final Manifold w;
    public final ContactImpulse x;
    public Vector2 y;
    public Vector2 z;
    public final gre<Body> i = new a(100, 200);
    public final gre<Fixture> j = new b(100, 200);
    public final f<Body> l = new f<>(100);
    public final f<Fixture> m = new f<>(100);
    public final f<Joint> n = new f<>(100);
    public z14 o = null;
    public final float[] q = new float[2];
    public final Vector2 r = new Vector2();
    public long[] s = new long[200];

    public class a extends gre<Body> {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // com.oplus.aiunit.vision.gre
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Body d() {
            return new Body(World.this, 0L);
        }
    }

    public class b extends gre<Fixture> {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // com.oplus.aiunit.vision.gre
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Fixture d() {
            return new Fixture(null, 0L);
        }
    }

    static {
        new m().e("gdx-box2d");
    }

    public World(Vector2 vector2, boolean z) {
        bn0<Contact> bn0Var = new bn0<>();
        this.t = bn0Var;
        bn0<Contact> bn0Var2 = new bn0<>();
        this.u = bn0Var2;
        this.v = new Contact(this, 0L);
        this.w = new Manifold(0L);
        this.x = new ContactImpulse(this, 0L);
        this.y = new Vector2();
        this.z = new Vector2();
        this.k = newWorld(vector2.x, vector2.y, z);
        bn0Var.e(this.s.length);
        bn0Var2.e(this.s.length);
        for (int i = 0; i < this.s.length; i++) {
            this.u.a(new Contact(this, 0L));
        }
    }

    private void beginContact(long j) {
        z14 z14Var = this.o;
        if (z14Var != null) {
            Contact contact = this.v;
            contact.a = j;
            z14Var.d(contact);
        }
    }

    private boolean contactFilter(long j, long j2) {
        qp7 qp7VarB = this.m.b(j).b();
        qp7 qp7VarB2 = this.m.b(j2).b();
        short s = qp7VarB.c;
        if (s == qp7VarB2.c && s != 0) {
            return s > 0;
        }
        if ((qp7VarB.b & qp7VarB2.a) != 0) {
            if ((qp7VarB2.b & qp7VarB.a) != 0) {
                return true;
            }
        }
        return false;
    }

    private void endContact(long j) {
        z14 z14Var = this.o;
        if (z14Var != null) {
            Contact contact = this.v;
            contact.a = j;
            z14Var.b(contact);
        }
    }

    private boolean getUseDefaultContactFilter() {
        return this.p;
    }

    private native long jniCreateBody(long j, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f9);

    private native void jniDestroyBody(long j, long j2);

    private native void jniDispose(long j);

    private native void jniGetGravity(long j, float[] fArr);

    private native void jniSetGravity(long j, float f, float f2);

    private native void jniStep(long j, float f, int i, int i2);

    private native long newWorld(float f, float f2, boolean z);

    private void postSolve(long j, long j2) {
        z14 z14Var = this.o;
        if (z14Var != null) {
            Contact contact = this.v;
            contact.a = j;
            ContactImpulse contactImpulse = this.x;
            contactImpulse.b = j2;
            z14Var.c(contact, contactImpulse);
        }
    }

    private void preSolve(long j, long j2) {
        z14 z14Var = this.o;
        if (z14Var != null) {
            Contact contact = this.v;
            contact.a = j;
            Manifold manifold = this.w;
            manifold.a = j2;
            z14Var.a(contact, manifold);
        }
    }

    private boolean reportFixture(long j) {
        return false;
    }

    private float reportRayFixture(long j, float f, float f2, float f3, float f4, float f5) {
        return 0.0f;
    }

    public Body b(BodyDef bodyDef) {
        long j = this.k;
        int value = bodyDef.a.getValue();
        Vector2 vector2 = bodyDef.b;
        float f = vector2.x;
        float f2 = vector2.y;
        float f3 = bodyDef.c;
        Vector2 vector22 = bodyDef.d;
        long jJniCreateBody = jniCreateBody(j, value, f, f2, f3, vector22.x, vector22.y, bodyDef.e, bodyDef.f, bodyDef.g, bodyDef.h, bodyDef.i, bodyDef.j, bodyDef.k, bodyDef.l, bodyDef.m);
        Body bodyE = this.i.e();
        bodyE.j(jJniCreateBody);
        this.l.f(bodyE.a, bodyE);
        return bodyE;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        jniDispose(this.k);
    }

    public void h(Body body) {
        bn0<bia> bn0VarE = body.e();
        while (bn0VarE.j > 0) {
            body.e().get(0).getClass();
            m(null);
        }
        jniDestroyBody(this.k, body.a);
        body.m(null);
        this.l.h(body.a);
        bn0<Fixture> bn0VarD = body.d();
        while (bn0VarD.j > 0) {
            Fixture fixtureI = bn0VarD.i(0);
            fixtureI.g(null);
            this.m.h(fixtureI.b);
            this.j.b(fixtureI);
        }
        this.i.b(body);
    }

    public void m(Joint joint) {
        throw null;
    }

    public Vector2 n() {
        jniGetGravity(this.k, this.q);
        Vector2 vector2 = this.r;
        float[] fArr = this.q;
        vector2.x = fArr[0];
        vector2.y = fArr[1];
        return vector2;
    }

    public void o(z14 z14Var) {
        this.o = z14Var;
    }

    public void p(Vector2 vector2) {
        jniSetGravity(this.k, vector2.x, vector2.y);
    }

    public void q(float f, int i, int i2) {
        jniStep(this.k, f, i, i2);
    }
}
