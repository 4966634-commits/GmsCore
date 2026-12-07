package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes9.dex */
public class e9i extends ib1<s8i, Path> {
    public final s8i i;
    public final Path j;
    public Path k;
    public Path l;
    public List<j9i> m;

    public e9i(List<hla<s8i>> list) {
        super(list);
        this.i = new s8i();
        this.j = new Path();
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Path i(hla<s8i> hlaVar, float f) {
        s8i s8iVar = hlaVar.b;
        s8i s8iVar2 = hlaVar.c;
        this.i.c(s8iVar, s8iVar2 == null ? s8iVar : s8iVar2, f);
        s8i s8iVarG = this.i;
        List<j9i> list = this.m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                s8iVarG = this.m.get(size).g(s8iVarG);
            }
        }
        fac.h(s8iVarG, this.j);
        if (this.e == null) {
            return this.j;
        }
        if (this.k == null) {
            this.k = new Path();
            this.l = new Path();
        }
        fac.h(s8iVar, this.k);
        if (s8iVar2 != null) {
            fac.h(s8iVar2, this.l);
        }
        y5b<A> y5bVar = this.e;
        float f2 = hlaVar.g;
        float fFloatValue = hlaVar.h.floatValue();
        Path path = this.k;
        return (Path) y5bVar.b(f2, fFloatValue, path, s8iVar2 == null ? path : this.l, f, e(), f());
    }

    public void r(@Nullable List<j9i> list) {
        this.m = list;
    }
}
