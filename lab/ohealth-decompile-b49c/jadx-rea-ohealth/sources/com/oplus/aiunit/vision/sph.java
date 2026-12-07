package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Vector2;

/* loaded from: classes9.dex */
public abstract class sph {
    public static final Vector2 a = new Vector2();
    public static final sph b = new a();
    public static final sph c = new b();
    public static final sph d = new c();
    public static final sph e = new d();
    public static final sph f = new e();
    public static final sph g = new f();
    public static final sph h = new g();
    public static final sph i = new h();
    public static final sph j = new i();

    public class a extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            float f5 = f4 / f3 > f2 / f ? f3 / f : f4 / f2;
            Vector2 vector2 = sph.a;
            vector2.x = f * f5;
            vector2.y = f2 * f5;
            return vector2;
        }
    }

    public class b extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            float f5 = f4 / f3 > f2 / f ? f3 / f : f4 / f2;
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            Vector2 vector2 = sph.a;
            vector2.x = f * f5;
            vector2.y = f2 * f5;
            return vector2;
        }
    }

    public class c extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            float f5 = f4 / f3 < f2 / f ? f3 / f : f4 / f2;
            Vector2 vector2 = sph.a;
            vector2.x = f * f5;
            vector2.y = f2 * f5;
            return vector2;
        }
    }

    public class d extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            float f5 = f3 / f;
            Vector2 vector2 = sph.a;
            vector2.x = f * f5;
            vector2.y = f2 * f5;
            return vector2;
        }
    }

    public class e extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            float f5 = f4 / f2;
            Vector2 vector2 = sph.a;
            vector2.x = f * f5;
            vector2.y = f2 * f5;
            return vector2;
        }
    }

    public class f extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            Vector2 vector2 = sph.a;
            vector2.x = f3;
            vector2.y = f4;
            return vector2;
        }
    }

    public class g extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            Vector2 vector2 = sph.a;
            vector2.x = f3;
            vector2.y = f2;
            return vector2;
        }
    }

    public class h extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            Vector2 vector2 = sph.a;
            vector2.x = f;
            vector2.y = f4;
            return vector2;
        }
    }

    public class i extends sph {
        @Override // com.oplus.aiunit.vision.sph
        public Vector2 a(float f, float f2, float f3, float f4) {
            Vector2 vector2 = sph.a;
            vector2.x = f;
            vector2.y = f2;
            return vector2;
        }
    }

    public abstract Vector2 a(float f2, float f3, float f4, float f5);
}
