package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.o8b;

/* loaded from: classes12.dex */
public abstract class s48<T extends o8b<T>> extends o8b<T> {
    @Override // com.oplus.aiunit.vision.o8b
    public n8b a() {
        return c().a();
    }

    public abstract o8b<?> c();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", c()).toString();
    }
}
