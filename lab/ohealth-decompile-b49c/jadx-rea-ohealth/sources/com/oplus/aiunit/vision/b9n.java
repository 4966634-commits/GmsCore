package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.a;

/* loaded from: classes9.dex */
public class b9n<T extends com.badlogic.gdx.graphics.a> implements Comparable<b9n<T>> {
    public T i;
    public Texture.TextureFilter j;
    public Texture.TextureFilter k;
    public Texture.TextureWrap l;
    public Texture.TextureWrap m;

    public b9n(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.i = null;
        c(t, textureFilter, textureFilter2, textureWrap, textureWrap2);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b9n<T> b9nVar) {
        if (b9nVar == this) {
            return 0;
        }
        T t = this.i;
        int i = t == null ? 0 : t.i;
        T t2 = b9nVar.i;
        int i2 = t2 == null ? 0 : t2.i;
        if (i != i2) {
            return i - i2;
        }
        int iO = t == null ? 0 : t.o();
        T t3 = b9nVar.i;
        int iO2 = t3 == null ? 0 : t3.o();
        if (iO != iO2) {
            return iO - iO2;
        }
        Texture.TextureFilter textureFilter = this.j;
        if (textureFilter != b9nVar.j) {
            int gLEnum = textureFilter == null ? 0 : textureFilter.getGLEnum();
            Texture.TextureFilter textureFilter2 = b9nVar.j;
            return gLEnum - (textureFilter2 != null ? textureFilter2.getGLEnum() : 0);
        }
        Texture.TextureFilter textureFilter3 = this.k;
        if (textureFilter3 != b9nVar.k) {
            int gLEnum2 = textureFilter3 == null ? 0 : textureFilter3.getGLEnum();
            Texture.TextureFilter textureFilter4 = b9nVar.k;
            return gLEnum2 - (textureFilter4 != null ? textureFilter4.getGLEnum() : 0);
        }
        Texture.TextureWrap textureWrap = this.l;
        if (textureWrap != b9nVar.l) {
            int gLEnum3 = textureWrap == null ? 0 : textureWrap.getGLEnum();
            Texture.TextureWrap textureWrap2 = b9nVar.l;
            return gLEnum3 - (textureWrap2 != null ? textureWrap2.getGLEnum() : 0);
        }
        Texture.TextureWrap textureWrap3 = this.m;
        if (textureWrap3 == b9nVar.m) {
            return 0;
        }
        int gLEnum4 = textureWrap3 == null ? 0 : textureWrap3.getGLEnum();
        Texture.TextureWrap textureWrap4 = b9nVar.m;
        return gLEnum4 - (textureWrap4 != null ? textureWrap4.getGLEnum() : 0);
    }

    public void c(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.i = t;
        this.j = textureFilter;
        this.k = textureFilter2;
        this.l = textureWrap;
        this.m = textureWrap2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b9n)) {
            return false;
        }
        b9n b9nVar = (b9n) obj;
        return b9nVar.i == this.i && b9nVar.j == this.j && b9nVar.k == this.k && b9nVar.l == this.l && b9nVar.m == this.m;
    }

    public <V extends T> void f(b9n<V> b9nVar) {
        this.i = b9nVar.i;
        this.j = b9nVar.j;
        this.k = b9nVar.k;
        this.l = b9nVar.l;
        this.m = b9nVar.m;
    }

    public int hashCode() {
        T t = this.i;
        long jO = ((((((((((t == null ? 0 : t.i) * 811) + (t == null ? 0 : t.o())) * 811) + (this.j == null ? 0 : r0.getGLEnum())) * 811) + (this.k == null ? 0 : r0.getGLEnum())) * 811) + (this.l == null ? 0 : r0.getGLEnum())) * 811) + (this.m != null ? r8.getGLEnum() : 0);
        return (int) ((jO >> 32) ^ jO);
    }

    public b9n(T t) {
        this(t, null, null, null, null);
    }

    public b9n() {
        this.i = null;
    }
}
