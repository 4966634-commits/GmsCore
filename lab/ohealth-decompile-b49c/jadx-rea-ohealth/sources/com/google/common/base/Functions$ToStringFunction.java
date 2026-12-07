package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jse;

/* loaded from: classes4.dex */
enum Functions$ToStringFunction implements f98<Object, String> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }

    @Override // com.oplus.aiunit.vision.f98
    public String apply(Object obj) {
        jse.s(obj);
        return obj.toString();
    }
}
