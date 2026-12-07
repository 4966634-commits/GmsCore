package com.badlogic.gdx.physics.box2d;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.ff3;

/* loaded from: classes9.dex */
public class a implements dc6 {
    public static final Vector2[] A = new Vector2[1000];
    public static final Vector2 B = new Vector2();
    public static final Vector2 C = new Vector2();
    public static final bn0<Body> D = new bn0<>();
    public static final bn0<Joint> E = new bn0<>();
    public static Vector2 F = new Vector2();
    public static Vector2 G = new Vector2();
    public ShapeRenderer i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public final ff3 p;
    public final ff3 q;
    public final ff3 r;
    public final ff3 s;
    public final ff3 t;
    public final ff3 u;
    public final ff3 v;
    public final ff3 w;
    public final Vector2 x;
    public final Vector2 y;
    public final Vector2 z;

    public a() {
        this(true, true, false, true, false, true);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        this.i.dispose();
    }

    public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.p = new ff3(0.5f, 0.5f, 0.3f, 1.0f);
        this.q = new ff3(0.5f, 0.9f, 0.5f, 1.0f);
        this.r = new ff3(0.5f, 0.5f, 0.9f, 1.0f);
        this.s = new ff3(0.6f, 0.6f, 0.6f, 1.0f);
        this.t = new ff3(0.9f, 0.7f, 0.7f, 1.0f);
        this.u = new ff3(0.5f, 0.8f, 0.8f, 1.0f);
        this.v = new ff3(1.0f, 0.0f, 1.0f, 1.0f);
        this.w = new ff3(1.0f, 0.0f, 0.0f, 1.0f);
        this.x = new Vector2();
        this.y = new Vector2();
        this.z = new Vector2();
        this.i = new ShapeRenderer();
        int i = 0;
        while (true) {
            Vector2[] vector2Arr = A;
            if (i >= vector2Arr.length) {
                this.j = z;
                this.k = z2;
                this.l = z3;
                this.m = z4;
                this.n = z5;
                this.o = z6;
                return;
            }
            vector2Arr[i] = new Vector2();
            i++;
        }
    }
}
