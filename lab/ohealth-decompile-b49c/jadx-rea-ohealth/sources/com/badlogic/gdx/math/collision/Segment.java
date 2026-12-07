package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import java.io.Serializable;

/* loaded from: classes9.dex */
public class Segment implements Serializable {
    private static final long serialVersionUID = 2739667069736519602L;
    public final Vector3 a;
    public final Vector3 b;

    public Segment(Vector3 vector3, Vector3 vector32) {
        Vector3 vector33 = new Vector3();
        this.a = vector33;
        Vector3 vector34 = new Vector3();
        this.b = vector34;
        vector33.set(vector3);
        vector34.set(vector32);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Segment segment = (Segment) obj;
            if (this.a.equals(segment.a) && this.b.equals(segment.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() + 71) * 71) + this.b.hashCode();
    }

    public float len() {
        return this.a.dst(this.b);
    }

    public float len2() {
        return this.a.dst2(this.b);
    }

    public Segment(float f, float f2, float f3, float f4, float f5, float f6) {
        Vector3 vector3 = new Vector3();
        this.a = vector3;
        Vector3 vector32 = new Vector3();
        this.b = vector32;
        vector3.set(f, f2, f3);
        vector32.set(f4, f5, f6);
    }
}
