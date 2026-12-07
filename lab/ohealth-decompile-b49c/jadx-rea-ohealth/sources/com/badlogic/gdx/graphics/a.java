package com.badlogic.gdx.graphics;

import androidx.work.Data;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.BufferUtils;
import com.oplus.aiunit.vision.dac;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.mib;
import java.nio.FloatBuffer;

/* loaded from: classes9.dex */
public abstract class a implements dc6 {
    public static float p;
    public final int i;
    public int j;
    public Texture.TextureFilter k;
    public Texture.TextureFilter l;
    public Texture.TextureWrap m;
    public Texture.TextureWrap n;
    public float o;

    public a(int i) {
        this(i, ec8.g.b());
    }

    public static float m() {
        float f = p;
        if (f > 0.0f) {
            return f;
        }
        if (!ec8.b.a("GL_EXT_texture_filter_anisotropic")) {
            p = 1.0f;
            return 1.0f;
        }
        FloatBuffer floatBufferE = BufferUtils.e(16);
        floatBufferE.position(0);
        floatBufferE.limit(floatBufferE.capacity());
        ec8.h.j(34047, floatBufferE);
        float f2 = floatBufferE.get(0);
        p = f2;
        return f2;
    }

    public static void w(int i, TextureData textureData) {
        x(i, textureData, 0);
    }

    public static void x(int i, TextureData textureData, int i2) {
        boolean z;
        Pixmap pixmap;
        if (textureData == null) {
            return;
        }
        if (!textureData.a()) {
            textureData.prepare();
        }
        if (textureData.getType() == TextureData.TextureDataType.Custom) {
            textureData.c(i);
            return;
        }
        Pixmap pixmapD = textureData.d();
        boolean zG = textureData.g();
        if (textureData.getFormat() != pixmapD.n()) {
            Pixmap pixmap2 = new Pixmap(pixmapD.t(), pixmapD.r(), textureData.getFormat());
            pixmap2.u(Pixmap.Blending.None);
            pixmap2.b(pixmapD, 0, 0, 0, 0, pixmapD.t(), pixmapD.r());
            if (textureData.g()) {
                pixmapD.dispose();
            }
            pixmap = pixmap2;
            z = true;
        } else {
            z = zG;
            pixmap = pixmapD;
        }
        ec8.g.h(3317, 1);
        if (textureData.f()) {
            dac.a(i, pixmap, pixmap.t(), pixmap.r());
        } else {
            ec8.g.t(i, i2, pixmap.p(), pixmap.t(), pixmap.r(), 0, pixmap.o(), pixmap.q(), pixmap.s());
        }
        if (z) {
            pixmap.dispose();
        }
    }

    public void b() {
        int i = this.j;
        if (i != 0) {
            ec8.g.e0(i);
            this.j = 0;
        }
    }

    public void bind() {
        ec8.g.Y(this.i, this.j);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        b();
    }

    public Texture.TextureFilter h() {
        return this.l;
    }

    public Texture.TextureFilter n() {
        return this.k;
    }

    public int o() {
        return this.j;
    }

    public Texture.TextureWrap p() {
        return this.m;
    }

    public Texture.TextureWrap q() {
        return this.n;
    }

    public void r(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        this.k = textureFilter;
        this.l = textureFilter2;
        bind();
        ec8.g.n(this.i, 10241, textureFilter.getGLEnum());
        ec8.g.n(this.i, Data.MAX_DATA_BYTES, textureFilter2.getGLEnum());
    }

    public void s(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.m = textureWrap;
        this.n = textureWrap2;
        bind();
        ec8.g.n(this.i, 10242, textureWrap.getGLEnum());
        ec8.g.n(this.i, 10243, textureWrap2.getGLEnum());
    }

    public float t(float f, boolean z) {
        float fM = m();
        if (fM == 1.0f) {
            return 1.0f;
        }
        float fMin = Math.min(f, fM);
        if (!z && mib.h(fMin, this.o, 0.1f)) {
            return this.o;
        }
        ec8.h.w(3553, 34046, fMin);
        this.o = fMin;
        return fMin;
    }

    public void u(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z) {
        if (textureFilter != null && (z || this.k != textureFilter)) {
            ec8.g.n(this.i, 10241, textureFilter.getGLEnum());
            this.k = textureFilter;
        }
        if (textureFilter2 != null) {
            if (z || this.l != textureFilter2) {
                ec8.g.n(this.i, Data.MAX_DATA_BYTES, textureFilter2.getGLEnum());
                this.l = textureFilter2;
            }
        }
    }

    public void v(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, boolean z) {
        if (textureWrap != null && (z || this.m != textureWrap)) {
            ec8.g.n(this.i, 10242, textureWrap.getGLEnum());
            this.m = textureWrap;
        }
        if (textureWrap2 != null) {
            if (z || this.n != textureWrap2) {
                ec8.g.n(this.i, 10243, textureWrap2.getGLEnum());
                this.n = textureWrap2;
            }
        }
    }

    public a(int i, int i2) {
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
        this.k = textureFilter;
        this.l = textureFilter;
        Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
        this.m = textureWrap;
        this.n = textureWrap;
        this.o = 1.0f;
        this.i = i;
        this.j = i2;
    }
}
