package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.TextureData;

/* loaded from: classes9.dex */
public class c9n extends vp0<Texture, b> {
    public a b;

    public static class a {
        public String a;
        public TextureData b;
        public Texture c;
    }

    public static class b extends ro0<Texture> {
        public Pixmap.Format b = null;
        public boolean c = false;
        public Texture d = null;
        public TextureData e = null;
        public Texture.TextureFilter f;
        public Texture.TextureFilter g;
        public Texture.TextureWrap h;
        public Texture.TextureWrap i;

        public b() {
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
            this.f = textureFilter;
            this.g = textureFilter;
            Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
            this.h = textureWrap;
            this.i = textureWrap;
        }
    }

    public c9n(um7 um7Var) {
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
        boolean z;
        TextureData textureData;
        a aVar = this.b;
        aVar.a = str;
        if (bVar == null || (textureData = bVar.e) == null) {
            Pixmap.Format format = null;
            aVar.c = null;
            if (bVar != null) {
                format = bVar.b;
                z = bVar.c;
                aVar.c = bVar.d;
            } else {
                z = false;
            }
            aVar.b = TextureData.a.a(rm7Var, format, z);
        } else {
            aVar.b = textureData;
            aVar.c = bVar.d;
        }
        if (this.b.b.a()) {
            return;
        }
        this.b.b.prepare();
    }

    @Override // com.oplus.aiunit.vision.vp0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Texture d(to0 to0Var, String str, rm7 rm7Var, b bVar) {
        a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        Texture texture = aVar.c;
        if (texture != null) {
            texture.G(aVar.b);
        } else {
            texture = new Texture(this.b.b);
        }
        if (bVar != null) {
            texture.r(bVar.f, bVar.g);
            texture.s(bVar.h, bVar.i);
        }
        return texture;
    }
}
