package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public final class lkm implements xta {
    public final Set<ikm<?>> i = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.i.clear();
    }

    @NonNull
    public List<ikm<?>> e() {
        return e9o.k(this.i);
    }

    public void j(@NonNull ikm<?> ikmVar) {
        this.i.add(ikmVar);
    }

    public void k(@NonNull ikm<?> ikmVar) {
        this.i.remove(ikmVar);
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onDestroy() {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((ikm) it.next()).onDestroy();
        }
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStart() {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((ikm) it.next()).onStart();
        }
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStop() {
        Iterator it = e9o.k(this.i).iterator();
        while (it.hasNext()) {
            ((ikm) it.next()).onStop();
        }
    }
}
