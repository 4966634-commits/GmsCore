package com.google.common.base;

import com.oplus.aiunit.vision.f98;

/* loaded from: classes4.dex */
enum Functions$IdentityFunction implements f98<Object, Object> {
    INSTANCE;

    @Override // com.oplus.aiunit.vision.f98
    public Object apply(Object obj) {
        return obj;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.identity()";
    }
}
