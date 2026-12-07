package com.google.common.util.concurrent;

import com.google.common.util.concurrent.ClosingFuture;
import com.oplus.aiunit.vision.bh6;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.uoe;
import com.oplus.aiunit.vision.vsa;
import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public final class ClosingFuture<V> {
    public static final vsa d = new vsa(ClosingFuture.class);
    public final AtomicReference<State> a;
    public final CloseableList b;
    public final com.google.common.util.concurrent.d<V> c;

    public enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture closingFuture = ClosingFuture.this;
            State state = State.WILL_CLOSE;
            State state2 = State.CLOSING;
            closingFuture.h(state, state2);
            ClosingFuture.this.i();
            ClosingFuture.this.h(state2, State.CLOSED);
        }
    }

    public interface b<T, U> {
        ClosingFuture<U> a(d dVar, T t) throws Exception;
    }

    public interface c<T, U> {
        U a(d dVar, T t) throws Exception;
    }

    public static final class d {
        public final CloseableList a;

        public d(CloseableList closeableList) {
            this.a = closeableList;
        }
    }

    public static /* synthetic */ void a(AutoCloseable autoCloseable) {
        try {
            bh6.a(autoCloseable);
        } catch (Exception e) {
            uoe.a(e);
            d.a().log(Level.WARNING, "thrown by close()", (Throwable) e);
        }
    }

    public static void j(final AutoCloseable autoCloseable, Executor executor) {
        if (autoCloseable == null) {
            return;
        }
        try {
            executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.va3
                @Override // java.lang.Runnable
                public final void run() {
                    ClosingFuture.a(autoCloseable);
                }
            });
        } catch (RejectedExecutionException e) {
            vsa vsaVar = d;
            Logger loggerA = vsaVar.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                vsaVar.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e);
            }
            j(autoCloseable, h.a());
        }
    }

    public void finalize() {
        if (this.a.get().equals(State.OPEN)) {
            d.a().log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            l();
        }
    }

    public final void g(CloseableList closeableList) {
        h(State.OPEN, State.SUBSUMED);
        closeableList.add(this.b, h.a());
    }

    public final void h(State state, State state2) {
        jse.D(k(state, state2), "Expected state to be %s, but it was %s", state, state2);
    }

    public final void i() {
        d.a().log(Level.FINER, "closing {0}", this);
        this.b.close();
    }

    public final boolean k(State state, State state2) {
        return qxe.a(this.a, state, state2);
    }

    public com.google.common.util.concurrent.d<V> l() {
        if (k(State.OPEN, State.WILL_CLOSE)) {
            d.a().log(Level.FINER, "will close {0}", this);
            this.c.addListener(new a(), h.a());
        } else {
            int iOrdinal = this.a.get().ordinal();
            if (iOrdinal == 0) {
                throw new AssertionError();
            }
            if (iOrdinal == 1) {
                throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            }
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                throw new IllegalStateException("Cannot call finishToFuture() twice");
            }
            if (iOrdinal == 5) {
                throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            }
        }
        return this.c;
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("state", this.a.get()).k(this.c).toString();
    }

    public static final class CloseableList extends IdentityHashMap<AutoCloseable, Executor> implements Closeable, AutoCloseable {
        private volatile boolean closed;
        private final d closer;
        private volatile CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new d(this);
        }

        public void add(AutoCloseable autoCloseable, Executor executor) {
            jse.s(executor);
            if (autoCloseable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        ClosingFuture.j(autoCloseable, executor);
                    } else {
                        put(autoCloseable, executor);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public <V, U> com.google.common.util.concurrent.d<U> applyAsyncClosingFunction(b<V, U> bVar, V v) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                ClosingFuture<U> closingFutureA = bVar.a(closeableList.closer, v);
                closingFutureA.g(closeableList);
                return closingFutureA.c;
            } finally {
                add(closeableList, h.a());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <V, U> dwa<U> applyClosingFunction(c<? super V, U> cVar, V v) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                return f.d(cVar.a(closeableList.closer, v));
            } finally {
                add(closeableList, h.a());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                        ClosingFuture.j(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.whenClosed != null) {
                        this.whenClosed.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public CountDownLatch whenClosedCountDown() {
            if (this.closed) {
                return new CountDownLatch(0);
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        return new CountDownLatch(0);
                    }
                    jse.y(this.whenClosed == null);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    this.whenClosed = countDownLatch;
                    return countDownLatch;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ CloseableList(com.google.common.util.concurrent.c cVar) {
            this();
        }
    }
}
