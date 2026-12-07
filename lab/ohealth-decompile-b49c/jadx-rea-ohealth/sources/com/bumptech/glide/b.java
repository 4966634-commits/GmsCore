package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.a;
import com.bumptech.glide.d;
import com.bumptech.glide.load.engine.f;
import com.oplus.aiunit.vision.af8;
import com.oplus.aiunit.vision.afa;
import com.oplus.aiunit.vision.cn1;
import com.oplus.aiunit.vision.dn1;
import com.oplus.aiunit.vision.e6b;
import com.oplus.aiunit.vision.en0;
import com.oplus.aiunit.vision.f6b;
import com.oplus.aiunit.vision.i6b;
import com.oplus.aiunit.vision.ph0;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.ptb;
import com.oplus.aiunit.vision.qc5;
import com.oplus.aiunit.vision.qtb;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.uyg;
import com.oplus.aiunit.vision.wtn;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.ze8;
import com.oplus.aiunit.vision.zy3;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class b {
    public f c;
    public cn1 d;
    public en0 e;
    public ptb f;
    public ze8 g;
    public ze8 h;
    public ra6.a i;
    public qtb j;
    public zy3 k;

    @Nullable
    public uyg.b n;
    public ze8 o;
    public boolean p;

    @Nullable
    public List<syg<Object>> q;
    public final Map<Class<?>, wtn<?, ?>> a = new ArrayMap();
    public final d.a b = new d.a();
    public int l = 4;
    public a.InterfaceC0152a m = new a();

    public class a implements a.InterfaceC0152a {
        public a() {
        }

        @Override // com.bumptech.glide.a.InterfaceC0152a
        @NonNull
        public xyg build() {
            return new xyg();
        }
    }

    /* renamed from: com.bumptech.glide.b$b, reason: collision with other inner class name */
    public class C0153b implements a.InterfaceC0152a {
        public final /* synthetic */ xyg a;

        public C0153b(xyg xygVar) {
            this.a = xygVar;
        }

        @Override // com.bumptech.glide.a.InterfaceC0152a
        @NonNull
        public xyg build() {
            xyg xygVar = this.a;
            return xygVar != null ? xygVar : new xyg();
        }
    }

    public static final class c {
    }

    public static final class d {
    }

    @NonNull
    public com.bumptech.glide.a a(@NonNull Context context, List<af8> list, ph0 ph0Var) {
        if (this.g == null) {
            this.g = ze8.Y();
        }
        if (this.h == null) {
            this.h = ze8.T();
        }
        if (this.o == null) {
            this.o = ze8.C();
        }
        if (this.j == null) {
            this.j = new qtb.a(context).a();
        }
        if (this.k == null) {
            this.k = new qc5();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new f6b(iB);
            } else {
                this.d = new dn1();
            }
        }
        if (this.e == null) {
            this.e = new e6b(this.j.a());
        }
        if (this.f == null) {
            this.f = new i6b(this.j.d());
        }
        if (this.i == null) {
            this.i = new afa(context);
        }
        if (this.c == null) {
            this.c = new f(this.f, this.i, this.h, this.g, ze8.f0(), this.o, this.p);
        }
        List<syg<Object>> list2 = this.q;
        if (list2 == null) {
            this.q = Collections.EMPTY_LIST;
        } else {
            this.q = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.a(context, this.c, this.f, this.d, this.e, new uyg(this.n), this.k, this.l, this.m, this.a, this.q, list, ph0Var, this.b.b());
    }

    @NonNull
    public b b(@NonNull a.InterfaceC0152a interfaceC0152a) {
        this.m = (a.InterfaceC0152a) pse.d(interfaceC0152a);
        return this;
    }

    @NonNull
    public b c(@Nullable xyg xygVar) {
        return b(new C0153b(xygVar));
    }

    @NonNull
    public b d(@Nullable ra6.a aVar) {
        this.i = aVar;
        return this;
    }

    public void e(@Nullable uyg.b bVar) {
        this.n = bVar;
    }
}
