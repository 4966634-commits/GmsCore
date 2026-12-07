package com.oplus.aiunit.vision;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class km3 implements mm3 {
    public static /* synthetic */ Object b(String str, tl3 tl3Var, cm3 cm3Var) {
        try {
            st7.b(str);
            return tl3Var.h().a(cm3Var);
        } finally {
            st7.a();
        }
    }

    @Override // com.oplus.aiunit.vision.mm3
    public List<tl3<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final tl3<?> tl3VarR : componentRegistrar.getComponents()) {
            final String strI = tl3VarR.i();
            if (strI != null) {
                tl3VarR = tl3VarR.r(new hm3() { // from class: com.oplus.aiunit.vision.jm3
                    @Override // com.oplus.aiunit.vision.hm3
                    public final Object a(cm3 cm3Var) {
                        return km3.b(strI, tl3VarR, cm3Var);
                    }
                });
            }
            arrayList.add(tl3VarR);
        }
        return arrayList;
    }
}
