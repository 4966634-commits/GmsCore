package com.oplus.aiunit.vision;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class csd extends a61 {
    @Override // com.oplus.aiunit.vision.a61
    public void B(List<ec4> list) {
        ArrayList arrayList = new ArrayList();
        u51 u51VarG = onp.l().g();
        Iterator<ec4> it = list.iterator();
        while (it.hasNext()) {
            String str = it.next().b;
            arrayList.add(str);
            if (!C(str)) {
                String strV = u51VarG.n().v();
                hp7.i(new File(strV + str));
                hp7.h(strV + str + ".png");
                hp7.h(strV + str + ".zip");
            }
        }
        E(arrayList, u51VarG.e().getOutfitWfUnique());
    }

    @Override // com.oplus.aiunit.vision.a61
    public boolean C(String str) {
        return zrd.p().s(str);
    }
}
