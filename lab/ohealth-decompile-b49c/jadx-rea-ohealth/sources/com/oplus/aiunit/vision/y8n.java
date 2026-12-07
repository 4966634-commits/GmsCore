package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.c9n;
import com.oplus.aiunit.vision.v8n;

/* loaded from: classes9.dex */
public class y8n extends aim<v8n, a> {
    public v8n.c b;

    public static class a extends ro0<v8n> {
        public boolean b = false;
    }

    public y8n(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        rm7 rm7VarI = rm7Var.i();
        if (aVar != null) {
            this.b = new v8n.c(rm7Var, rm7VarI, aVar.b);
        } else {
            this.b = new v8n.c(rm7Var, rm7VarI, false);
        }
        bn0<oo0> bn0Var = new bn0<>();
        bn0.b<v8n.c.p> it = this.b.c().iterator();
        while (it.hasNext()) {
            v8n.c.p next = it.next();
            c9n.b bVar = new c9n.b();
            bVar.b = next.g;
            bVar.c = next.f;
            bVar.f = next.h;
            bVar.g = next.i;
            bn0Var.a(new oo0(next.b, Texture.class, bVar));
        }
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.aim
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public v8n c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        bn0.b<v8n.c.p> it = this.b.c().iterator();
        while (it.hasNext()) {
            v8n.c.p next = it.next();
            next.c = (Texture) to0Var.p(next.b.j().replaceAll("\\\\", "/"), Texture.class);
        }
        v8n v8nVar = new v8n(this.b);
        this.b = null;
        return v8nVar;
    }
}
