package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.vsa;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes4.dex */
public class g<V> implements dwa<V> {
    public static final dwa<?> j = new g(null);
    public static final vsa k = new vsa(g.class);
    public final V i;

    public static final class a<V> extends AbstractFuture.i<V> {
        public a(Throwable th) {
            setException(th);
        }
    }

    public g(V v) {
        this.i = v;
    }

    @Override // com.oplus.aiunit.vision.dwa
    public void addListener(Runnable runnable, Executor executor) {
        jse.t(runnable, "Runnable was null.");
        jse.t(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            k.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.i;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.i + "]]";
    }

    @Override // java.util.concurrent.Future
    public V get(long j2, TimeUnit timeUnit) throws ExecutionException {
        jse.s(timeUnit);
        return get();
    }
}
