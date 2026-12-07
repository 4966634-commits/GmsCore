package com.oplus.aiunit.vision;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class p8b extends e58 {
    public static final ReferenceQueue<p8b> c = new ReferenceQueue<>();
    public static final ConcurrentMap<a, a> d = new ConcurrentHashMap();
    public static final Logger e = Logger.getLogger(p8b.class.getName());
    public final a b;

    public static final class a extends WeakReference<p8b> {
        public static final boolean f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
        public static final RuntimeException g = e();
        public final ReferenceQueue<p8b> a;
        public final ConcurrentMap<a, a> b;
        public final String c;
        public final Reference<RuntimeException> d;
        public final AtomicBoolean e;

        public a(p8b p8bVar, n8b n8bVar, ReferenceQueue<p8b> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
            super(p8bVar, referenceQueue);
            this.e = new AtomicBoolean();
            this.d = new SoftReference(f ? new RuntimeException("ManagedChannel allocation site") : g);
            this.c = n8bVar.toString();
            this.a = referenceQueue;
            this.b = concurrentMap;
            concurrentMap.put(this, this);
            b(referenceQueue);
        }

        public static int b(ReferenceQueue<p8b> referenceQueue) {
            int i = 0;
            while (true) {
                a aVar = (a) referenceQueue.poll();
                if (aVar == null) {
                    return i;
                }
                RuntimeException runtimeException = aVar.d.get();
                aVar.c();
                if (!aVar.e.get()) {
                    i++;
                    Level level = Level.SEVERE;
                    if (p8b.e.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(p8b.e.getName());
                        logRecord.setParameters(new Object[]{aVar.c});
                        logRecord.setThrown(runtimeException);
                        p8b.e.log(logRecord);
                    }
                }
            }
        }

        public static RuntimeException e() {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            return runtimeException;
        }

        public final void c() {
            super.clear();
            this.b.remove(this);
            this.d.clear();
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            c();
            b(this.a);
        }

        public final void d() {
            if (this.e.getAndSet(true)) {
                return;
            }
            clear();
        }
    }

    public p8b(n8b n8bVar) {
        this(n8bVar, c, d);
    }

    @Override // com.oplus.aiunit.vision.e58, com.oplus.aiunit.vision.n8b
    public n8b h() {
        this.b.d();
        return super.h();
    }

    public p8b(n8b n8bVar, ReferenceQueue<p8b> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
        super(n8bVar);
        this.b = new a(this, n8bVar, referenceQueue, concurrentMap);
    }
}
