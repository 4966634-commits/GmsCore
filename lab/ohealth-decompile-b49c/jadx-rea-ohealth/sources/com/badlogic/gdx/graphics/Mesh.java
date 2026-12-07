package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.oplus.aiunit.vision.a6a;
import com.oplus.aiunit.vision.b6a;
import com.oplus.aiunit.vision.bco;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.cco;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.dc6;
import com.oplus.aiunit.vision.dco;
import com.oplus.aiunit.vision.ec8;
import com.oplus.aiunit.vision.eco;
import com.oplus.aiunit.vision.fco;
import com.oplus.aiunit.vision.gco;
import com.oplus.aiunit.vision.hco;
import com.oplus.aiunit.vision.m8i;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.UShort;

/* loaded from: classes9.dex */
public class Mesh implements dc6 {
    public static final Map<Application, bn0<Mesh>> o = new HashMap();
    public final hco i;
    public final d6a j;
    public boolean k;
    public final boolean l;
    public boolean m;
    public final Vector3 n;

    public enum VertexDataType {
        VertexArray,
        VertexBufferObject,
        VertexBufferObjectSubData,
        VertexBufferObjectWithVAO
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VertexDataType.values().length];
            a = iArr;
            try {
                iArr[VertexDataType.VertexBufferObject.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VertexDataType.VertexBufferObjectSubData.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[VertexDataType.VertexBufferObjectWithVAO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[VertexDataType.VertexArray.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Mesh(boolean z, int i, int i2, cco... ccoVarArr) {
        this.k = true;
        this.m = false;
        this.n = new Vector3();
        this.i = y(z, i, new dco(ccoVarArr));
        this.j = new b6a(z, i2);
        this.l = false;
        b(ec8.a, this);
    }

    public static void b(Application application, Mesh mesh) {
        Map<Application, bn0<Mesh>> map = o;
        bn0<Mesh> bn0Var = map.get(application);
        if (bn0Var == null) {
            bn0Var = new bn0<>();
        }
        bn0Var.a(mesh);
        map.put(application, bn0Var);
    }

    public static void o(Application application) {
        o.remove(application);
    }

    public static String t() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed meshes/app: { ");
        Iterator<Application> it = o.keySet().iterator();
        while (it.hasNext()) {
            sb.append(o.get(it.next()).j);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void x(Application application) {
        bn0<Mesh> bn0Var = o.get(application);
        if (bn0Var == null) {
            return;
        }
        for (int i = 0; i < bn0Var.j; i++) {
            bn0Var.get(i).i.invalidate();
            bn0Var.get(i).j.invalidate();
        }
    }

    public void A(m8i m8iVar, int i, int i2, int i3, boolean z) {
        if (i3 == 0) {
            return;
        }
        if (z) {
            h(m8iVar);
        }
        if (this.l) {
            if (this.j.j() > 0) {
                ShortBuffer shortBufferA = this.j.a(false);
                int iPosition = shortBufferA.position();
                shortBufferA.limit();
                shortBufferA.position(i2);
                ec8.h.k(i, i3, 5123, shortBufferA);
                shortBufferA.position(iPosition);
            } else {
                ec8.h.S(i, i2, i3);
            }
        } else {
            if (this.m) {
                throw null;
            }
            if (this.j.j() <= 0) {
                ec8.h.S(i, i2, i3);
            } else {
                if (i3 + i2 > this.j.f()) {
                    throw new GdxRuntimeException("Mesh attempting to access memory outside of the index buffer (count: " + i3 + ", offset: " + i2 + ", max: " + this.j.f() + ")");
                }
                ec8.h.O(i, i3, 5123, i2 * 2);
            }
        }
        if (z) {
            D(m8iVar);
        }
    }

    public Mesh B(short[] sArr) {
        this.j.e(sArr, 0, sArr.length);
        return this;
    }

    public Mesh C(float[] fArr, int i, int i2) {
        this.i.l(fArr, i, i2);
        return this;
    }

    public void D(m8i m8iVar) {
        E(m8iVar, null, null);
    }

    public void E(m8i m8iVar, int[] iArr, int[] iArr2) {
        this.i.k(m8iVar, iArr);
        if (this.j.j() > 0) {
            this.j.unbind();
        }
    }

    public int c() {
        return this.i.c();
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        Map<Application, bn0<Mesh>> map = o;
        if (map.get(ec8.a) != null) {
            map.get(ec8.a).j(this, true);
        }
        this.i.dispose();
        this.j.dispose();
    }

    public void h(m8i m8iVar) {
        m(m8iVar, null, null);
    }

    public int j() {
        return this.j.j();
    }

    public void m(m8i m8iVar, int[] iArr, int[] iArr2) {
        this.i.d(m8iVar, iArr);
        if (this.j.j() > 0) {
            this.j.bind();
        }
    }

    public BoundingBox n(BoundingBox boundingBox, int i, int i2) {
        return p(boundingBox.inf(), i, i2);
    }

    public BoundingBox p(BoundingBox boundingBox, int i, int i2) {
        return q(boundingBox, i, i2, null);
    }

    public BoundingBox q(BoundingBox boundingBox, int i, int i2, Matrix4 matrix4) {
        int i3;
        int iJ = j();
        int iC = c();
        if (iJ != 0) {
            iC = iJ;
        }
        if (i < 0 || i2 < 1 || (i3 = i + i2) > iC) {
            throw new GdxRuntimeException("Invalid part specified ( offset=" + i + ", count=" + i2 + ", max=" + iC + " )");
        }
        FloatBuffer floatBufferA = this.i.a(false);
        ShortBuffer shortBufferA = this.j.a(false);
        cco ccoVarU = u(1);
        int i4 = ccoVarU.e / 4;
        int i5 = this.i.getAttributes().j / 4;
        int i6 = ccoVarU.b;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    if (iJ > 0) {
                        while (i < i3) {
                            int i7 = ((shortBufferA.get(i) & UShort.MAX_VALUE) * i5) + i4;
                            this.n.set(floatBufferA.get(i7), floatBufferA.get(i7 + 1), floatBufferA.get(i7 + 2));
                            if (matrix4 != null) {
                                this.n.mul(matrix4);
                            }
                            boundingBox.ext(this.n);
                            i++;
                        }
                    } else {
                        while (i < i3) {
                            int i8 = (i * i5) + i4;
                            this.n.set(floatBufferA.get(i8), floatBufferA.get(i8 + 1), floatBufferA.get(i8 + 2));
                            if (matrix4 != null) {
                                this.n.mul(matrix4);
                            }
                            boundingBox.ext(this.n);
                            i++;
                        }
                    }
                }
            } else if (iJ > 0) {
                while (i < i3) {
                    int i9 = ((shortBufferA.get(i) & UShort.MAX_VALUE) * i5) + i4;
                    this.n.set(floatBufferA.get(i9), floatBufferA.get(i9 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.n.mul(matrix4);
                    }
                    boundingBox.ext(this.n);
                    i++;
                }
            } else {
                while (i < i3) {
                    int i10 = (i * i5) + i4;
                    this.n.set(floatBufferA.get(i10), floatBufferA.get(i10 + 1), 0.0f);
                    if (matrix4 != null) {
                        this.n.mul(matrix4);
                    }
                    boundingBox.ext(this.n);
                    i++;
                }
            }
        } else if (iJ > 0) {
            while (i < i3) {
                this.n.set(floatBufferA.get(((shortBufferA.get(i) & UShort.MAX_VALUE) * i5) + i4), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.n.mul(matrix4);
                }
                boundingBox.ext(this.n);
                i++;
            }
        } else {
            while (i < i3) {
                this.n.set(floatBufferA.get((i * i5) + i4), 0.0f, 0.0f);
                if (matrix4 != null) {
                    this.n.mul(matrix4);
                }
                boundingBox.ext(this.n);
                i++;
            }
        }
        return boundingBox;
    }

    public d6a r() {
        return this.j;
    }

    public ShortBuffer s(boolean z) {
        return this.j.a(z);
    }

    public cco u(int i) {
        dco attributes = this.i.getAttributes();
        int size = attributes.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (attributes.f(i2).a == i) {
                return attributes.f(i2);
            }
        }
        return null;
    }

    public dco v() {
        return this.i.getAttributes();
    }

    public FloatBuffer w(boolean z) {
        return this.i.a(z);
    }

    public final hco y(boolean z, int i, dco dcoVar) {
        return ec8.i != null ? new gco(z, i, dcoVar) : new eco(z, i, dcoVar);
    }

    public void z(m8i m8iVar, int i, int i2, int i3) {
        A(m8iVar, i, i2, i3, this.k);
    }

    public Mesh(boolean z, int i, int i2, dco dcoVar) {
        this.k = true;
        this.m = false;
        this.n = new Vector3();
        this.i = y(z, i, dcoVar);
        this.j = new b6a(z, i2);
        this.l = false;
        b(ec8.a, this);
    }

    public Mesh(VertexDataType vertexDataType, boolean z, int i, int i2, cco... ccoVarArr) {
        this(vertexDataType, z, i, i2, new dco(ccoVarArr));
    }

    public Mesh(VertexDataType vertexDataType, boolean z, int i, int i2, dco dcoVar) {
        this.k = true;
        this.m = false;
        this.n = new Vector3();
        int i3 = a.a[vertexDataType.ordinal()];
        if (i3 == 1) {
            this.i = new eco(z, i, dcoVar);
            this.j = new b6a(z, i2);
            this.l = false;
        } else if (i3 == 2) {
            this.i = new fco(z, i, dcoVar);
            this.j = new c6a(z, i2);
            this.l = false;
        } else if (i3 != 3) {
            this.i = new bco(i, dcoVar);
            this.j = new a6a(i2);
            this.l = true;
        } else {
            this.i = new gco(z, i, dcoVar);
            this.j = new c6a(z, i2);
            this.l = false;
        }
        b(ec8.a, this);
    }
}
