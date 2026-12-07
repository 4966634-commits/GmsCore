package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.h17;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes12.dex */
public class k17 implements Thread.UncaughtExceptionHandler {
    public static volatile k17 o;
    public final z07 i = new b17();
    public Set<qpn> k = new HashSet();
    public ExecutorService l = Executors.newSingleThreadExecutor();
    public Handler m = new Handler(Looper.getMainLooper());
    public int n = 0;
    public Thread.UncaughtExceptionHandler j = Thread.getDefaultUncaughtExceptionHandler();

    public class a implements Callable<Boolean> {
        public final /* synthetic */ Set i;
        public final /* synthetic */ Thread j;
        public final /* synthetic */ Throwable k;

        public a(Set set, Thread thread, Throwable th) {
            this.i = set;
            this.j = thread;
            this.k = th;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                arrayList.add(((qpn) it.next()).b());
            }
            h17.g().h(new gmf(arrayList).a(this.j, this.k));
            if (k17.b(k17.this) >= 5) {
                k17.this.n = 0;
                k17.this.h(0L);
            }
            return Boolean.TRUE;
        }
    }

    public class b implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h17.a aVarI = h17.g().i();
                while (aVarI.hasNext()) {
                    Iterator<i17> it = aVarI.next().iterator();
                    while (it.hasNext()) {
                        k17.this.i.a(it.next());
                    }
                    aVarI.remove();
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k17.this.l.execute(new a());
        }
    }

    public k17() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        h(5000L);
    }

    public static /* synthetic */ int b(k17 k17Var) {
        int i = k17Var.n + 1;
        k17Var.n = i;
        return i;
    }

    public static k17 f() {
        if (o == null) {
            synchronized (k17.class) {
                try {
                    if (o == null) {
                        o = new k17();
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public synchronized void g(qpn qpnVar) {
        this.k.add(qpnVar);
    }

    public final void h(long j) {
        this.m.postDelayed(new b(), j);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        FutureTask futureTask = new FutureTask(new a(new HashSet(this.k), thread, th));
        this.l.execute(futureTask);
        try {
            futureTask.get();
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.j;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception unused) {
            if (this.j != null) {
                this.j.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            if (this.j != null) {
                this.j.uncaughtException(thread, th);
            }
            throw th2;
        }
    }
}
