package com.badlogic.gdx.graphics;

import com.badlogic.gdx.graphics.g2d.Gdx2DPixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.ff3;
import com.oplus.aiunit.vision.rm7;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class Pixmap implements dc6 {
    public final Gdx2DPixmap k;
    public boolean m;
    public Blending i = Blending.SourceOver;
    public Filter j = Filter.BiLinear;
    public int l = 0;

    public enum Blending {
        None,
        SourceOver
    }

    public enum Filter {
        NearestNeighbour,
        BiLinear
    }

    public enum Format {
        Alpha,
        Intensity,
        LuminanceAlpha,
        RGB565,
        RGBA4444,
        RGB888,
        RGBA8888;

        public static Format fromGdx2DPixmapFormat(int i) {
            if (i == 1) {
                return Alpha;
            }
            if (i == 2) {
                return LuminanceAlpha;
            }
            if (i == 5) {
                return RGB565;
            }
            if (i == 6) {
                return RGBA4444;
            }
            if (i == 3) {
                return RGB888;
            }
            if (i == 4) {
                return RGBA8888;
            }
            throw new GdxRuntimeException("Unknown Gdx2DPixmap Format: " + i);
        }

        public static int toGdx2DPixmapFormat(Format format) {
            if (format == Alpha || format == Intensity) {
                return 1;
            }
            if (format == LuminanceAlpha) {
                return 2;
            }
            if (format == RGB565) {
                return 5;
            }
            if (format == RGBA4444) {
                return 6;
            }
            if (format == RGB888) {
                return 3;
            }
            if (format == RGBA8888) {
                return 4;
            }
            throw new GdxRuntimeException("Unknown Format: " + format);
        }

        public static int toGlFormat(Format format) {
            return Gdx2DPixmap.x(toGdx2DPixmapFormat(format));
        }

        public static int toGlType(Format format) {
            return Gdx2DPixmap.y(toGdx2DPixmapFormat(format));
        }
    }

    public Pixmap(int i, int i2, Format format) {
        this.k = new Gdx2DPixmap(i, i2, Format.toGdx2DPixmapFormat(format));
        v(0.0f, 0.0f, 0.0f, 0.0f);
        m();
    }

    public void b(Pixmap pixmap, int i, int i2, int i3, int i4, int i5, int i6) {
        this.k.m(pixmap.k, i3, i4, i, i2, i5, i6);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        if (this.m) {
            ec8.a.error("Pixmap", "Pixmap already disposed!");
        } else {
            this.k.dispose();
            this.m = true;
        }
    }

    public void h(Pixmap pixmap, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.k.n(pixmap.k, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public void m() {
        this.k.b(this.l);
    }

    public Format n() {
        return Format.fromGdx2DPixmapFormat(this.k.o());
    }

    public int o() {
        return this.k.q();
    }

    public int p() {
        return this.k.r();
    }

    public int q() {
        return this.k.s();
    }

    public int r() {
        return this.k.t();
    }

    public ByteBuffer s() {
        if (this.m) {
            throw new GdxRuntimeException("Pixmap already disposed");
        }
        return this.k.u();
    }

    public int t() {
        return this.k.v();
    }

    public void u(Blending blending) {
        this.i = blending;
        this.k.w(blending == Blending.None ? 0 : 1);
    }

    public void v(float f, float f2, float f3, float f4) {
        this.l = ff3.b(f, f2, f3, f4);
    }

    public Pixmap(rm7 rm7Var) {
        try {
            byte[] bArrN = rm7Var.n();
            this.k = new Gdx2DPixmap(bArrN, 0, bArrN.length, 0);
        } catch (Exception e) {
            throw new GdxRuntimeException("Couldn't load file: " + rm7Var, e);
        }
    }
}
