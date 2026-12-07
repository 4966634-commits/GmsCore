package io.grpc.stub;

import com.google.common.util.concurrent.AbstractFuture;
import com.oplus.aiunit.vision.cql;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.wse;
import io.grpc.Status;
import io.grpc.a;
import io.grpc.g;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class ClientCalls {
    public static final Logger a = Logger.getLogger(ClientCalls.class.getName());
    public static boolean b;
    public static final ro2.c<StubType> c;

    public enum StubType {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    public static final class ThreadSafeThreadlessExecutor extends ConcurrentLinkedQueue<Runnable> implements Executor {
        private static final Logger log = Logger.getLogger(ThreadSafeThreadlessExecutor.class.getName());
        private final Condition waiterCondition;
        private final Lock waiterLock;

        public ThreadSafeThreadlessExecutor() {
            ReentrantLock reentrantLock = new ReentrantLock();
            this.waiterLock = reentrantLock;
            this.waiterCondition = reentrantLock.newCondition();
        }

        private static void runQuietly(Runnable runnable) {
            try {
                runnable.run();
            } catch (Throwable th) {
                log.log(Level.WARNING, "Runnable threw exception", th);
            }
        }

        private void signallAll() {
            this.waiterLock.lock();
            try {
                this.waiterCondition.signalAll();
            } finally {
                this.waiterLock.unlock();
            }
        }

        private static void throwIfInterrupted() throws InterruptedException {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }

        public void drain() throws InterruptedException {
            throwIfInterrupted();
            boolean z = false;
            while (true) {
                Runnable runnablePoll = poll();
                if (runnablePoll == null) {
                    break;
                }
                runQuietly(runnablePoll);
                z = true;
            }
            if (z) {
                signallAll();
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.waiterLock.lock();
            try {
                add(runnable);
                this.waiterCondition.signalAll();
            } finally {
                this.waiterLock.unlock();
            }
        }

        public <T> void waitAndDrain(wse<T> wseVar, T t) throws InterruptedException {
            try {
                waitAndDrainWithTimeout(true, 0L, wseVar, t);
            } catch (TimeoutException e) {
                throw new AssertionError(e);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        
            r4.waiterLock.unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
        
            runQuietly(r0);
            r0 = poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        
            if (r0 != null) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        
            signallAll();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <T> void waitAndDrainWithTimeout(boolean z, long j, wse<T> wseVar, T t) throws InterruptedException, TimeoutException {
            throwIfInterrupted();
            while (!wseVar.apply(t)) {
                this.waiterLock.lock();
                while (true) {
                    try {
                        Runnable runnablePoll = poll();
                        if (runnablePoll != null) {
                            break;
                        }
                        if (wseVar.apply(t)) {
                            this.waiterLock.unlock();
                            return;
                        } else if (z) {
                            this.waiterCondition.await();
                        } else {
                            long jNanoTime = j - System.nanoTime();
                            if (jNanoTime <= 0) {
                                throw new TimeoutException();
                            }
                            this.waiterCondition.awaitNanos(jNanoTime);
                        }
                    } catch (Throwable th) {
                        this.waiterLock.unlock();
                        throw th;
                    }
                }
            }
        }
    }

    public static final class ThreadlessExecutor extends ConcurrentLinkedQueue<Runnable> implements Executor {
        private volatile Object waiter;
        private static final Logger log = Logger.getLogger(ThreadlessExecutor.class.getName());
        private static final Object SHUTDOWN = new Object();

        private static void runQuietly(Runnable runnable) {
            try {
                runnable.run();
            } catch (Throwable th) {
                log.log(Level.WARNING, "Runnable threw exception", th);
            }
        }

        private static void throwIfInterrupted() throws InterruptedException {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            add(runnable);
            Object obj = this.waiter;
            if (obj != SHUTDOWN) {
                LockSupport.unpark((Thread) obj);
            } else if (remove(runnable) && ClientCalls.b) {
                throw new RejectedExecutionException();
            }
        }

        public void shutdown() {
            this.waiter = SHUTDOWN;
            while (true) {
                Runnable runnablePoll = poll();
                if (runnablePoll == null) {
                    return;
                } else {
                    runQuietly(runnablePoll);
                }
            }
        }

        public void waitAndDrain() throws InterruptedException {
            Runnable runnablePoll;
            throwIfInterrupted();
            Runnable runnablePoll2 = poll();
            if (runnablePoll2 == null) {
                this.waiter = Thread.currentThread();
                while (true) {
                    try {
                        runnablePoll = poll();
                        if (runnablePoll != null) {
                            break;
                        }
                        LockSupport.park(this);
                        throwIfInterrupted();
                    } catch (Throwable th) {
                        this.waiter = null;
                        throw th;
                    }
                }
                this.waiter = null;
                runnablePoll2 = runnablePoll;
            }
            do {
                runQuietly(runnablePoll2);
                runnablePoll2 = poll();
            } while (runnablePoll2 != null);
        }
    }

    public static final class b<RespT> extends AbstractFuture<RespT> {
        public final io.grpc.a<?, RespT> i;

        public b(io.grpc.a<?, RespT> aVar) {
            this.i = aVar;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public void interruptTask() {
            this.i.a("GrpcFuture was cancelled", null);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public String pendingToString() {
            return com.google.common.base.a.c(this).d("clientCall", this.i).toString();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public boolean set(RespT respt) {
            return super.set(respt);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public boolean setException(Throwable th) {
            return super.setException(th);
        }
    }

    public static abstract class c<T> extends a.AbstractC0608a<T> {
        public c() {
        }

        public abstract void e();
    }

    public static final class d<RespT> extends c<RespT> {
        public final b<RespT> a;
        public RespT b;
        public boolean c;

        public d(b<RespT> bVar) {
            super();
            this.c = false;
            this.a = bVar;
        }

        @Override // io.grpc.a.AbstractC0608a
        public void a(Status status, g gVar) {
            if (!status.p()) {
                this.a.setException(status.e(gVar));
                return;
            }
            if (!this.c) {
                this.a.setException(Status.s.r("No value received for unary call").e(gVar));
            }
            this.a.set(this.b);
        }

        @Override // io.grpc.a.AbstractC0608a
        public void b(g gVar) {
        }

        @Override // io.grpc.a.AbstractC0608a
        public void c(RespT respt) {
            if (this.c) {
                throw Status.s.r("More than one value received for unary call").d();
            }
            this.b = respt;
            this.c = true;
        }

        @Override // io.grpc.stub.ClientCalls.c
        public void e() {
            this.a.i.c(2);
        }
    }

    static {
        b = !cql.b(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        c = ro2.c.b("internal-stub-type");
    }

    public static <ReqT, RespT> void a(io.grpc.a<ReqT, RespT> aVar, ReqT reqt, c<RespT> cVar) {
        d(aVar, cVar);
        try {
            aVar.d(reqt);
            aVar.b();
        } catch (Error | RuntimeException e) {
            throw b(aVar, e);
        }
    }

    public static RuntimeException b(io.grpc.a<?, ?> aVar, Throwable th) {
        try {
            aVar.a(null, th);
        } catch (Error | RuntimeException e) {
            a.log(Level.SEVERE, "RuntimeException encountered while closing call", e);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new AssertionError(th);
    }

    public static <ReqT, RespT> dwa<RespT> c(io.grpc.a<ReqT, RespT> aVar, ReqT reqt) {
        b bVar = new b(aVar);
        a(aVar, reqt, new d(bVar));
        return bVar;
    }

    public static <ReqT, RespT> void d(io.grpc.a<ReqT, RespT> aVar, c<RespT> cVar) {
        aVar.e(cVar, new g());
        cVar.e();
    }
}
