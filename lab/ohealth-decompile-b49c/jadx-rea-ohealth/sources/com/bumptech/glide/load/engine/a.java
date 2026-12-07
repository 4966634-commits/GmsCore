package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.h;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.pse;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes9.dex */
public final class a {
    public final boolean a;
    public final Executor b;

    @VisibleForTesting
    public final Map<nka, c> c;
    public final ReferenceQueue<h<?>> d;
    public h.a e;
    public volatile boolean f;

    /* renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0157a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC0158a implements Runnable {
            public final /* synthetic */ Runnable i;

            public RunnableC0158a(Runnable runnable) {
                this.i = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.i.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0158a(runnable), "glide-active-resources");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    @VisibleForTesting
    public static final class c extends WeakReference<h<?>> {
        public final nka a;
        public final boolean b;

        @Nullable
        public d0h<?> c;

        public c(@NonNull nka nkaVar, @NonNull h<?> hVar, @NonNull ReferenceQueue<? super h<?>> referenceQueue, boolean z) {
            super(hVar, referenceQueue);
            this.a = (nka) pse.d(nkaVar);
            this.c = (hVar.d() && z) ? (d0h) pse.d(hVar.c()) : null;
            this.b = hVar.d();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0157a()));
    }

    public synchronized void a(nka nkaVar, h<?> hVar) {
        c cVarPut = this.c.put(nkaVar, new c(nkaVar, hVar, this.d, this.a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(@NonNull c cVar) {
        d0h<?> d0hVar;
        synchronized (this) {
            this.c.remove(cVar.a);
            if (cVar.b && (d0hVar = cVar.c) != null) {
                this.e.b(cVar.a, new h<>(d0hVar, true, false, cVar.a, this.e));
            }
        }
    }

    public synchronized void d(nka nkaVar) {
        c cVarRemove = this.c.remove(nkaVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    @Nullable
    public synchronized h<?> e(nka nkaVar) {
        c cVar = this.c.get(nkaVar);
        if (cVar == null) {
            return null;
        }
        h<?> hVar = cVar.get();
        if (hVar == null) {
            c(cVar);
        }
        return hVar;
    }

    public void f(h.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    @VisibleForTesting
    public a(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
