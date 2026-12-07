package com.oplus.aiunit.vision;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class oq3 {
    public final List<awn> a = new ArrayList();

    public void a(awn awnVar) {
        this.a.add(awnVar);
    }

    public void b(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            t9o.b(path, this.a.get(size));
        }
    }
}
