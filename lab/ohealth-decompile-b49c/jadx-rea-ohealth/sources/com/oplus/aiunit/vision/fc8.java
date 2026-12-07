package com.oplus.aiunit.vision;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes9.dex */
public class fc8 implements GLSurfaceView.EGLConfigChooser {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int[] i = new int[1];
    public final int[] h = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    public fc8(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        int i;
        EGLConfig[] eGLConfigArr2 = eGLConfigArr;
        int length = eGLConfigArr2.length;
        EGLConfig eGLConfig = null;
        EGLConfig eGLConfig2 = null;
        EGLConfig eGLConfig3 = null;
        int i2 = 0;
        while (i2 < length) {
            EGLConfig eGLConfig4 = eGLConfigArr2[i2];
            int iB = b(egl10, eGLDisplay, eGLConfig4, 12325, 0);
            int iB2 = b(egl10, eGLDisplay, eGLConfig4, 12326, 0);
            if (iB < this.e || iB2 < this.f) {
                i = length;
            } else {
                int iB3 = b(egl10, eGLDisplay, eGLConfig4, 12324, 0);
                int iB4 = b(egl10, eGLDisplay, eGLConfig4, 12323, 0);
                int iB5 = b(egl10, eGLDisplay, eGLConfig4, 12322, 0);
                int iB6 = b(egl10, eGLDisplay, eGLConfig4, 12321, 0);
                if (eGLConfig == null && iB3 == 5 && iB4 == 6 && iB5 == 5 && iB6 == 0) {
                    eGLConfig = eGLConfig4;
                }
                if (eGLConfig2 == null && iB3 == this.a && iB4 == this.b && iB5 == this.c && iB6 == this.d) {
                    eGLConfig2 = eGLConfig4;
                    if (this.g == 0) {
                        break;
                    }
                }
                int iB7 = b(egl10, eGLDisplay, eGLConfig4, 12338, 0);
                int iB8 = b(egl10, eGLDisplay, eGLConfig4, 12337, 0);
                if (eGLConfig3 == null && iB7 == 1 && iB8 >= this.g && iB3 == this.a && iB4 == this.b && iB5 == this.c && iB6 == this.d) {
                    i = length;
                } else {
                    int iB9 = b(egl10, eGLDisplay, eGLConfig4, 12512, 0);
                    i = length;
                    int iB10 = b(egl10, eGLDisplay, eGLConfig4, 12513, 0);
                    if (eGLConfig3 != null || iB9 != 1 || iB10 < this.g || iB3 != this.a || iB4 != this.b || iB5 != this.c || iB6 != this.d) {
                    }
                }
                eGLConfig3 = eGLConfig4;
            }
            i2++;
            eGLConfigArr2 = eGLConfigArr;
            length = i;
        }
        return eGLConfig3 != null ? eGLConfig3 : eGLConfig2 != null ? eGLConfig2 : eGLConfig;
    }

    public final int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i, int i2) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.i) ? this.i[0] : i2;
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplay, this.h, null, 0, iArr);
        int i = iArr[0];
        if (i <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i];
        egl10.eglChooseConfig(eGLDisplay, this.h, eGLConfigArr, i, iArr);
        return a(egl10, eGLDisplay, eGLConfigArr);
    }
}
