package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Matrix4;
import java.nio.ShortBuffer;

/* loaded from: classes9.dex */
public class a4l implements fj1 {

    @Deprecated
    public static Mesh.VertexDataType G = Mesh.VertexDataType.VertexBufferObject;

    @Deprecated
    public static Mesh.VertexDataType H = null;
    public boolean A;
    public final ff3 B;
    public float C;
    public int D;
    public int E;
    public int F;
    public Mesh.VertexDataType i;
    public Mesh j;
    public final float[] k;
    public int l;
    public Texture m;
    public float n;
    public float o;
    public boolean p;
    public final Matrix4 q;
    public final Matrix4 r;
    public final Matrix4 s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public int x;
    public final m8i y;
    public m8i z;

    public a4l() {
        this(1000, null);
    }

    public static m8i h() {
        m8i m8iVar = new m8i("attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projTrans;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main()\n{\n   v_color = a_color;\n   v_color.a = v_color.a * (255.0/254.0);\n   v_texCoords = a_texCoord0;\n   gl_Position =  u_projTrans * a_position;\n}\n", "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP \n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nvoid main()\n{\n  gl_FragColor = v_color * texture2D(u_texture, v_texCoords);\n}");
        if (m8iVar.B()) {
            return m8iVar;
        }
        throw new IllegalArgumentException("Error compiling shader: " + m8iVar.y());
    }

    public void b() {
        if (this.p) {
            throw new IllegalStateException("SpriteBatch.end must be called before begin.");
        }
        this.D = 0;
        ec8.g.A(false);
        m8i m8iVar = this.z;
        if (m8iVar != null) {
            m8iVar.bind();
        } else {
            this.y.bind();
        }
        r();
        this.p = true;
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        m8i m8iVar;
        this.j.dispose();
        if (!this.A || (m8iVar = this.y) == null) {
            return;
        }
        m8iVar.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[LOOP:0: B:12:0x0029->B:14:0x002c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.fj1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(Texture texture, float[] fArr, int i, int i2) {
        int i3;
        int iMin;
        if (!this.p) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        int length = this.k.length;
        if (texture != this.m) {
            s(texture);
        } else {
            i3 = length - this.l;
            if (i3 == 0) {
                o();
            }
            iMin = Math.min(i3, i2);
            System.arraycopy(fArr, i, this.k, this.l, iMin);
            this.l += iMin;
            while (true) {
                i2 -= iMin;
                if (i2 > 0) {
                    return;
                }
                i += iMin;
                o();
                iMin = Math.min(length, i2);
                System.arraycopy(fArr, i, this.k, 0, iMin);
                this.l += iMin;
            }
        }
        i3 = length;
        iMin = Math.min(i3, i2);
        System.arraycopy(fArr, i, this.k, this.l, iMin);
        this.l += iMin;
        while (true) {
            i2 -= iMin;
            if (i2 > 0) {
            }
            i += iMin;
            o();
            iMin = Math.min(length, i2);
            System.arraycopy(fArr, i, this.k, 0, iMin);
            this.l += iMin;
        }
    }

    public void m(Texture texture, float f, float f2, float f3, float f4) {
        if (!this.p) {
            throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
        }
        float[] fArr = this.k;
        if (texture != this.m) {
            s(texture);
        } else if (this.l == fArr.length) {
            o();
        }
        float f5 = f3 + f;
        float f6 = f4 + f2;
        float f7 = this.C;
        int i = this.l;
        fArr[i] = f;
        fArr[i + 1] = f2;
        fArr[i + 2] = f7;
        fArr[i + 3] = 0.0f;
        fArr[i + 4] = 1.0f;
        fArr[i + 5] = f;
        fArr[i + 6] = f6;
        fArr[i + 7] = f7;
        fArr[i + 8] = 0.0f;
        fArr[i + 9] = 0.0f;
        fArr[i + 10] = f5;
        fArr[i + 11] = f6;
        fArr[i + 12] = f7;
        fArr[i + 13] = 1.0f;
        fArr[i + 14] = 0.0f;
        fArr[i + 15] = f5;
        fArr[i + 16] = f2;
        fArr[i + 17] = f7;
        fArr[i + 18] = 1.0f;
        fArr[i + 19] = 1.0f;
        this.l = i + 20;
    }

    public void n() {
        if (!this.p) {
            throw new IllegalStateException("SpriteBatch.begin must be called before end.");
        }
        if (this.l > 0) {
            o();
        }
        this.m = null;
        this.p = false;
        bb8 bb8Var = ec8.g;
        bb8Var.A(true);
        if (p()) {
            bb8Var.W(3042);
        }
    }

    public void o() {
        int i = this.l;
        if (i == 0) {
            return;
        }
        this.D++;
        this.E++;
        int i2 = i / 20;
        if (i2 > this.F) {
            this.F = i2;
        }
        int i3 = i2 * 6;
        this.m.bind();
        Mesh mesh = this.j;
        mesh.C(this.k, 0, this.l);
        if (this.i == Mesh.VertexDataType.VertexArray) {
            ShortBuffer shortBufferS = mesh.s(true);
            shortBufferS.position(0);
            shortBufferS.limit(i3);
        }
        if (this.t) {
            ec8.g.W(3042);
        } else {
            ec8.g.a(3042);
            int i4 = this.u;
            if (i4 != -1) {
                ec8.g.b0(i4, this.v, this.w, this.x);
            }
        }
        m8i m8iVar = this.z;
        if (m8iVar == null) {
            m8iVar = this.y;
        }
        mesh.z(m8iVar, 4, 0, i3);
        this.l = 0;
    }

    public boolean p() {
        return !this.t;
    }

    public void q(Matrix4 matrix4) {
        if (this.p) {
            o();
        }
        this.r.set(matrix4);
        if (this.p) {
            r();
        }
    }

    public void r() {
        this.s.set(this.r).mul(this.q);
        m8i m8iVar = this.z;
        if (m8iVar != null) {
            m8iVar.F("u_projTrans", this.s);
            this.z.H("u_texture", 0);
        } else {
            this.y.F("u_projTrans", this.s);
            this.y.H("u_texture", 0);
        }
    }

    public void s(Texture texture) {
        o();
        this.m = texture;
        this.n = 1.0f / texture.D();
        this.o = 1.0f / texture.A();
    }

    public a4l(int i, m8i m8iVar) {
        this.l = 0;
        this.m = null;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = false;
        this.q = new Matrix4();
        Matrix4 matrix4 = new Matrix4();
        this.r = matrix4;
        this.s = new Matrix4();
        this.t = false;
        this.u = 770;
        this.v = 771;
        this.w = 770;
        this.x = 771;
        this.z = null;
        this.B = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
        this.C = ff3.j;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        if (i > 8191) {
            throw new IllegalArgumentException("Can't have more than 8191 sprites per batch: " + i);
        }
        Mesh.VertexDataType vertexDataType = ec8.i != null ? Mesh.VertexDataType.VertexBufferObjectWithVAO : G;
        Mesh.VertexDataType vertexDataType2 = H;
        vertexDataType = vertexDataType2 != null ? vertexDataType2 : vertexDataType;
        this.i = vertexDataType;
        int i2 = i * 6;
        this.j = new Mesh(this.i, false, i * 4, i2, new cco(1, 2, "a_position"), new cco(4, 4, "a_color"), new cco(16, 2, "a_texCoord0"));
        matrix4.setToOrtho2D(0.0f, 0.0f, ec8.b.getWidth(), ec8.b.getHeight());
        this.k = new float[i * 20];
        short[] sArr = new short[i2];
        int i3 = 0;
        short s = 0;
        while (i3 < i2) {
            sArr[i3] = s;
            sArr[i3 + 1] = (short) (s + 1);
            short s2 = (short) (s + 2);
            sArr[i3 + 2] = s2;
            sArr[i3 + 3] = s2;
            sArr[i3 + 4] = (short) (s + 3);
            sArr[i3 + 5] = s;
            i3 += 6;
            s = (short) (s + 4);
        }
        this.j.B(sArr);
        if (m8iVar == null) {
            this.y = h();
            this.A = true;
        } else {
            this.y = m8iVar;
        }
        if (vertexDataType != Mesh.VertexDataType.VertexArray) {
            this.j.r().bind();
            this.j.r().unbind();
        }
    }
}
