package com.oplus.aiunit.vision;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bn0;

/* loaded from: classes9.dex */
public class cuc {
    public String a;
    public boolean c;
    public cuc j;
    public boolean b = true;
    public final Vector3 d = new Vector3();
    public final Quaternion e = new Quaternion(0.0f, 0.0f, 0.0f, 1.0f);
    public final Vector3 f = new Vector3(1.0f, 1.0f, 1.0f);
    public final Matrix4 g = new Matrix4();
    public final Matrix4 h = new Matrix4();
    public bn0<lvc> i = new bn0<>(2);
    public final bn0<cuc> k = new bn0<>(2);

    public static cuc f(bn0<cuc> bn0Var, String str, boolean z, boolean z2) {
        int i = bn0Var.j;
        if (z2) {
            for (int i2 = 0; i2 < i; i2++) {
                cuc cucVar = bn0Var.get(i2);
                if (cucVar.a.equalsIgnoreCase(str)) {
                    return cucVar;
                }
            }
        } else {
            for (int i3 = 0; i3 < i; i3++) {
                cuc cucVar2 = bn0Var.get(i3);
                if (cucVar2.a.equals(str)) {
                    return cucVar2;
                }
            }
        }
        if (!z) {
            return null;
        }
        for (int i4 = 0; i4 < i; i4++) {
            cuc cucVarF = f(bn0Var.get(i4).k, str, true, z2);
            if (cucVarF != null) {
                return cucVarF;
            }
        }
        return null;
    }

    public <T extends cuc> int a(T t) {
        return h(-1, t);
    }

    public void b(boolean z) {
        Matrix4[] matrix4Arr;
        int i;
        bn0.b<lvc> it = this.i.iterator();
        while (it.hasNext()) {
            lvc next = it.next();
            com.badlogic.gdx.utils.a<cuc, Matrix4> aVar = next.c;
            if (aVar != null && (matrix4Arr = next.d) != null && (i = aVar.k) == matrix4Arr.length) {
                for (int i2 = 0; i2 < i; i2++) {
                    next.d[i2].set(next.c.i[i2].h).mul(next.c.j[i2]);
                }
            }
        }
        if (z) {
            bn0.b<cuc> it2 = this.k.iterator();
            while (it2.hasNext()) {
                it2.next().b(true);
            }
        }
    }

    public Matrix4 c() {
        if (!this.c) {
            this.g.set(this.d, this.e, this.f);
        }
        return this.g;
    }

    public void d(boolean z) {
        c();
        e();
        if (z) {
            bn0.b<cuc> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().d(true);
            }
        }
    }

    public Matrix4 e() {
        cuc cucVar;
        if (!this.b || (cucVar = this.j) == null) {
            this.h.set(this.g);
        } else {
            this.h.set(cucVar.h).mul(this.g);
        }
        return this.h;
    }

    public cuc g() {
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T extends cuc> int h(int i, T t) {
        for (cuc cucVarG = this; cucVarG != null; cucVarG = cucVarG.g()) {
            if (cucVarG == t) {
                throw new GdxRuntimeException("Cannot add a parent as a child");
            }
        }
        cuc cucVarG2 = t.g();
        if (cucVarG2 != null && !cucVarG2.i(t)) {
            throw new GdxRuntimeException("Could not remove child from its current parent");
        }
        if (i >= 0) {
            bn0<cuc> bn0Var = this.k;
            if (i >= bn0Var.j) {
                bn0<cuc> bn0Var2 = this.k;
                int i2 = bn0Var2.j;
                bn0Var2.a(t);
                i = i2;
            } else {
                bn0Var.f(i, t);
            }
        }
        t.j = this;
        return i;
    }

    public <T extends cuc> boolean i(T t) {
        if (!this.k.j(t, true)) {
            return false;
        }
        t.j = null;
        return true;
    }
}
