package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ro0;
import com.oplus.aiunit.vision.to0;
import com.oplus.aiunit.vision.vc4;
import com.oplus.aiunit.vision.wc4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class Cubemap extends com.badlogic.gdx.graphics.a {
    public static to0 r;
    public static final Map<Application, bn0<Cubemap>> s = new HashMap();
    public vc4 q;

    public enum CubemapSide {
        PositiveX(0, 34069, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f, 0.0f),
        NegativeX(1, 34070, 0.0f, -1.0f, 0.0f, -1.0f, 0.0f, 0.0f),
        PositiveY(2, 34071, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f),
        NegativeY(3, 34072, 0.0f, 0.0f, -1.0f, 0.0f, -1.0f, 0.0f),
        PositiveZ(4, 34073, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f),
        NegativeZ(5, 34074, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, -1.0f);

        public final Vector3 direction;
        public final int glEnum;
        public final int index;
        public final Vector3 up;

        CubemapSide(int i, int i2, float f, float f2, float f3, float f4, float f5, float f6) {
            this.index = i;
            this.glEnum = i2;
            this.up = new Vector3(f, f2, f3);
            this.direction = new Vector3(f4, f5, f6);
        }

        public Vector3 getDirection(Vector3 vector3) {
            return vector3.set(this.direction);
        }

        public int getGLEnum() {
            return this.glEnum;
        }

        public Vector3 getUp(Vector3 vector3) {
            return vector3.set(this.up);
        }
    }

    public class a implements ro0.a {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.oplus.aiunit.vision.ro0.a
        public void a(to0 to0Var, String str, Class cls) {
            to0Var.H(str, this.a);
        }
    }

    public Cubemap(vc4 vc4Var) {
        super(34067);
        this.q = vc4Var;
        E(vc4Var);
        if (vc4Var.b()) {
            y(ec8.a, this);
        }
    }

    public static String B() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed cubemap/app: { ");
        Iterator<Application> it = s.keySet().iterator();
        while (it.hasNext()) {
            sb.append(s.get(it.next()).j);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void C(Application application) {
        bn0<Cubemap> bn0Var = s.get(application);
        if (bn0Var == null) {
            return;
        }
        to0 to0Var = r;
        if (to0Var == null) {
            for (int i = 0; i < bn0Var.j; i++) {
                bn0Var.get(i).F();
            }
            return;
        }
        to0Var.n();
        bn0<? extends Cubemap> bn0Var2 = new bn0<>(bn0Var);
        bn0.b<? extends Cubemap> it = bn0Var2.iterator();
        while (it.hasNext()) {
            Cubemap next = it.next();
            String strS = r.s(next);
            if (strS == null) {
                next.F();
            } else {
                int iW = r.w(strS);
                r.H(strS, 0);
                next.j = 0;
                wc4.b bVar = new wc4.b();
                bVar.d = next.A();
                bVar.e = next.n();
                bVar.f = next.h();
                bVar.g = next.p();
                bVar.h = next.q();
                bVar.c = next;
                bVar.a = new a(iW);
                r.J(strS);
                next.j = ec8.g.b();
                r.D(strS, Cubemap.class, bVar);
            }
        }
        bn0Var.clear();
        bn0Var.b(bn0Var2);
    }

    public static void y(Application application, Cubemap cubemap) {
        Map<Application, bn0<Cubemap>> map = s;
        bn0<Cubemap> bn0Var = map.get(application);
        if (bn0Var == null) {
            bn0Var = new bn0<>();
        }
        bn0Var.a(cubemap);
        map.put(application, bn0Var);
    }

    public static void z(Application application) {
        s.remove(application);
    }

    public vc4 A() {
        return this.q;
    }

    public boolean D() {
        return this.q.b();
    }

    public void E(vc4 vc4Var) {
        if (!vc4Var.a()) {
            vc4Var.prepare();
        }
        bind();
        u(this.k, this.l, true);
        v(this.m, this.n, true);
        t(this.o, true);
        vc4Var.e();
        ec8.g.Y(this.i, 0);
    }

    public void F() {
        if (!D()) {
            throw new GdxRuntimeException("Tried to reload an unmanaged Cubemap");
        }
        this.j = ec8.g.b();
        E(this.q);
    }

    @Override // com.badlogic.gdx.graphics.a, com.oplus.aiunit.vision.dc6
    public void dispose() {
        if (this.j == 0) {
            return;
        }
        b();
        if (this.q.b()) {
            Map<Application, bn0<Cubemap>> map = s;
            if (map.get(ec8.a) != null) {
                map.get(ec8.a).j(this, true);
            }
        }
    }
}
