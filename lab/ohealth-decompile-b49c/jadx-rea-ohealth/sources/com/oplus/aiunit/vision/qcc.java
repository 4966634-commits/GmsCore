package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMaterial;
import com.badlogic.gdx.utils.i;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.c9n;
import com.oplus.aiunit.vision.d9n;
import com.oplus.aiunit.vision.qcc.a;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class qcc<P extends a> extends vp0<kcc, P> {
    public bn0<i.b<String, occ>> b;
    public a c;

    public static class a extends ro0<kcc> {
        public c9n.b b;

        public a() {
            c9n.b bVar = new c9n.b();
            this.b = bVar;
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
            bVar.g = textureFilter;
            bVar.f = textureFilter;
            Texture.TextureWrap textureWrap = Texture.TextureWrap.Repeat;
            bVar.i = textureWrap;
            bVar.h = textureWrap;
        }
    }

    public qcc(um7 um7Var) {
        super(um7Var);
        this.b = new bn0<>();
        this.c = new a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [V, com.oplus.aiunit.vision.occ] */
    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, P p) {
        bn0<oo0> bn0Var = new bn0<>();
        ?? H = h(rm7Var, p);
        if (H != 0) {
            i.b<String, occ> bVar = new i.b<>();
            bVar.a = str;
            bVar.b = H;
            synchronized (this.b) {
                this.b.a(bVar);
            }
            c9n.b bVar2 = p != null ? p.b : this.c.b;
            bn0.b<ModelMaterial> it = H.d.iterator();
            while (it.hasNext()) {
                bn0<bdc> bn0Var2 = it.next().i;
                if (bn0Var2 != null) {
                    bn0.b<bdc> it2 = bn0Var2.iterator();
                    while (it2.hasNext()) {
                        bn0Var.a(new oo0(it2.next().b, Texture.class, bVar2));
                    }
                }
            }
        }
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, P p) {
    }

    public abstract occ h(rm7 rm7Var, P p);

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public kcc d(to0 to0Var, String str, rm7 rm7Var, P p) {
        occ occVar;
        synchronized (this.b) {
            int i = 0;
            occVar = null;
            while (true) {
                try {
                    bn0<i.b<String, occ>> bn0Var = this.b;
                    if (i >= bn0Var.j) {
                        break;
                    }
                    if (bn0Var.get(i).a.equals(str)) {
                        occVar = this.b.get(i).b;
                        this.b.i(i);
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (occVar == null) {
            return null;
        }
        kcc kccVar = new kcc(occVar, new d9n.a(to0Var));
        Iterator<dc6> it = kccVar.p().iterator();
        while (it.hasNext()) {
            if (it.next() instanceof Texture) {
                it.remove();
            }
        }
        return kccVar;
    }
}
