package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.math.Vector2;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes9.dex */
public class Manifold {
    public long a;
    public final a[] b = {new a(), new a()};
    public final Vector2 c = new Vector2();
    public final Vector2 d = new Vector2();
    public final int[] e = new int[2];
    public final float[] f = new float[4];

    public enum ManifoldType {
        Circle,
        FaceA,
        FaceB
    }

    public class a {
        public float b;
        public float c;
        public final Vector2 a = new Vector2();
        public int d = 0;

        public a() {
        }

        public String toString() {
            return "id: " + this.d + Consistents.SPLIT_DOS + this.a + Consistents.SPLIT_DOS + this.b + Consistents.SPLIT_DOS + this.c;
        }
    }

    public Manifold(long j) {
        this.a = j;
    }
}
