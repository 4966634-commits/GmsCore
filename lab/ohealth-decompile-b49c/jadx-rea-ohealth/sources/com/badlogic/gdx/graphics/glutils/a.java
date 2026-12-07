package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.glutils.ETC1;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.bb8;
import com.oplus.aiunit.vision.dac;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.rm7;

/* loaded from: classes9.dex */
public class a implements TextureData {
    public rm7 a;
    public ETC1.a b;
    public boolean c;
    public int d = 0;
    public int e = 0;
    public boolean f = false;

    public a(rm7 rm7Var, boolean z) {
        this.a = rm7Var;
        this.c = z;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean a() {
        return this.f;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void c(int i) {
        if (!this.f) {
            throw new GdxRuntimeException("Call prepare() before calling consumeCompressedData()");
        }
        if (ec8.b.a("GL_OES_compressed_ETC1_RGB8_texture")) {
            bb8 bb8Var = ec8.g;
            int i2 = ETC1.b;
            int i3 = this.d;
            int i4 = this.e;
            int iCapacity = this.b.k.capacity();
            ETC1.a aVar = this.b;
            bb8Var.i(i, 0, i2, i3, i4, 0, iCapacity - aVar.l, aVar.k);
            if (f()) {
                ec8.h.L(3553);
            }
        } else {
            Pixmap pixmapA = ETC1.a(this.b, Pixmap.Format.RGB565);
            ec8.g.t(i, 0, pixmapA.p(), pixmapA.t(), pixmapA.r(), 0, pixmapA.o(), pixmapA.q(), pixmapA.s());
            if (this.c) {
                dac.a(i, pixmapA, pixmapA.t(), pixmapA.r());
            }
            pixmapA.dispose();
            this.c = false;
        }
        this.b.dispose();
        this.b = null;
        this.f = false;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.c;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        throw new GdxRuntimeException("This TextureData implementation does not return a Pixmap");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return Pixmap.Format.RGB565;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.e;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.d;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void prepare() {
        if (this.f) {
            throw new GdxRuntimeException("Already prepared");
        }
        rm7 rm7Var = this.a;
        if (rm7Var == null && this.b == null) {
            throw new GdxRuntimeException("Can only load once from ETC1Data");
        }
        if (rm7Var != null) {
            this.b = new ETC1.a(rm7Var);
        }
        ETC1.a aVar = this.b;
        this.d = aVar.i;
        this.e = aVar.j;
        this.f = true;
    }
}
