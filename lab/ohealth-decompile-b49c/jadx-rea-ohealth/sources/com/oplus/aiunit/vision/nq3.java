package com.oplus.aiunit.vision;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class nq3 {
    public final List<zvn> a = new ArrayList();

    public void a(zvn zvnVar) {
        this.a.add(zvnVar);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            fao.b(path, this.a.get(size));
        }
    }
}
