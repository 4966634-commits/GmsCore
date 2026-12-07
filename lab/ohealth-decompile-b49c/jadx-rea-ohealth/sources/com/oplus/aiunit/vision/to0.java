package com.oplus.aiunit.vision;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.i;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ro0;

/* loaded from: classes9.dex */
public class to0 implements dc6 {
    public final com.badlogic.gdx.utils.i<Class, com.badlogic.gdx.utils.i<String, a>> i;
    public final com.badlogic.gdx.utils.i<String, Class> j;
    public final com.badlogic.gdx.utils.i<String, bn0<String>> k;
    public final com.badlogic.gdx.utils.j<String> l;
    public final com.badlogic.gdx.utils.i<Class, com.badlogic.gdx.utils.i<String, qo0>> m;
    public final bn0<oo0> n;
    public final ip0 o;
    public final bn0<so0> p;
    public int q;
    public int r;
    public int s;
    public final um7 t;
    public k2b u;

    public static class a {
        public Object a;
        public int b = 1;
    }

    public to0() {
        this(new efa());
    }

    public final synchronized void A(String str, oo0 oo0Var) {
        try {
            bn0<String> bn0VarD = this.k.d(str);
            if (bn0VarD == null) {
                bn0VarD = new bn0<>();
                this.k.j(str, bn0VarD);
            }
            bn0VarD.a(oo0Var.a);
            if (B(oo0Var.a)) {
                this.u.a("Dependency already loaded: " + oo0Var);
                a aVarD = this.i.d(this.j.d(oo0Var.a)).d(oo0Var.a);
                aVarD.b = aVarD.b + 1;
                y(oo0Var.a);
            } else {
                this.u.e("Loading dependency: " + oo0Var);
                h(oo0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean B(String str) {
        if (str == null) {
            return false;
        }
        return this.j.b(str);
    }

    public synchronized <T> void C(String str, Class<T> cls) {
        D(str, cls, null);
    }

    public synchronized <T> void D(String str, Class<T> cls, ro0<T> ro0Var) {
        try {
            if (u(cls, str) == null) {
                throw new GdxRuntimeException("No loader for type: " + i73.d(cls));
            }
            int i = 0;
            if (this.n.j == 0) {
                this.q = 0;
                this.r = 0;
                this.s = 0;
            }
            int i2 = 0;
            while (true) {
                bn0<oo0> bn0Var = this.n;
                if (i2 < bn0Var.j) {
                    oo0 oo0Var = bn0Var.get(i2);
                    if (oo0Var.a.equals(str) && !oo0Var.b.equals(cls)) {
                        throw new GdxRuntimeException("Asset with name '" + str + "' already in preload queue, but has different type (expected: " + i73.d(cls) + ", found: " + i73.d(oo0Var.b) + ")");
                    }
                    i2++;
                } else {
                    while (true) {
                        bn0<so0> bn0Var2 = this.p;
                        if (i < bn0Var2.j) {
                            oo0 oo0Var2 = bn0Var2.get(i).b;
                            if (oo0Var2.a.equals(str) && !oo0Var2.b.equals(cls)) {
                                throw new GdxRuntimeException("Asset with name '" + str + "' already in task list, but has different type (expected: " + i73.d(cls) + ", found: " + i73.d(oo0Var2.b) + ")");
                            }
                            i++;
                        } else {
                            Class clsD = this.j.d(str);
                            if (clsD != null && !clsD.equals(cls)) {
                                throw new GdxRuntimeException("Asset with name '" + str + "' already loaded, but has different type (expected: " + i73.d(cls) + ", found: " + i73.d(clsD) + ")");
                            }
                            this.r++;
                            oo0 oo0Var3 = new oo0(str, cls, ro0Var);
                            this.n.a(oo0Var3);
                            this.u.a("Queued: " + oo0Var3);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void E() {
        ro0.a aVar;
        oo0 oo0VarI = this.n.i(0);
        if (!B(oo0VarI.a)) {
            this.u.e("Loading: " + oo0VarI);
            h(oo0VarI);
            return;
        }
        this.u.a("Already loaded: " + oo0VarI);
        a aVarD = this.i.d(this.j.d(oo0VarI.a)).d(oo0VarI.a);
        aVarD.b = aVarD.b + 1;
        y(oo0VarI.a);
        ro0 ro0Var = oo0VarI.c;
        if (ro0Var != null && (aVar = ro0Var.a) != null) {
            aVar.a(this, oo0VarI.a, oo0VarI.b);
        }
        this.q++;
    }

    public synchronized <T, P extends ro0<T>> void F(Class<T> cls, qo0<T, P> qo0Var) {
        G(cls, null, qo0Var);
    }

    public synchronized <T, P extends ro0<T>> void G(Class<T> cls, String str, qo0<T, P> qo0Var) {
        try {
            if (cls == null) {
                throw new IllegalArgumentException("type cannot be null.");
            }
            if (qo0Var == null) {
                throw new IllegalArgumentException("loader cannot be null.");
            }
            this.u.a("Loader set: " + i73.d(cls) + " -> " + i73.d(qo0Var.getClass()));
            com.badlogic.gdx.utils.i<String, qo0> iVarD = this.m.d(cls);
            if (iVarD == null) {
                com.badlogic.gdx.utils.i<Class, com.badlogic.gdx.utils.i<String, qo0>> iVar = this.m;
                com.badlogic.gdx.utils.i<String, qo0> iVar2 = new com.badlogic.gdx.utils.i<>();
                iVar.j(cls, iVar2);
                iVarD = iVar2;
            }
            if (str == null) {
                str = "";
            }
            iVarD.j(str, qo0Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void H(String str, int i) {
        Class clsD = this.j.d(str);
        if (clsD == null) {
            throw new GdxRuntimeException("Asset not loaded: " + str);
        }
        this.i.d(clsD).d(str).b = i;
    }

    public void I(oo0 oo0Var, RuntimeException runtimeException) {
        throw runtimeException;
    }

    public synchronized void J(String str) {
        ro0 ro0Var;
        ro0.a aVar;
        bn0<so0> bn0Var = this.p;
        if (bn0Var.j > 0) {
            so0 so0VarFirst = bn0Var.first();
            if (so0VarFirst.b.a.equals(str)) {
                this.u.e("Unload (from tasks): " + str);
                so0VarFirst.l = true;
                so0VarFirst.f();
                return;
            }
        }
        Class clsD = this.j.d(str);
        int i = 0;
        while (true) {
            bn0<oo0> bn0Var2 = this.n;
            if (i >= bn0Var2.j) {
                i = -1;
                break;
            } else if (bn0Var2.get(i).a.equals(str)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.r--;
            oo0 oo0VarI = this.n.i(i);
            this.u.e("Unload (from queue): " + str);
            if (clsD != null && (ro0Var = oo0VarI.c) != null && (aVar = ro0Var.a) != null) {
                aVar.a(this, oo0VarI.a, oo0VarI.b);
            }
            return;
        }
        if (clsD == null) {
            throw new GdxRuntimeException("Asset not loaded: " + str);
        }
        a aVarD = this.i.d(clsD).d(str);
        int i2 = aVarD.b - 1;
        aVarD.b = i2;
        if (i2 <= 0) {
            this.u.e("Unload (dispose): " + str);
            Object obj = aVarD.a;
            if (obj instanceof dc6) {
                ((dc6) obj).dispose();
            }
            this.j.l(str);
            this.i.d(clsD).l(str);
        } else {
            this.u.e("Unload (decrement): " + str);
        }
        bn0<String> bn0VarD = this.k.d(str);
        if (bn0VarD != null) {
            bn0.b<String> it = bn0VarD.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (B(next)) {
                    J(next);
                }
            }
        }
        if (aVarD.b <= 0) {
            this.k.l(str);
        }
    }

    public synchronized boolean K() {
        boolean z = false;
        try {
            if (this.p.j == 0) {
                while (this.n.j != 0 && this.p.j == 0) {
                    E();
                }
                if (this.p.j == 0) {
                    return true;
                }
            }
            if (M() && this.n.j == 0) {
                if (this.p.j == 0) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            x(th);
            return this.n.j == 0;
        }
    }

    public boolean L(int i) {
        boolean zK;
        if (ec8.a.getType() == Application.ApplicationType.WebGL) {
            return K();
        }
        long jA = cgn.a() + i;
        while (true) {
            zK = K();
            if (zK || cgn.a() > jA) {
                break;
            }
            ccn.a();
        }
        return zK;
    }

    public final boolean M() {
        ro0.a aVar;
        so0 so0VarPeek = this.p.peek();
        try {
            if (!so0VarPeek.l) {
                if (!so0VarPeek.g()) {
                    return false;
                }
            }
        } catch (RuntimeException e) {
            so0VarPeek.l = true;
            I(so0VarPeek.b, e);
        }
        bn0<so0> bn0Var = this.p;
        if (bn0Var.j == 1) {
            this.q++;
            this.s = 0;
        }
        bn0Var.pop();
        if (so0VarPeek.l) {
            return true;
        }
        oo0 oo0Var = so0VarPeek.b;
        b(oo0Var.a, oo0Var.b, so0VarPeek.k);
        oo0 oo0Var2 = so0VarPeek.b;
        ro0 ro0Var = oo0Var2.c;
        if (ro0Var != null && (aVar = ro0Var.a) != null) {
            aVar.a(this, oo0Var2.a, oo0Var2.b);
        }
        long jB = cgn.b();
        this.u.a("Loaded: " + ((jB - so0VarPeek.e) / 1000000.0f) + "ms " + so0VarPeek.b);
        return true;
    }

    public <T> void b(String str, Class<T> cls, T t) {
        this.j.j(str, cls);
        com.badlogic.gdx.utils.i<String, a> iVarD = this.i.d(cls);
        if (iVarD == null) {
            iVarD = new com.badlogic.gdx.utils.i<>();
            this.i.j(cls, iVarD);
        }
        a aVar = new a();
        aVar.a = t;
        iVarD.j(str, aVar);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() throws InterruptedException {
        this.u.a("Disposing.");
        m();
        this.o.dispose();
    }

    public final void h(oo0 oo0Var) {
        qo0 qo0VarU = u(oo0Var.b, oo0Var.a);
        if (qo0VarU != null) {
            this.p.a(new so0(this, oo0Var, qo0VarU, this.o));
            this.s++;
        } else {
            throw new GdxRuntimeException("No loader for type: " + i73.d(oo0Var.b));
        }
    }

    public void m() {
        synchronized (this) {
            this.n.clear();
        }
        n();
        synchronized (this) {
            try {
                com.badlogic.gdx.utils.h hVar = new com.badlogic.gdx.utils.h();
                while (this.j.i > 0) {
                    hVar.a(51);
                    bn0<String> bn0VarD = this.j.g().d();
                    bn0.b<String> it = bn0VarD.iterator();
                    while (it.hasNext()) {
                        bn0<String> bn0VarD2 = this.k.d(it.next());
                        if (bn0VarD2 != null) {
                            bn0.b<String> it2 = bn0VarD2.iterator();
                            while (it2.hasNext()) {
                                hVar.e(it2.next(), 0, 1);
                            }
                        }
                    }
                    bn0.b<String> it3 = bn0VarD.iterator();
                    while (it3.hasNext()) {
                        String next = it3.next();
                        if (hVar.d(next, 0) == 0) {
                            J(next);
                        }
                    }
                }
                this.i.a(51);
                this.j.a(51);
                this.k.a(51);
                this.q = 0;
                this.r = 0;
                this.s = 0;
                this.n.clear();
                this.p.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n() {
        this.u.a("Waiting for loading to complete...");
        while (!K()) {
            ccn.a();
        }
        this.u.a("Loading complete.");
    }

    public synchronized <T> T o(String str) {
        return (T) r(str, true);
    }

    public synchronized <T> T p(String str, Class<T> cls) {
        return (T) q(str, cls, true);
    }

    public synchronized <T> T q(String str, Class<T> cls, boolean z) {
        a aVarD;
        com.badlogic.gdx.utils.i<String, a> iVarD = this.i.d(cls);
        if (iVarD != null && (aVarD = iVarD.d(str)) != null) {
            return (T) aVarD.a;
        }
        if (!z) {
            return null;
        }
        throw new GdxRuntimeException("Asset not loaded: " + str);
    }

    public synchronized <T> T r(String str, boolean z) {
        com.badlogic.gdx.utils.i<String, a> iVarD;
        a aVarD;
        Class clsD = this.j.d(str);
        if (clsD != null && (iVarD = this.i.d(clsD)) != null && (aVarD = iVarD.d(str)) != null) {
            return (T) aVarD.a;
        }
        if (!z) {
            return null;
        }
        throw new GdxRuntimeException("Asset not loaded: " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized <T> String s(T t) {
        try {
            i.c<Class> it = this.i.g().iterator();
            while (it.hasNext()) {
                i.a<String, a> it2 = this.i.d(it.next()).iterator();
                while (it2.hasNext()) {
                    i.b next = it2.next();
                    Object obj = ((a) next.b).a;
                    if (obj != t && !t.equals(obj)) {
                    }
                    return (String) next.a;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized bn0<String> t(String str) {
        return this.k.d(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> qo0 u(Class<T> cls, String str) {
        com.badlogic.gdx.utils.i<String, qo0> iVarD = this.m.d(cls);
        qo0 qo0Var = null;
        if (iVarD != null && iVarD.i >= 1) {
            if (str == null) {
                return iVarD.d("");
            }
            i.a<String, qo0> it = iVarD.c().iterator();
            int length = -1;
            while (it.hasNext()) {
                i.b next = it.next();
                if (((String) next.a).length() > length && str.endsWith((String) next.a)) {
                    qo0Var = (qo0) next.b;
                    length = ((String) next.a).length();
                }
            }
        }
        return qo0Var;
    }

    public k2b v() {
        return this.u;
    }

    public synchronized int w(String str) {
        Class clsD;
        clsD = this.j.d(str);
        if (clsD == null) {
            throw new GdxRuntimeException("Asset not loaded: " + str);
        }
        return this.i.d(clsD).d(str).b;
    }

    public final void x(Throwable th) {
        this.u.c("Error loading asset.", th);
        if (this.p.isEmpty()) {
            throw new GdxRuntimeException(th);
        }
        so0 so0VarPop = this.p.pop();
        oo0 oo0Var = so0VarPop.b;
        if (so0VarPop.g && so0VarPop.h != null) {
            bn0.b<oo0> it = so0VarPop.h.iterator();
            while (it.hasNext()) {
                J(it.next().a);
            }
        }
        this.p.clear();
        throw new GdxRuntimeException(th);
    }

    public final void y(String str) {
        bn0<String> bn0VarD = this.k.d(str);
        if (bn0VarD == null) {
            return;
        }
        bn0.b<String> it = bn0VarD.iterator();
        while (it.hasNext()) {
            String next = it.next();
            this.i.d(this.j.d(next)).d(next).b++;
            y(next);
        }
    }

    public synchronized void z(String str, bn0<oo0> bn0Var) {
        try {
            com.badlogic.gdx.utils.j<String> jVar = this.l;
            bn0.b<oo0> it = bn0Var.iterator();
            while (it.hasNext()) {
                oo0 next = it.next();
                if (!jVar.contains(next.a)) {
                    jVar.add(next.a);
                    A(str, next);
                }
            }
            jVar.b(32);
        } catch (Throwable th) {
            throw th;
        }
    }

    public to0(um7 um7Var) {
        this(um7Var, true);
    }

    public to0(um7 um7Var, boolean z) {
        this.i = new com.badlogic.gdx.utils.i<>();
        this.j = new com.badlogic.gdx.utils.i<>();
        this.k = new com.badlogic.gdx.utils.i<>();
        this.l = new com.badlogic.gdx.utils.j<>();
        this.m = new com.badlogic.gdx.utils.i<>();
        this.n = new bn0<>();
        this.p = new bn0<>();
        this.u = new k2b("AssetManager", 0);
        this.t = um7Var;
        if (z) {
            F(mm1.class, new sm1(um7Var));
            F(rlc.class, new mnc(um7Var));
            F(Pixmap.class, new poe(um7Var));
            F(utj.class, new vtj(um7Var));
            F(v8n.class, new y8n(um7Var));
            F(Texture.class, new c9n(um7Var));
            F(wqi.class, new xqi(um7Var));
            F(r9e.class, new s9e(um7Var));
            F(q9e.class, new t9e(um7Var));
            F(uqe.class, new vqe(um7Var));
            F(com.badlogic.gdx.utils.b.class, new eo9(um7Var));
            G(kcc.class, ".g3dj", new za8(new com.badlogic.gdx.utils.e(), um7Var));
            G(kcc.class, ".g3db", new za8(new com.badlogic.gdx.utils.n(), um7Var));
            G(kcc.class, ".obj", new zbd(um7Var));
            F(m8i.class, new n8i(um7Var));
            F(Cubemap.class, new wc4(um7Var));
        }
        this.o = new ip0(1, "AssetManager");
    }
}
