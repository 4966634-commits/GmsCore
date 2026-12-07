package com.badlogic.gdx.math.collision;

import com.badlogic.gdx.math.Vector3;
import com.oplus.aiunit.vision.g3d;
import java.io.Serializable;

/* loaded from: classes9.dex */
public class Sphere implements Serializable {
    private static final float PI_4_3 = 4.1887903f;
    private static final long serialVersionUID = -6487336868908521596L;
    public final Vector3 center;
    public float radius;

    public Sphere(Vector3 vector3, float f) {
        this.center = new Vector3(vector3);
        this.radius = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Sphere sphere = (Sphere) obj;
            if (this.radius == sphere.radius && this.center.equals(sphere.center)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.center.hashCode() + 71) * 71) + g3d.b(this.radius);
    }

    public boolean overlaps(Sphere sphere) {
        float fDst2 = this.center.dst2(sphere.center);
        float f = this.radius;
        float f2 = sphere.radius;
        return fDst2 < (f + f2) * (f + f2);
    }

    public float surfaceArea() {
        float f = this.radius;
        return 12.566371f * f * f;
    }

    public float volume() {
        float f = this.radius;
        return PI_4_3 * f * f * f;
    }
}
