package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class x3b {
    public Map<String, List<Layer>> c;
    public Map<String, j5b> d;
    public float e;
    public Map<String, p38> f;
    public List<p9b> g;
    public SparseArrayCompat<v38> h;
    public LongSparseArray<Layer> i;
    public List<Layer> j;
    public Rect k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public int q;
    public int r;
    public final pbe a = new pbe();
    public final HashSet<String> b = new HashSet<>();
    public int p = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(String str) {
        t2b.c(str);
        this.b.add(str);
    }

    public Rect b() {
        return this.k;
    }

    public SparseArrayCompat<v38> c() {
        return this.h;
    }

    public float d() {
        return (long) ((e() / this.n) * 1000.0f);
    }

    public float e() {
        return this.m - this.l;
    }

    public float f() {
        return this.m;
    }

    public Map<String, p38> g() {
        return this.f;
    }

    public float h(float f) {
        return fac.i(this.l, this.m, f);
    }

    public float i() {
        return this.n;
    }

    public Map<String, j5b> j() {
        float fE = t9o.e();
        if (fE != this.e) {
            for (Map.Entry<String, j5b> entry : this.d.entrySet()) {
                this.d.put(entry.getKey(), entry.getValue().a(this.e / fE));
            }
        }
        this.e = fE;
        return this.d;
    }

    public List<Layer> k() {
        return this.j;
    }

    @Nullable
    public p9b l(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            p9b p9bVar = this.g.get(i);
            if (p9bVar.a(str)) {
                return p9bVar;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int m() {
        return this.p;
    }

    public pbe n() {
        return this.a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<Layer> o(String str) {
        return this.c.get(str);
    }

    public float p() {
        return this.l;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean q() {
        return this.o;
    }

    public boolean r() {
        return !this.d.isEmpty();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void s(int i) {
        this.p += i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void t(Rect rect, float f, float f2, float f3, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, j5b> map2, float f4, SparseArrayCompat<v38> sparseArrayCompat, Map<String, p38> map3, List<p9b> list2, int i, int i2) {
        this.k = rect;
        this.l = f;
        this.m = f2;
        this.n = f3;
        this.j = list;
        this.i = longSparseArray;
        this.c = map;
        this.d = map2;
        this.e = f4;
        this.h = sparseArrayCompat;
        this.f = map3;
        this.g = list2;
        this.q = i;
        this.r = i2;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.j.iterator();
        while (it.hasNext()) {
            sb.append(it.next().z("\t"));
        }
        return sb.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Layer u(long j) {
        return this.i.get(j);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void v(boolean z) {
        this.o = z;
    }

    public void w(boolean z) {
        this.a.b(z);
    }
}
