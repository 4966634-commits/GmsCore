package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes9.dex */
public class BodyDef {
    public BodyType a = BodyType.StaticBody;
    public final Vector2 b = new Vector2();
    public float c = 0.0f;
    public final Vector2 d = new Vector2();
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public boolean h = true;
    public boolean i = true;
    public boolean j = false;
    public boolean k = false;
    public boolean l = true;
    public float m = 1.0f;

    public enum BodyType {
        StaticBody(0),
        KinematicBody(1),
        DynamicBody(2);

        private int value;

        BodyType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }
}
