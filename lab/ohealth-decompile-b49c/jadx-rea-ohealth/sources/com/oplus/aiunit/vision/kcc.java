package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMaterial;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.i;
import com.oplus.aiunit.vision.bn0;
import java.nio.ShortBuffer;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class kcc implements dc6 {
    public final bn0<qab> i = new bn0<>();
    public final bn0<cuc> j = new bn0<>();
    public final bn0<se0> k = new bn0<>();
    public final bn0<Mesh> l = new bn0<>();
    public final bn0<q4c> m = new bn0<>();
    public final bn0<dc6> n = new bn0<>();
    public com.badlogic.gdx.utils.i<lvc, com.badlogic.gdx.utils.a<String, Matrix4>> o = new com.badlogic.gdx.utils.i<>();

    public kcc() {
    }

    public static /* synthetic */ Matrix4[] b(int i) {
        return new Matrix4[i];
    }

    public static /* synthetic */ cuc[] h(int i) {
        return new cuc[i];
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        bn0.b<dc6> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
    }

    public void m() {
        int i = this.j.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.j.get(i2).d(true);
        }
        for (int i3 = 0; i3 < i; i3++) {
            this.j.get(i3).b(true);
        }
    }

    public qab n(ModelMaterial modelMaterial, d9n d9nVar) {
        Texture textureA;
        qab qabVar = new qab();
        qabVar.l = modelMaterial.a;
        if (modelMaterial.b != null) {
            qabVar.l(new gf3(gf3.o, modelMaterial.b));
        }
        if (modelMaterial.c != null) {
            qabVar.l(new gf3(gf3.m, modelMaterial.c));
        }
        if (modelMaterial.d != null) {
            qabVar.l(new gf3(gf3.n, modelMaterial.d));
        }
        if (modelMaterial.e != null) {
            qabVar.l(new gf3(gf3.p, modelMaterial.e));
        }
        if (modelMaterial.f != null) {
            qabVar.l(new gf3(gf3.q, modelMaterial.f));
        }
        if (modelMaterial.g > 0.0f) {
            qabVar.l(new qy7(qy7.m, modelMaterial.g));
        }
        if (modelMaterial.h != 1.0f) {
            qabVar.l(new do1(770, 771, modelMaterial.h));
        }
        com.badlogic.gdx.utils.i iVar = new com.badlogic.gdx.utils.i();
        bn0<bdc> bn0Var = modelMaterial.i;
        if (bn0Var != null) {
            bn0.b<bdc> it = bn0Var.iterator();
            while (it.hasNext()) {
                bdc next = it.next();
                if (iVar.b(next.b)) {
                    textureA = (Texture) iVar.d(next.b);
                } else {
                    textureA = d9nVar.a(next.b);
                    iVar.j(next.b, textureA);
                    this.n.a(textureA);
                }
                b9n b9nVar = new b9n(textureA);
                b9nVar.j = textureA.n();
                b9nVar.k = textureA.h();
                b9nVar.l = textureA.p();
                b9nVar.m = textureA.q();
                Vector2 vector2 = next.c;
                float f = vector2 == null ? 0.0f : vector2.x;
                float f2 = vector2 == null ? 0.0f : vector2.y;
                Vector2 vector22 = next.d;
                float f3 = vector22 == null ? 1.0f : vector22.x;
                float f4 = vector22 == null ? 1.0f : vector22.y;
                int i = next.e;
                if (i == 2) {
                    qabVar.l(new z8n(z8n.r, b9nVar, f, f2, f3, f4));
                } else if (i == 3) {
                    qabVar.l(new z8n(z8n.w, b9nVar, f, f2, f3, f4));
                } else if (i == 4) {
                    qabVar.l(new z8n(z8n.v, b9nVar, f, f2, f3, f4));
                } else if (i == 5) {
                    qabVar.l(new z8n(z8n.s, b9nVar, f, f2, f3, f4));
                } else if (i == 7) {
                    qabVar.l(new z8n(z8n.u, b9nVar, f, f2, f3, f4));
                } else if (i == 8) {
                    qabVar.l(new z8n(z8n.t, b9nVar, f, f2, f3, f4));
                } else if (i == 10) {
                    qabVar.l(new z8n(z8n.x, b9nVar, f, f2, f3, f4));
                }
            }
        }
        return qabVar;
    }

    public void o(ucc uccVar) {
        int length = 0;
        for (vcc vccVar : uccVar.d) {
            length += vccVar.b.length;
        }
        boolean z = length > 0;
        dco dcoVar = new dco(uccVar.b);
        int length2 = uccVar.c.length / (dcoVar.j / 4);
        Mesh mesh = new Mesh(true, length2, length, dcoVar);
        this.l.a(mesh);
        this.n.a(mesh);
        BufferUtils.a(uccVar.c, mesh.w(true), uccVar.c.length, 0);
        ShortBuffer shortBufferS = mesh.s(true);
        shortBufferS.clear();
        int i = 0;
        for (vcc vccVar2 : uccVar.d) {
            q4c q4cVar = new q4c();
            q4cVar.a = vccVar2.a;
            q4cVar.b = vccVar2.c;
            q4cVar.c = i;
            q4cVar.d = z ? vccVar2.b.length : length2;
            q4cVar.e = mesh;
            if (z) {
                shortBufferS.put(vccVar2.b);
            }
            i += q4cVar.d;
            this.m.a(q4cVar);
        }
        shortBufferS.position(0);
        bn0.b<q4c> it = this.m.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public Iterable<dc6> p() {
        return this.n;
    }

    public cuc q(String str) {
        return r(str, true);
    }

    public cuc r(String str, boolean z) {
        return s(str, z, false);
    }

    public cuc s(String str, boolean z, boolean z2) {
        return cuc.f(this.j, str, z, z2);
    }

    public void t(occ occVar, d9n d9nVar) {
        w(occVar.c);
        v(occVar.d, d9nVar);
        y(occVar.e);
        u(occVar.f);
        m();
    }

    public void u(Iterable<lcc> iterable) {
        bn0<gvc<Quaternion>> bn0Var;
        bn0<gvc<Vector3>> bn0Var2;
        for (lcc lccVar : iterable) {
            se0 se0Var = new se0();
            se0Var.a = lccVar.a;
            bn0.b<xcc> it = lccVar.b.iterator();
            while (it.hasNext()) {
                xcc next = it.next();
                cuc cucVarQ = q(next.a);
                if (cucVarQ != null) {
                    guc gucVar = new guc();
                    gucVar.a = cucVarQ;
                    if (next.b != null) {
                        bn0<gvc<Vector3>> bn0Var3 = new bn0<>();
                        gucVar.b = bn0Var3;
                        bn0Var3.e(next.b.j);
                        bn0.b<ycc<Vector3>> it2 = next.b.iterator();
                        while (it2.hasNext()) {
                            ycc<Vector3> next2 = it2.next();
                            float f = next2.a;
                            if (f > se0Var.b) {
                                se0Var.b = f;
                            }
                            bn0<gvc<Vector3>> bn0Var4 = gucVar.b;
                            Vector3 vector3 = next2.b;
                            bn0Var4.a(new gvc<>(f, new Vector3(vector3 == null ? cucVarQ.d : vector3)));
                        }
                    }
                    if (next.c != null) {
                        bn0<gvc<Quaternion>> bn0Var5 = new bn0<>();
                        gucVar.c = bn0Var5;
                        bn0Var5.e(next.c.j);
                        bn0.b<ycc<Quaternion>> it3 = next.c.iterator();
                        while (it3.hasNext()) {
                            ycc<Quaternion> next3 = it3.next();
                            float f2 = next3.a;
                            if (f2 > se0Var.b) {
                                se0Var.b = f2;
                            }
                            bn0<gvc<Quaternion>> bn0Var6 = gucVar.c;
                            Quaternion quaternion = next3.b;
                            bn0Var6.a(new gvc<>(f2, new Quaternion(quaternion == null ? cucVarQ.e : quaternion)));
                        }
                    }
                    if (next.d != null) {
                        bn0<gvc<Vector3>> bn0Var7 = new bn0<>();
                        gucVar.d = bn0Var7;
                        bn0Var7.e(next.d.j);
                        bn0.b<ycc<Vector3>> it4 = next.d.iterator();
                        while (it4.hasNext()) {
                            ycc<Vector3> next4 = it4.next();
                            float f3 = next4.a;
                            if (f3 > se0Var.b) {
                                se0Var.b = f3;
                            }
                            bn0<gvc<Vector3>> bn0Var8 = gucVar.d;
                            Vector3 vector32 = next4.b;
                            bn0Var8.a(new gvc<>(f3, new Vector3(vector32 == null ? cucVarQ.f : vector32)));
                        }
                    }
                    bn0<gvc<Vector3>> bn0Var9 = gucVar.b;
                    if ((bn0Var9 != null && bn0Var9.j > 0) || (((bn0Var = gucVar.c) != null && bn0Var.j > 0) || ((bn0Var2 = gucVar.d) != null && bn0Var2.j > 0))) {
                        se0Var.c.a(gucVar);
                    }
                }
            }
            if (se0Var.c.j > 0) {
                this.k.a(se0Var);
            }
        }
    }

    public void v(Iterable<ModelMaterial> iterable, d9n d9nVar) {
        Iterator<ModelMaterial> it = iterable.iterator();
        while (it.hasNext()) {
            this.i.a(n(it.next(), d9nVar));
        }
    }

    public void w(Iterable<ucc> iterable) {
        Iterator<ucc> it = iterable.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
    }

    public cuc x(wcc wccVar) {
        q4c next;
        cuc cucVar = new cuc();
        cucVar.a = wccVar.a;
        Vector3 vector3 = wccVar.b;
        if (vector3 != null) {
            cucVar.d.set(vector3);
        }
        Quaternion quaternion = wccVar.c;
        if (quaternion != null) {
            cucVar.e.set(quaternion);
        }
        Vector3 vector32 = wccVar.d;
        if (vector32 != null) {
            cucVar.f.set(vector32);
        }
        zcc[] zccVarArr = wccVar.f;
        if (zccVarArr != null) {
            for (zcc zccVar : zccVarArr) {
                qab qabVar = null;
                if (zccVar.b != null) {
                    bn0.b<q4c> it = this.m.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (zccVar.b.equals(next.a)) {
                            break;
                        }
                    }
                    next = null;
                } else {
                    next = null;
                }
                if (zccVar.a != null) {
                    bn0.b<qab> it2 = this.i.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        qab next2 = it2.next();
                        if (zccVar.a.equals(next2.l)) {
                            qabVar = next2;
                            break;
                        }
                    }
                }
                if (next == null || qabVar == null) {
                    throw new GdxRuntimeException("Invalid node: " + cucVar.a);
                }
                lvc lvcVar = new lvc();
                lvcVar.a = next;
                lvcVar.b = qabVar;
                cucVar.i.a(lvcVar);
                com.badlogic.gdx.utils.a<String, Matrix4> aVar = zccVar.c;
                if (aVar != null) {
                    this.o.j(lvcVar, aVar);
                }
            }
        }
        wcc[] wccVarArr = wccVar.g;
        if (wccVarArr != null) {
            for (wcc wccVar2 : wccVarArr) {
                cucVar.a(x(wccVar2));
            }
        }
        return cucVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void y(Iterable<wcc> iterable) {
        this.o.clear();
        Iterator<wcc> it = iterable.iterator();
        while (it.hasNext()) {
            this.j.a(x(it.next()));
        }
        i.a<lvc, com.badlogic.gdx.utils.a<String, Matrix4>> it2 = this.o.c().iterator();
        while (it2.hasNext()) {
            i.b next = it2.next();
            K k = next.a;
            if (((lvc) k).c == null) {
                ((lvc) k).c = new com.badlogic.gdx.utils.a<>(new in0() { // from class: com.oplus.aiunit.vision.hcc
                    @Override // com.oplus.aiunit.vision.in0
                    public final Object get(int i) {
                        return kcc.h(i);
                    }
                }, new in0() { // from class: com.oplus.aiunit.vision.icc
                    @Override // com.oplus.aiunit.vision.in0
                    public final Object get(int i) {
                        return kcc.b(i);
                    }
                });
            }
            ((lvc) next.a).c.clear();
            Iterator it3 = ((com.badlogic.gdx.utils.a) next.b).a().iterator();
            while (it3.hasNext()) {
                i.b bVar = (i.b) it3.next();
                ((lvc) next.a).c.e(q((String) bVar.a), new Matrix4((Matrix4) bVar.b).inv());
            }
        }
    }

    public kcc(occ occVar, d9n d9nVar) {
        t(occVar, d9nVar);
    }
}
