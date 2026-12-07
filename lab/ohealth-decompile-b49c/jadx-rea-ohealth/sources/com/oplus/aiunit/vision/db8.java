package com.oplus.aiunit.vision;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.a;
import com.oplus.aiunit.vision.bn0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class db8<T extends com.badlogic.gdx.graphics.a> implements dc6 {
    public static int p;
    public int j;
    public int k;
    public int l;
    public int m;
    public static final Map<Application, bn0<db8>> o = new HashMap();
    public static boolean q = false;
    public bn0<T> i = new bn0<>();
    public final gda n = new gda();

    public static void m(Application application) {
        o.remove(application);
    }

    public static String o() {
        return p(new StringBuilder()).toString();
    }

    public static StringBuilder p(StringBuilder sb) {
        sb.append("Managed buffers/app: { ");
        Iterator<Application> it = o.keySet().iterator();
        while (it.hasNext()) {
            sb.append(o.get(it.next()).j);
            sb.append(" ");
        }
        sb.append("}");
        return sb;
    }

    public static void q(Application application) {
        bn0<db8> bn0Var;
        if (ec8.h == null || (bn0Var = o.get(application)) == null) {
            return;
        }
        for (int i = 0; i < bn0Var.j; i++) {
            bn0Var.get(i).b();
        }
    }

    public void b() {
        bb8 bb8Var = ec8.h;
        h();
        if (!q) {
            q = true;
            if (ec8.a.getType() == Application.ApplicationType.iOS) {
                IntBuffer intBufferAsIntBuffer = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
                bb8Var.H(36006, intBufferAsIntBuffer);
                p = intBufferAsIntBuffer.get(0);
            } else {
                p = 0;
            }
        }
        int iC0 = bb8Var.c0();
        this.j = iC0;
        bb8Var.f(36160, iC0);
        throw null;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        bb8 bb8Var = ec8.h;
        bn0.b<T> it = this.i.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
        bb8Var.r(this.m);
        bb8Var.r(this.k);
        bb8Var.r(this.l);
        bb8Var.u(this.j);
        Map<Application, bn0<db8>> map = o;
        if (map.get(ec8.a) != null) {
            map.get(ec8.a).j(this, true);
        }
    }

    public final void h() {
        throw null;
    }

    public abstract void n(T t);
}
