package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.Closeable;

/* loaded from: classes3.dex */
public interface pv4<T> extends Iterable<T>, sug, Closeable, AutoCloseable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @NonNull
    T get(int i);

    int getCount();

    @Override // com.oplus.aiunit.vision.sug
    default void release() {
        close();
    }
}
