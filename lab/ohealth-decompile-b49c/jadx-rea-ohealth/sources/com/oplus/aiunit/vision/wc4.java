package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

/* loaded from: classes9.dex */
public class wc4 extends vp0<Cubemap, b> {
    public a b;

    public static class a {
        public String a;
        public vc4 b;
        public Cubemap c;
    }

    public static class b extends ro0<Cubemap> {
        public Pixmap.Format b = null;
        public Cubemap c = null;
        public vc4 d = null;
        public Texture.TextureFilter e;
        public Texture.TextureFilter f;
        public Texture.TextureWrap g;
        public Texture.TextureWrap h;

        public b() {
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
            this.e = textureFilter;
            this.f = textureFilter;
            Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
            this.g = textureWrap;
            this.h = textureWrap;
        }
    }

    public wc4(um7 um7Var) {
        super(um7Var);
        this.b = new a();
    }

    @Override // com.oplus.aiunit.vision.qo0
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public bn0<oo0> a(String str, rm7 rm7Var, b bVar) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(to0 to0Var, String str, rm7 rm7Var, b bVar) {
        vc4 vc4Var;
        a aVar = this.b;
        aVar.a = str;
        if (bVar == null || (vc4Var = bVar.d) == null) {
            aVar.c = null;
            if (bVar != null) {
                aVar.c = bVar.c;
            }
            if (str.contains(".ktx") || str.contains(".zktx")) {
                this.b.b = new com.badlogic.gdx.graphics.glutils.b(rm7Var, false);
            }
        } else {
            aVar.b = vc4Var;
            aVar.c = bVar.c;
        }
        if (this.b.b.a()) {
            return;
        }
        this.b.b.prepare();
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Cubemap d(to0 to0Var, String str, rm7 rm7Var, b bVar) {
        a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        Cubemap cubemap = aVar.c;
        if (cubemap != null) {
            cubemap.E(aVar.b);
        } else {
            cubemap = new Cubemap(this.b.b);
        }
        if (bVar != null) {
            cubemap.r(bVar.e, bVar.f);
            cubemap.s(bVar.g, bVar.h);
        }
        return cubemap;
    }
}
