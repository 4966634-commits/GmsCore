package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bn0;

/* loaded from: classes9.dex */
public class q9e implements dc6 {
    public bn0<m9e> i = new bn0<>(true, 3, new in0() { // from class: com.oplus.aiunit.vision.p9e
        @Override // com.oplus.aiunit.vision.in0
        public final Object get(int i) {
            return q9e.b(i);
        }
    });

    public static /* synthetic */ m9e[] b(int i) {
        return new m9e[i];
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        int i = this.i.j;
        for (int i2 = 0; i2 < i; i2++) {
            this.i.get(i2).c();
        }
    }

    public void h(to0 to0Var, k0h k0hVar) {
        bn0.b<m9e> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().d(to0Var, k0hVar);
        }
    }

    public void m(bn0<k9e<?>> bn0Var) {
        bn0.b<m9e> it = this.i.iterator();
        while (it.hasNext()) {
            m9e next = it.next();
            bn0.b<k9e<?>> it2 = bn0Var.iterator();
            while (it2.hasNext()) {
                if (next.l.n(it2.next())) {
                    break;
                }
            }
        }
    }
}
