package com.oplus.aiunit.vision;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.i;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes9.dex */
public class m8i implements dc6 {
    public static boolean C = true;
    public static String D = "";
    public static String E = "";
    public static final com.badlogic.gdx.utils.i<Application, bn0<m8i>> F = new com.badlogic.gdx.utils.i<>();
    public static final IntBuffer G = BufferUtils.f(1);
    public boolean j;
    public String[] n;
    public String[] r;
    public int s;
    public int t;
    public int u;
    public final FloatBuffer v;
    public final String w;
    public final String x;
    public boolean y;
    public String i = "";
    public final com.badlogic.gdx.utils.h<String> k = new com.badlogic.gdx.utils.h<>();
    public final com.badlogic.gdx.utils.h<String> l = new com.badlogic.gdx.utils.h<>();
    public final com.badlogic.gdx.utils.h<String> m = new com.badlogic.gdx.utils.h<>();
    public final com.badlogic.gdx.utils.h<String> o = new com.badlogic.gdx.utils.h<>();
    public final com.badlogic.gdx.utils.h<String> p = new com.badlogic.gdx.utils.h<>();
    public final com.badlogic.gdx.utils.h<String> q = new com.badlogic.gdx.utils.h<>();
    public int z = 0;
    public IntBuffer A = BufferUtils.f(1);
    public IntBuffer B = BufferUtils.f(1);

    public m8i(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("vertex shader must not be null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("fragment shader must not be null");
        }
        String str3 = D;
        if (str3 != null && str3.length() > 0) {
            str = D + str;
        }
        String str4 = E;
        if (str4 != null && str4.length() > 0) {
            str2 = E + str2;
        }
        this.w = str;
        this.x = str2;
        this.v = BufferUtils.e(16);
        n(str, str2);
        if (B()) {
            t();
            w();
            b(ec8.a, this);
        }
    }

    public static void A(Application application) {
        bn0<m8i> bn0VarD;
        if (ec8.h == null || (bn0VarD = F.d(application)) == null) {
            return;
        }
        for (int i = 0; i < bn0VarD.j; i++) {
            bn0VarD.get(i).y = true;
            bn0VarD.get(i).h();
        }
    }

    public static void m(Application application) {
        F.l(application);
    }

    public static String z() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed shaders/app: { ");
        i.c<Application> it = F.g().iterator();
        while (it.hasNext()) {
            sb.append(F.d(it.next()).j);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public boolean B() {
        return this.j;
    }

    public final int C(int i) {
        bb8 bb8Var = ec8.h;
        if (i == -1) {
            return -1;
        }
        bb8Var.V(i, this.t);
        bb8Var.V(i, this.u);
        bb8Var.M(i);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
        bb8Var.o(i, 35714, intBufferAsIntBuffer);
        if (intBufferAsIntBuffer.get(0) != 0) {
            return i;
        }
        this.i = ec8.h.T(i);
        return -1;
    }

    public final int D(int i, String str) {
        bb8 bb8Var = ec8.h;
        IntBuffer intBufferF = BufferUtils.f(1);
        int iF0 = bb8Var.f0(i);
        if (iF0 == 0) {
            return -1;
        }
        bb8Var.D(iF0, str);
        bb8Var.v(iF0);
        bb8Var.R(iF0, 35713, intBufferF);
        if (intBufferF.get(0) != 0) {
            return iF0;
        }
        String strB = bb8Var.B(iF0);
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append(i == 35633 ? "Vertex shader\n" : "Fragment shader:\n");
        this.i = sb.toString();
        this.i += strB;
        return -1;
    }

    public void E(int i, Matrix4 matrix4, boolean z) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.C(i, 1, z, matrix4.val, 0);
    }

    public void F(String str, Matrix4 matrix4) {
        G(str, matrix4, false);
    }

    public void G(String str, Matrix4 matrix4, boolean z) {
        E(u(str), matrix4, z);
    }

    public void H(String str, int i) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.J(u(str), i);
    }

    public void I(int i, int i2, int i3, boolean z, int i4, int i5) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.G(i, i2, i3, z, i4, i5);
    }

    public void J(int i, int i2, int i3, boolean z, int i4, Buffer buffer) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.a0(i, i2, i3, z, i4, buffer);
    }

    public final void b(Application application, m8i m8iVar) {
        com.badlogic.gdx.utils.i<Application, bn0<m8i>> iVar = F;
        bn0<m8i> bn0VarD = iVar.d(application);
        if (bn0VarD == null) {
            bn0VarD = new bn0<>();
        }
        bn0VarD.a(m8iVar);
        iVar.j(application, bn0VarD);
    }

    public void bind() {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.d(this.s);
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        bb8 bb8Var = ec8.h;
        bb8Var.d(0);
        bb8Var.U(this.t);
        bb8Var.U(this.u);
        bb8Var.Q(this.s);
        com.badlogic.gdx.utils.i<Application, bn0<m8i>> iVar = F;
        if (iVar.d(ec8.a) != null) {
            iVar.d(ec8.a).j(this, true);
        }
    }

    public final void h() {
        if (this.y) {
            n(this.w, this.x);
            this.y = false;
        }
    }

    public final void n(String str, String str2) {
        this.t = D(35633, str);
        int iD = D(35632, str2);
        this.u = iD;
        if (this.t == -1 || iD == -1) {
            this.j = false;
            return;
        }
        int iC = C(o());
        this.s = iC;
        if (iC == -1) {
            this.j = false;
        } else {
            this.j = true;
        }
    }

    public int o() {
        int iX = ec8.h.X();
        if (iX != 0) {
            return iX;
        }
        return -1;
    }

    public void p(int i) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.N(i);
    }

    public void q(String str) {
        bb8 bb8Var = ec8.h;
        h();
        int iS = s(str);
        if (iS == -1) {
            return;
        }
        bb8Var.N(iS);
    }

    public void r(int i) {
        bb8 bb8Var = ec8.h;
        h();
        bb8Var.m(i);
    }

    public final int s(String str) {
        bb8 bb8Var = ec8.h;
        int iD = this.o.d(str, -2);
        if (iD != -2) {
            return iD;
        }
        int iD0 = bb8Var.d0(this.s, str);
        this.o.i(str, iD0);
        return iD0;
    }

    public final void t() {
        this.A.clear();
        ec8.h.o(this.s, 35721, this.A);
        int i = this.A.get(0);
        this.r = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.A.clear();
            this.A.put(0, 1);
            this.B.clear();
            String strI = ec8.h.I(this.s, i2, this.A, this.B);
            this.o.i(strI, ec8.h.d0(this.s, strI));
            this.p.i(strI, this.B.get(0));
            this.q.i(strI, this.A.get(0));
            this.r[i2] = strI;
        }
    }

    public final int u(String str) {
        return v(str, C);
    }

    public int v(String str, boolean z) {
        int iD = this.k.d(str, -2);
        if (iD == -2) {
            iD = ec8.h.z(this.s, str);
            if (iD == -1 && z) {
                if (!this.j) {
                    throw new IllegalStateException("An attempted fetch uniform from uncompiled shader \n" + y());
                }
                throw new IllegalArgumentException("No uniform with name '" + str + "' in shader");
            }
            this.k.i(str, iD);
        }
        return iD;
    }

    public final void w() {
        this.A.clear();
        ec8.h.o(this.s, 35718, this.A);
        int i = this.A.get(0);
        this.n = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.A.clear();
            this.A.put(0, 1);
            this.B.clear();
            String strE = ec8.h.E(this.s, i2, this.A, this.B);
            this.k.i(strE, ec8.h.z(this.s, strE));
            this.l.i(strE, this.B.get(0));
            this.m.i(strE, this.A.get(0));
            this.n[i2] = strE;
        }
    }

    public int x(String str) {
        return this.o.d(str, -1);
    }

    public String y() {
        if (!this.j) {
            return this.i;
        }
        String strT = ec8.h.T(this.s);
        this.i = strT;
        return strT;
    }
}
