package com.oplus.aiunit.vision;

import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public interface b5n {
    int get(f5n f5nVar);

    long getLong(f5n f5nVar);

    boolean isSupported(f5n f5nVar);

    <R> R query(h5n<R> h5nVar);

    ValueRange range(f5n f5nVar);
}
