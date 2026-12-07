package com.oplus.aiunit.vision;

import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public class f9 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue<wa> b = new ConcurrentLinkedQueue<>();
    public final ReentrantReadWriteLock c;
    public final ReentrantReadWriteLock.ReadLock d;
    public final ReentrantReadWriteLock.WriteLock e;

    public interface a<T> {
        void a(o9<AcApiResponse<T>> o9Var);
    }

    public f9() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
    }

    public static /* synthetic */ void a(String str, wa waVar, AcApiResponse acApiResponse) {
        AcLogUtil.i("AcApiSchedulerHelper", "broadcast result ", str);
        waVar.a().call(acApiResponse);
    }

    public static /* synthetic */ void b(f9 f9Var, final AcApiResponse acApiResponse) {
        f9Var.e.lock();
        while (true) {
            try {
                final wa waVarPoll = f9Var.b.poll();
                if (waVarPoll == null) {
                    return;
                }
                final String strB = waVarPoll.b();
                zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.e9
                    @Override // java.lang.Runnable
                    public final void run() {
                        f9.a(strB, waVarPoll, acApiResponse);
                    }
                });
            } finally {
                f9Var.a.set(false);
                f9Var.e.unlock();
            }
        }
    }

    public <T> void d(String str, final o9<AcApiResponse<T>> o9Var, a<T> aVar) {
        wa waVar = new wa(str, new o9() { // from class: com.oplus.aiunit.vision.c9
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                o9Var.call((AcApiResponse) obj);
            }
        });
        this.d.lock();
        try {
            this.b.add(waVar);
            if (!this.a.compareAndSet(false, true)) {
                AcLogUtil.i("AcApiSchedulerHelper", " api call in-flight, queued. size: " + this.b.size(), str);
                return;
            }
            this.d.unlock();
            AcLogUtil.i("AcApiSchedulerHelper", " executing api task " + this, str);
            aVar.a(new o9() { // from class: com.oplus.aiunit.vision.d9
                @Override // com.oplus.aiunit.vision.o9
                public final void call(Object obj) {
                    f9.b(this.a, (AcApiResponse) obj);
                }
            });
        } finally {
            this.d.unlock();
        }
    }
}
