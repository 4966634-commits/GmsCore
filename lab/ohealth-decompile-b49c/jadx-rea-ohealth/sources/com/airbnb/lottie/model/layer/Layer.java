package com.airbnb.lottie.model.layer;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import com.oplus.aiunit.vision.ae0;
import com.oplus.aiunit.vision.ce0;
import com.oplus.aiunit.vision.cy1;
import com.oplus.aiunit.vision.hla;
import com.oplus.aiunit.vision.id0;
import com.oplus.aiunit.vision.ie0;
import com.oplus.aiunit.vision.r64;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.x3b;
import java.util.List;
import java.util.Locale;

/* loaded from: classes9.dex */
public class Layer {
    public final List<r64> a;
    public final x3b b;
    public final String c;
    public final long d;
    public final LayerType e;
    public final long f;

    @Nullable
    public final String g;
    public final List<Mask> h;
    public final ie0 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;

    @Nullable
    public final ae0 q;

    @Nullable
    public final ce0 r;

    @Nullable
    public final id0 s;
    public final List<hla<Float>> t;
    public final MatteType u;
    public final boolean v;

    @Nullable
    public final cy1 w;

    @Nullable
    public final rl6 x;
    public final LBlendMode y;

    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<r64> list, x3b x3bVar, String str, long j, LayerType layerType, long j2, @Nullable String str2, List<Mask> list2, ie0 ie0Var, int i, int i2, int i3, float f, float f2, float f3, float f4, @Nullable ae0 ae0Var, @Nullable ce0 ce0Var, List<hla<Float>> list3, MatteType matteType, @Nullable id0 id0Var, boolean z, @Nullable cy1 cy1Var, @Nullable rl6 rl6Var, LBlendMode lBlendMode) {
        this.a = list;
        this.b = x3bVar;
        this.c = str;
        this.d = j;
        this.e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = ie0Var;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = ae0Var;
        this.r = ce0Var;
        this.t = list3;
        this.u = matteType;
        this.s = id0Var;
        this.v = z;
        this.w = cy1Var;
        this.x = rl6Var;
        this.y = lBlendMode;
    }

    @Nullable
    public LBlendMode a() {
        return this.y;
    }

    @Nullable
    public cy1 b() {
        return this.w;
    }

    public x3b c() {
        return this.b;
    }

    @Nullable
    public rl6 d() {
        return this.x;
    }

    public long e() {
        return this.d;
    }

    public List<hla<Float>> f() {
        return this.t;
    }

    public LayerType g() {
        return this.e;
    }

    public List<Mask> h() {
        return this.h;
    }

    public MatteType i() {
        return this.u;
    }

    public String j() {
        return this.c;
    }

    public long k() {
        return this.f;
    }

    public float l() {
        return this.p;
    }

    public float m() {
        return this.o;
    }

    @Nullable
    public String n() {
        return this.g;
    }

    public List<r64> o() {
        return this.a;
    }

    public int p() {
        return this.l;
    }

    public int q() {
        return this.k;
    }

    public int r() {
        return this.j;
    }

    public float s() {
        return this.n / this.b.e();
    }

    @Nullable
    public ae0 t() {
        return this.q;
    }

    public String toString() {
        return z("");
    }

    @Nullable
    public ce0 u() {
        return this.r;
    }

    @Nullable
    public id0 v() {
        return this.s;
    }

    public float w() {
        return this.m;
    }

    public ie0 x() {
        return this.i;
    }

    public boolean y() {
        return this.v;
    }

    public String z(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(j());
        sb.append("\n");
        Layer layerU = this.b.u(k());
        if (layerU != null) {
            sb.append("\t\tParents: ");
            sb.append(layerU.j());
            Layer layerU2 = this.b.u(layerU.k());
            while (layerU2 != null) {
                sb.append("->");
                sb.append(layerU2.j());
                layerU2 = this.b.u(layerU2.k());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!h().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(h().size());
            sb.append("\n");
        }
        if (r() != 0 && q() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(r()), Integer.valueOf(q()), Integer.valueOf(p())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (r64 r64Var : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(r64Var);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
