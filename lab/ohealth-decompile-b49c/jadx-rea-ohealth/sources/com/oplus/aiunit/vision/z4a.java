package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public class z4a implements a5a {
    public final int a;
    public final Mesh b;
    public m8i c;
    public boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final Matrix4 j;
    public final float[] k;
    public final String[] l;

    public z4a(int i, boolean z, boolean z2, int i2) {
        this(i, z, z2, i2, b(z, z2, i2));
        this.d = true;
    }

    public static m8i b(boolean z, boolean z2, int i) {
        m8i m8iVar = new m8i(d(z, z2, i), c(z, z2, i));
        if (m8iVar.B()) {
            return m8iVar;
        }
        throw new GdxRuntimeException("Error compiling shader: " + m8iVar.y());
    }

    public static String c(boolean z, boolean z2, int i) {
        String str = z2 ? "#ifdef GL_ES\nprecision mediump float;\n#endif\nvarying vec4 v_col;\n" : "#ifdef GL_ES\nprecision mediump float;\n#endif\n";
        for (int i2 = 0; i2 < i; i2++) {
            str = (str + "varying vec2 v_tex" + i2 + ";\n") + "uniform sampler2D u_sampler" + i2 + ";\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("void main() {\n   gl_FragColor = ");
        sb.append(z2 ? "v_col" : "vec4(1, 1, 1, 1)");
        String string = sb.toString();
        if (i > 0) {
            string = string + " * ";
        }
        for (int i3 = 0; i3 < i; i3++) {
            string = i3 == i - 1 ? string + " texture2D(u_sampler" + i3 + ",  v_tex" + i3 + ")" : string + " texture2D(u_sampler" + i3 + ",  v_tex" + i3 + ") *";
        }
        return string + ";\n}";
    }

    public static String d(boolean z, boolean z2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("attribute vec4 a_position;\n");
        sb.append(z ? "attribute vec3 a_normal;\n" : "");
        sb.append(z2 ? "attribute vec4 a_color;\n" : "");
        String string = sb.toString();
        for (int i2 = 0; i2 < i; i2++) {
            string = string + "attribute vec2 a_texCoord" + i2 + ";\n";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append("uniform mat4 u_projModelView;\n");
        sb2.append(z2 ? "varying vec4 v_col;\n" : "");
        String string2 = sb2.toString();
        for (int i3 = 0; i3 < i; i3++) {
            string2 = string2 + "varying vec2 v_tex" + i3 + ";\n";
        }
        String str = string2 + "void main() {\n   gl_Position = u_projModelView * a_position;\n";
        if (z2) {
            str = str + "   v_col = a_color;\n   v_col.a *= 255.0 / 254.0;\n";
        }
        for (int i4 = 0; i4 < i; i4++) {
            str = str + "   v_tex" + i4 + " = a_texCoord" + i4 + ";\n";
        }
        return str + "   gl_PointSize = 1.0;\n}\n";
    }

    public final cco[] a(boolean z, boolean z2, int i) {
        bn0 bn0Var = new bn0();
        bn0Var.a(new cco(1, 3, "a_position"));
        if (z) {
            bn0Var.a(new cco(8, 3, "a_normal"));
        }
        if (z2) {
            bn0Var.a(new cco(4, 4, "a_color"));
        }
        for (int i2 = 0; i2 < i; i2++) {
            bn0Var.a(new cco(16, 2, "a_texCoord" + i2));
        }
        cco[] ccoVarArr = new cco[bn0Var.j];
        for (int i3 = 0; i3 < bn0Var.j; i3++) {
            ccoVarArr[i3] = (cco) bn0Var.get(i3);
        }
        return ccoVarArr;
    }

    @Override // com.oplus.aiunit.vision.a5a
    public void dispose() {
        m8i m8iVar;
        if (this.d && (m8iVar = this.c) != null) {
            m8iVar.dispose();
        }
        this.b.dispose();
    }

    public z4a(int i, boolean z, boolean z2, int i2, m8i m8iVar) {
        this.j = new Matrix4();
        this.a = i;
        this.e = i2;
        this.c = m8iVar;
        Mesh mesh = new Mesh(false, i, 0, a(z, z2, i2));
        this.b = mesh;
        this.k = new float[i * (mesh.v().j / 4)];
        this.f = mesh.v().j / 4;
        this.g = mesh.u(8) != null ? mesh.u(8).e / 4 : 0;
        this.h = mesh.u(4) != null ? mesh.u(4).e / 4 : 0;
        this.i = mesh.u(16) != null ? mesh.u(16).e / 4 : 0;
        this.l = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.l[i3] = "u_sampler" + i3;
        }
    }
}
