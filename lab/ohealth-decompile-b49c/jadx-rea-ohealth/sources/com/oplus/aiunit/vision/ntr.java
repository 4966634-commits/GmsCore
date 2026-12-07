package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.Nullable;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ntr extends tzr {
    public static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);

    @Nullable
    public fur c;

    @Nullable
    public fur d;
    public final PriorityBlockingQueue<com.google.android.gms.measurement.internal.f<?>> e;
    public final BlockingQueue<com.google.android.gms.measurement.internal.f<?>> f;
    public final Thread.UncaughtExceptionHandler g;
    public final Thread.UncaughtExceptionHandler h;
    public final Object i;
    public final Semaphore j;
    public volatile boolean k;

    public ntr(bur burVar) {
        super(burVar);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue<>();
        this.f = new LinkedBlockingQueue();
        this.g = new wtr(this, "Thread death: Uncaught exception on worker thread");
        this.h = new wtr(this, "Thread death: Uncaught exception on network thread");
    }

    public final void B(Runnable runnable) throws IllegalStateException {
        k();
        ise.l(runnable);
        s(new com.google.android.gms.measurement.internal.f<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean E() {
        return Thread.currentThread() == this.c;
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final void g() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final void i() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.oplus.aiunit.vision.tzr
    public final boolean o() {
        return false;
    }

    @Nullable
    public final <T> T q(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            zzl().y(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                zzj().G().a("Interrupted waiting for " + str);
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            zzj().G().a("Timed out waiting for " + str);
        }
        return t;
    }

    public final <V> Future<V> r(Callable<V> callable) throws IllegalStateException {
        k();
        ise.l(callable);
        com.google.android.gms.measurement.internal.f<?> fVar = new com.google.android.gms.measurement.internal.f<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.c) {
            s(fVar);
            return fVar;
        }
        if (!this.e.isEmpty()) {
            zzj().G().a("Callable skipped the worker queue.");
        }
        fVar.run();
        return fVar;
    }

    public final void s(com.google.android.gms.measurement.internal.f<?> fVar) {
        synchronized (this.i) {
            try {
                this.e.add(fVar);
                fur furVar = this.c;
                if (furVar == null) {
                    fur furVar2 = new fur(this, "Measurement Worker", this.e);
                    this.c = furVar2;
                    furVar2.setUncaughtExceptionHandler(this.g);
                    this.c.start();
                } else {
                    furVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Runnable runnable) throws IllegalStateException {
        k();
        ise.l(runnable);
        com.google.android.gms.measurement.internal.f<?> fVar = new com.google.android.gms.measurement.internal.f<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            try {
                this.f.add(fVar);
                fur furVar = this.d;
                if (furVar == null) {
                    fur furVar2 = new fur(this, "Measurement Network", this.f);
                    this.d = furVar2;
                    furVar2.setUncaughtExceptionHandler(this.h);
                    this.d.start();
                } else {
                    furVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <V> Future<V> w(Callable<V> callable) throws IllegalStateException {
        k();
        ise.l(callable);
        com.google.android.gms.measurement.internal.f<?> fVar = new com.google.android.gms.measurement.internal.f<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            fVar.run();
            return fVar;
        }
        s(fVar);
        return fVar;
    }

    public final void y(Runnable runnable) throws IllegalStateException {
        k();
        ise.l(runnable);
        s(new com.google.android.gms.measurement.internal.f<>(this, runnable, false, "Task exception on worker thread"));
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
