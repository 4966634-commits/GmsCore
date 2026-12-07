package com.oplus.aiunit.vision;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class q5e extends a61 {
    @Override // com.oplus.aiunit.vision.a61
    public void B(List<ec4> list) {
        ArrayList arrayList = new ArrayList();
        for (ec4 ec4Var : list) {
            String str = ec4Var.b;
            arrayList.add(str);
            if (!C(str)) {
                u51 u51VarG = onp.l().g();
                String strZ = u51VarG.n().z(str);
                String strA = onp.l().g().n().A(str, u51VarG.p());
                hp7.i(new File(strZ));
                hp7.h(strA);
                hp7.h(ec4Var.d);
            }
        }
        E(arrayList, onp.l().g().e().getHandPaintWfUnique());
    }

    @Override // com.oplus.aiunit.vision.a61
    public boolean C(String str) {
        return o5e.f(str);
    }
}
