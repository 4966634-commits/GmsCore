package com.badlogic.gdx.physics.box2d;

import com.oplus.aiunit.vision.cwp;

/* loaded from: classes9.dex */
public class Contact {
    public long a;
    public World b;
    public final cwp c = new cwp();
    public final float[] d = new float[8];

    public Contact(World world, long j) {
        this.a = j;
        this.b = world;
    }

    private native long jniGetFixtureA(long j);

    private native long jniGetFixtureB(long j);

    public Fixture a() {
        return this.b.m.b(jniGetFixtureA(this.a));
    }

    public Fixture b() {
        return this.b.m.b(jniGetFixtureB(this.a));
    }
}
