package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public class qoe implements TextureData {
    public final Pixmap a;
    public final Pixmap.Format b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public qoe(Pixmap pixmap, Pixmap.Format format, boolean z, boolean z2) {
        this(pixmap, format, z, z2, false);
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean a() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean b() {
        return this.e;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void c(int i) {
        throw new GdxRuntimeException("This TextureData implementation does not upload data itself");
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap d() {
        return this.a;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean f() {
        return this.c;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean g() {
        return this.d;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return this.b;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.a.r();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Pixmap;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.a.t();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void prepare() {
        throw new GdxRuntimeException("prepare() must not be called on a PixmapTextureData instance as it is already prepared.");
    }

    public qoe(Pixmap pixmap, Pixmap.Format format, boolean z, boolean z2, boolean z3) {
        this.a = pixmap;
        this.b = format == null ? pixmap.n() : format;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
