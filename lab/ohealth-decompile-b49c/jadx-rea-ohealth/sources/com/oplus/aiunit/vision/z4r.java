package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.l83;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* loaded from: classes4.dex */
public final class z4r extends PhantomReference implements l83.a {
    public final Set i;
    public final Runnable j;

    public /* synthetic */ z4r(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, syq syqVar) {
        super(obj, referenceQueue);
        this.i = set;
        this.j = runnable;
    }

    @Override // com.oplus.aiunit.vision.l83.a
    public final void a() {
        if (this.i.remove(this)) {
            clear();
            this.j.run();
        }
    }
}
