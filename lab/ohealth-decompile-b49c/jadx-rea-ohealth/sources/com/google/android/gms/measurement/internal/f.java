package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.n3r;
import com.oplus.aiunit.vision.ntr;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* loaded from: classes3.dex */
public final class f<V> extends FutureTask<V> implements Comparable<f<V>> {
    public final long i;
    public final boolean j;
    public final String k;
    public final /* synthetic */ ntr l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ntr ntrVar, Runnable runnable, boolean z, String str) {
        super(n3r.a().a(runnable), null);
        this.l = ntrVar;
        ise.l(str);
        long andIncrement = ntr.l.getAndIncrement();
        this.i = andIncrement;
        this.k = str;
        this.j = z;
        if (andIncrement == Long.MAX_VALUE) {
            ntrVar.zzj().B().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(@NonNull Object obj) {
        f fVar = (f) obj;
        boolean z = this.j;
        if (z != fVar.j) {
            return z ? -1 : 1;
        }
        long j = this.i;
        long j2 = fVar.i;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.l.zzj().D().b("Two tasks share the same index. index", Long.valueOf(this.i));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.l.zzj().B().b(this.k, th);
        if ((th instanceof zzhf) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ntr ntrVar, Callable<V> callable, boolean z, String str) {
        super(n3r.a().b(callable));
        this.l = ntrVar;
        ise.l(str);
        long andIncrement = ntr.l.getAndIncrement();
        this.i = andIncrement;
        this.k = str;
        this.j = z;
        if (andIncrement == Long.MAX_VALUE) {
            ntrVar.zzj().B().a("Tasks index overflow");
        }
    }
}
