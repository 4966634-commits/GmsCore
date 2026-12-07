package com.badlogic.gdx.physics.box2d;

/* loaded from: classes9.dex */
public class ContactImpulse {
    public final World a;
    public long b;
    public float[] c = new float[2];
    public final float[] d = new float[2];
    public final float[] e = new float[2];

    public ContactImpulse(World world, long j) {
        this.a = world;
        this.b = j;
    }
}
