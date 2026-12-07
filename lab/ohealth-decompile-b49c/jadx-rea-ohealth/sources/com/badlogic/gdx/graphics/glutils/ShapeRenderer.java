package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.oplus.aiunit.vision.a5a;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ff3;
import com.oplus.aiunit.vision.m8i;
import com.oplus.aiunit.vision.z4a;

/* loaded from: classes9.dex */
public class ShapeRenderer implements dc6 {
    public final a5a i;
    public boolean j;
    public final Matrix4 k;
    public final Matrix4 l;
    public final Matrix4 m;
    public final Vector2 n;
    public final ff3 o;
    public float p;

    public enum ShapeType {
        Point(0),
        Line(1),
        Filled(4);

        private final int glType;

        ShapeType(int i) {
            this.glType = i;
        }

        public int getGlType() {
            return this.glType;
        }
    }

    public ShapeRenderer() {
        this(5000);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        this.i.dispose();
    }

    public ShapeRenderer(int i) {
        this(i, null);
    }

    public ShapeRenderer(int i, m8i m8iVar) {
        this.j = false;
        Matrix4 matrix4 = new Matrix4();
        this.k = matrix4;
        this.l = new Matrix4();
        this.m = new Matrix4();
        this.n = new Vector2();
        this.o = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
        this.p = 0.75f;
        if (m8iVar == null) {
            this.i = new z4a(i, false, true, 0);
        } else {
            this.i = new z4a(i, false, true, 0, m8iVar);
        }
        matrix4.setToOrtho2D(0.0f, 0.0f, ec8.b.getWidth(), ec8.b.getHeight());
        this.j = true;
    }
}
