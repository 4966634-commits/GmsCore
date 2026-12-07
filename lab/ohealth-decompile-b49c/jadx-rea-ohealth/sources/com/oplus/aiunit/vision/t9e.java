package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.i;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.k0h;

/* loaded from: classes9.dex */
public class t9e extends vp0<q9e, a> {
    public bn0<i.b<String, k0h<q9e>>> b;

    public static class a extends ro0<q9e> {
        public bn0<k9e<?>> b;
    }

    public t9e(um7 um7Var) {
        super(um7Var);
        this.b = new bn0<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [V, com.oplus.aiunit.vision.k0h] */
    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        bn0<k0h.a> bn0VarC;
        ?? r02 = (k0h) new com.badlogic.gdx.utils.d().d(k0h.class, rm7Var);
        synchronized (this.b) {
            i.b<String, k0h<q9e>> bVar = new i.b<>();
            bVar.a = str;
            bVar.b = r02;
            this.b.a(bVar);
            bn0VarC = r02.c();
        }
        bn0<oo0> bn0Var = new bn0<>();
        bn0.b<k0h.a> it = bn0VarC.iterator();
        while (it.hasNext()) {
            k0h.a next = it.next();
            if (!b(next.i).c()) {
                next.i = rm7Var.i().a(ec8.e.a(next.i).g()).j();
            }
            Class<T> cls = next.j;
            if (cls == q9e.class) {
                bn0Var.a(new oo0(next.i, cls, aVar));
            } else {
                bn0Var.a(new oo0(next.i, cls));
            }
        }
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public q9e d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        k0h<q9e> k0hVar;
        synchronized (this.b) {
            int i = 0;
            while (true) {
                try {
                    bn0<i.b<String, k0h<q9e>>> bn0Var = this.b;
                    if (i >= bn0Var.j) {
                        k0hVar = null;
                        break;
                    }
                    i.b<String, k0h<q9e>> bVar = bn0Var.get(i);
                    if (bVar.a.equals(str)) {
                        k0hVar = bVar.b;
                        this.b.i(i);
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        k0hVar.m.h(to0Var, k0hVar);
        if (aVar != null) {
            bn0<k9e<?>> bn0Var2 = aVar.b;
            if (bn0Var2 != null) {
                bn0.b<k9e<?>> it = bn0Var2.iterator();
                while (it.hasNext()) {
                    it.next().a(to0Var, k0hVar);
                }
            }
            k0hVar.m.m(aVar.b);
        }
        return k0hVar.m;
    }
}
