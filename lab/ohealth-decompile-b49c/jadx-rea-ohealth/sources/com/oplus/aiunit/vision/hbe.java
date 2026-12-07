package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.p2h;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class hbe<R extends p2h> {

    public interface a {
        void a(@NonNull Status status);
    }

    public void addStatusListener(@NonNull a aVar) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public abstract R await();

    @NonNull
    public abstract R await(long j, @NonNull TimeUnit timeUnit);

    public abstract void cancel();

    public abstract boolean isCanceled();

    public abstract void setResultCallback(@NonNull r2h<? super R> r2hVar);

    public abstract void setResultCallback(@NonNull r2h<? super R> r2hVar, long j, @NonNull TimeUnit timeUnit);

    @NonNull
    public <S extends p2h> ktn<S> then(@NonNull x2h<? super R, ? extends S> x2hVar) {
        throw new UnsupportedOperationException();
    }
}
