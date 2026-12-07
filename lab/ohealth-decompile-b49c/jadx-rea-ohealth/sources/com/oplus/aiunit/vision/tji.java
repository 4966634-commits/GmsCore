package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class tji<T> implements d0h<T> {
    public final T i;

    public tji(@NonNull T t) {
        this.i = (T) pse.d(t);
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public Class<T> a() {
        return (Class<T>) this.i.getClass();
    }

    @Override // com.oplus.aiunit.vision.d0h
    @NonNull
    public final T get() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public final int getSize() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.d0h
    public void recycle() {
    }
}
