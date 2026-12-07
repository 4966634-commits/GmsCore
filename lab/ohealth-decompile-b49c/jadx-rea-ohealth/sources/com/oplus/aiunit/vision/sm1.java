package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.c9n;
import com.oplus.aiunit.vision.mm1;
import com.oplus.aiunit.vision.v8n;

/* loaded from: classes9.dex */
public class sm1 extends vp0<mm1, a> {
    public mm1.a b;

    public static class a extends ro0<mm1> {
        public boolean b = false;
        public boolean c = false;
        public Texture.TextureFilter d;
        public Texture.TextureFilter e;
        public mm1.a f;
        public String g;

        public a() {
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
            this.d = textureFilter;
            this.e = textureFilter;
            this.f = null;
            this.g = null;
        }
    }

    public sm1(um7 um7Var) {
        super(um7Var);
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, a aVar) {
        String str2;
        mm1.a aVar2;
        bn0<oo0> bn0Var = new bn0<>();
        if (aVar != null && (aVar2 = aVar.f) != null) {
            this.b = aVar2;
            return bn0Var;
        }
        this.b = new mm1.a(rm7Var, aVar != null && aVar.b);
        if (aVar != null && (str2 = aVar.g) != null) {
            bn0Var.a(new oo0(str2, v8n.class));
            return bn0Var;
        }
        for (int i = 0; i < this.b.d().length; i++) {
            rm7 rm7VarB = b(this.b.c(i));
            c9n.b bVar = new c9n.b();
            if (aVar != null) {
                bVar.c = aVar.c;
                bVar.f = aVar.d;
                bVar.g = aVar.e;
            }
            bn0Var.a(new oo0(rm7VarB, Texture.class, bVar));
        }
        return bn0Var;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, a aVar) {
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public mm1 d(to0 to0Var, String str, rm7 rm7Var, a aVar) {
        String str2;
        if (aVar == null || (str2 = aVar.g) == null) {
            int length = this.b.d().length;
            bn0 bn0Var = new bn0(length);
            for (int i = 0; i < length; i++) {
                bn0Var.a(new e9n((Texture) to0Var.p(this.b.c(i), Texture.class)));
            }
            return new mm1(this.b, (bn0<e9n>) bn0Var, true);
        }
        v8n v8nVar = (v8n) to0Var.p(str2, v8n.class);
        String string = rm7Var.s(this.b.b[0]).h().toString();
        v8n.a aVarH = v8nVar.h(string);
        if (aVarH != null) {
            return new mm1(rm7Var, aVarH);
        }
        throw new GdxRuntimeException("Could not find font region " + string + " in atlas " + aVar.g);
    }
}
