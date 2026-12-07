package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;

/* loaded from: classes9.dex */
public class q4c {
    public static final BoundingBox i = new BoundingBox();
    public String a;
    public int b;
    public int c;
    public int d;
    public Mesh e;
    public final Vector3 f = new Vector3();
    public final Vector3 g = new Vector3();
    public float h = -1.0f;

    public boolean a(q4c q4cVar) {
        if (q4cVar != this) {
            return q4cVar != null && q4cVar.e == this.e && q4cVar.b == this.b && q4cVar.c == this.c && q4cVar.d == this.d;
        }
        return true;
    }

    public void b() {
        Mesh mesh = this.e;
        BoundingBox boundingBox = i;
        mesh.n(boundingBox, this.c, this.d);
        boundingBox.getCenter(this.f);
        boundingBox.getDimensions(this.g).m4770scl(0.5f);
        this.h = this.g.len();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof q4c) {
            return a((q4c) obj);
        }
        return false;
    }
}
