package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes7.dex */
public class d9i extends jb1<r8i, Path> {
    public final r8i i;
    public final Path j;
    public List<i9i> k;

    public d9i(List<gla<r8i>> list) {
        super(list);
        this.i = new r8i();
        this.j = new Path();
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(gla<r8i> glaVar, float f) {
        this.i.c(glaVar.b, glaVar.c, f);
        r8i r8iVarF = this.i;
        List<i9i> list = this.k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                r8iVarF = this.k.get(size).f(r8iVarF);
            }
        }
        eac.h(r8iVarF, this.j);
        return this.j;
    }

    public void q(@Nullable List<i9i> list) {
        this.k = list;
    }
}
