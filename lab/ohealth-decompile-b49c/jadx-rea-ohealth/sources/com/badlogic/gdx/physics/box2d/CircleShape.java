package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes9.dex */
public class CircleShape extends Shape {
    public final float[] j = new float[2];
    public final Vector2 k = new Vector2();

    public CircleShape() {
        this.i = newCircleShape();
    }

    private native long newCircleShape();
}
