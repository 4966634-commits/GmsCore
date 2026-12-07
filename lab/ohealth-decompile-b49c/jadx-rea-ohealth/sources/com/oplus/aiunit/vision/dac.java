package com.oplus.aiunit.vision;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public class dac {
    public static boolean a = true;

    public static void a(int i, Pixmap pixmap, int i2, int i3) {
        if (!a) {
            b(i, pixmap, i2, i3);
        } else if (ec8.a.getType() == Application.ApplicationType.Android || ec8.a.getType() == Application.ApplicationType.WebGL || ec8.a.getType() == Application.ApplicationType.iOS) {
            d(i, pixmap);
        } else {
            c(i, pixmap, i2, i3);
        }
    }

    public static void b(int i, Pixmap pixmap, int i2, int i3) {
        ec8.g.t(i, 0, pixmap.p(), pixmap.t(), pixmap.r(), 0, pixmap.o(), pixmap.q(), pixmap.s());
        if (ec8.h == null && i2 != i3) {
            throw new GdxRuntimeException("texture width and height must be square when using mipmapping.");
        }
        Pixmap pixmap2 = pixmap;
        int iT = pixmap.t() / 2;
        int iR = pixmap.r() / 2;
        int i4 = 1;
        while (iT > 0 && iR > 0) {
            Pixmap pixmap3 = new Pixmap(iT, iR, pixmap2.n());
            pixmap3.u(Pixmap.Blending.None);
            pixmap3.h(pixmap2, 0, 0, pixmap2.t(), pixmap2.r(), 0, 0, iT, iR);
            if (i4 > 1) {
                pixmap2.dispose();
            }
            int i5 = i4;
            ec8.g.t(i, i5, pixmap3.p(), pixmap3.t(), pixmap3.r(), 0, pixmap3.o(), pixmap3.q(), pixmap3.s());
            iT = pixmap3.t() / 2;
            int i6 = i5 + 1;
            iR = pixmap3.r() / 2;
            i4 = i6;
            pixmap2 = pixmap3;
        }
    }

    public static void c(int i, Pixmap pixmap, int i2, int i3) {
        if (!ec8.b.a("GL_ARB_framebuffer_object") && !ec8.b.a("GL_EXT_framebuffer_object") && !ec8.h.getClass().getName().equals("com.badlogic.gdx.backends.lwjgl3.Lwjgl3GLES20") && ec8.i == null) {
            b(i, pixmap, i2, i3);
        } else {
            ec8.g.t(i, 0, pixmap.p(), pixmap.t(), pixmap.r(), 0, pixmap.o(), pixmap.q(), pixmap.s());
            ec8.h.L(i);
        }
    }

    public static void d(int i, Pixmap pixmap) {
        ec8.g.t(i, 0, pixmap.p(), pixmap.t(), pixmap.r(), 0, pixmap.o(), pixmap.q(), pixmap.s());
        ec8.h.L(i);
    }
}
