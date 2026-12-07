package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes9.dex */
public interface fy4<T> {

    public interface a<T> {
        void c(@Nullable T t);

        void d(@NonNull Exception exc);
    }

    @NonNull
    Class<T> a();

    @NonNull
    DataSource b();

    void cancel();

    void cleanup();

    void e(@NonNull Priority priority, @NonNull a<? super T> aVar);
}
