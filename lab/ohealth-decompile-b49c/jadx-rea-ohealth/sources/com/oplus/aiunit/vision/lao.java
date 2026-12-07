package com.oplus.aiunit.vision;

import java.util.Iterator;

/* loaded from: classes9.dex */
public class lao implements u2f {
    @Override // com.oplus.aiunit.vision.u2f
    public boolean a(o4c o4cVar) {
        if (c(o4cVar)) {
            return false;
        }
        Iterator<el7> it = o4cVar.c().iterator();
        while (it.hasNext()) {
            if ((it.next().b() & 31) > 13) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.u2f
    public boolean b(m4c m4cVar) {
        if (c(new o4c(m4cVar))) {
            return false;
        }
        Iterator<yk7> it = m4cVar.e().iterator();
        while (it.hasNext()) {
            if ((it.next().n() & 31) > 13) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(o4c o4cVar) {
        return o4cVar.e.size() > 0;
    }
}
