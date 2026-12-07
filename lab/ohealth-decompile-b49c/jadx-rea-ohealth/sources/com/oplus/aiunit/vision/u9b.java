package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class u9b {
    public final List<ib1<s8i, Path>> a;
    public final List<ib1<Integer, Integer>> b;
    public final List<Mask> c;

    public u9b(List<Mask> list) {
        this.c = list;
        this.a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.a.add(list.get(i).b().a());
            this.b.add(list.get(i).c().a());
        }
    }

    public List<ib1<s8i, Path>> a() {
        return this.a;
    }

    public List<Mask> b() {
        return this.c;
    }

    public List<ib1<Integer, Integer>> c() {
        return this.b;
    }
}
