package com.oplus.anim.model.layer;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.be0;
import com.oplus.aiunit.vision.by1;
import com.oplus.aiunit.vision.et6;
import com.oplus.aiunit.vision.gla;
import com.oplus.aiunit.vision.hd0;
import com.oplus.aiunit.vision.he0;
import com.oplus.aiunit.vision.q64;
import com.oplus.aiunit.vision.ql6;
import com.oplus.aiunit.vision.zd0;
import com.oplus.anim.model.content.Mask;
import java.util.List;
import java.util.Locale;

/* loaded from: classes7.dex */
public class Layer {
    public final List<q64> a;
    public final et6 b;
    public final String c;
    public final long d;
    public final LayerType e;
    public final long f;

    @Nullable
    public final String g;
    public final List<Mask> h;
    public final he0 i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;

    @Nullable
    public final zd0 q;

    @Nullable
    public final be0 r;

    @Nullable
    public final hd0 s;
    public final List<gla<Float>> t;
    public final MatteType u;
    public final boolean v;

    @Nullable
    public final by1 w;

    @Nullable
    public final ql6 x;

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

    public Layer(List<q64> list, et6 et6Var, String str, long j, LayerType layerType, long j2, @Nullable String str2, List<Mask> list2, he0 he0Var, int i, int i2, int i3, float f, float f2, float f3, float f4, @Nullable zd0 zd0Var, @Nullable be0 be0Var, List<gla<Float>> list3, MatteType matteType, @Nullable hd0 hd0Var, boolean z, @Nullable by1 by1Var, @Nullable ql6 ql6Var) {
        this.a = list;
        this.b = et6Var;
        this.c = str;
        this.d = j;
        this.e = layerType;
        this.f = j2;
        this.g = str2;
        this.h = list2;
        this.i = he0Var;
        this.j = i;
        this.k = i2;
        this.l = i3;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = zd0Var;
        this.r = be0Var;
        this.t = list3;
        this.u = matteType;
        this.s = hd0Var;
        this.v = z;
        this.w = by1Var;
        this.x = ql6Var;
    }

    @Nullable
    public by1 a() {
        return this.w;
    }

    public et6 b() {
        return this.b;
    }

    @Nullable
    public ql6 c() {
        return this.x;
    }

    public long d() {
        return this.d;
    }

    public List<gla<Float>> e() {
        return this.t;
    }

    public LayerType f() {
        return this.e;
    }

    public List<Mask> g() {
        return this.h;
    }

    public MatteType h() {
        return this.u;
    }

    public String i() {
        return this.c;
    }

    public long j() {
        return this.f;
    }

    public float k() {
        return this.p;
    }

    public float l() {
        return this.o;
    }

    @Nullable
    public String m() {
        return this.g;
    }

    public List<q64> n() {
        return this.a;
    }

    public int o() {
        return this.l;
    }

    public int p() {
        return this.k;
    }

    public int q() {
        return this.j;
    }

    public float r() {
        return this.n / this.b.e();
    }

    @Nullable
    public zd0 s() {
        return this.q;
    }

    @Nullable
    public be0 t() {
        return this.r;
    }

    public String toString() {
        return y("");
    }

    @Nullable
    public hd0 u() {
        return this.s;
    }

    public float v() {
        return this.m;
    }

    public he0 w() {
        return this.i;
    }

    public boolean x() {
        return this.v;
    }

    public String y(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i());
        sb.append("\n");
        Layer layerT = this.b.t(j());
        if (layerT != null) {
            sb.append("\t\tParents: ");
            sb.append(layerT.i());
            Layer layerT2 = this.b.t(layerT.j());
            while (layerT2 != null) {
                sb.append("->");
                sb.append(layerT2.i());
                layerT2 = this.b.t(layerT2.j());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!g().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(g().size());
            sb.append("\n");
        }
        if (q() != 0 && p() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())));
        }
        if (!this.a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (q64 q64Var : this.a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(q64Var);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
