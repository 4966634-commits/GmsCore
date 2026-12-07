package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes4.dex */
public class ej5<V> extends AbstractResolvableFuture<V> implements ScheduledFuture<V> {
    public final ScheduledFuture<?> i;

    public class a implements b<V> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ej5.b
        public void set(V v) {
            ej5.this.set(v);
        }

        @Override // com.oplus.aiunit.vision.ej5.b
        public void setException(Throwable th) {
            ej5.this.setException(th);
        }
    }

    public interface b<T> {
        void set(T t);

        void setException(Throwable th);
    }

    public interface c<T> {
        ScheduledFuture<?> a(b<T> bVar);
    }

    public ej5(c<V> cVar) {
        this.i = cVar.a(new a());
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public void afterDone() {
        this.i.cancel(wasInterrupted());
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.i.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.i.getDelay(timeUnit);
    }
}
