package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes9.dex */
public class qyg<R> implements ha8<R>, syg<R> {
    public static final a s = new a();
    public final int i;
    public final int j;
    public final boolean k;
    public final a l;

    @Nullable
    @GuardedBy("this")
    public R m;

    @Nullable
    @GuardedBy("this")
    public gxg n;

    @GuardedBy("this")
    public boolean o;

    @GuardedBy("this")
    public boolean p;

    @GuardedBy("this")
    public boolean q;

    @Nullable
    @GuardedBy("this")
    public GlideException r;

    @VisibleForTesting
    public static class a {
        public void a(Object obj) {
            obj.notifyAll();
        }

        public void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    public qyg(int i, int i2) {
        this(i, i2, true, s);
    }

    @Override // com.oplus.aiunit.vision.ikm
    public synchronized void a(@Nullable gxg gxgVar) {
        this.n = gxgVar;
    }

    @Override // com.oplus.aiunit.vision.syg
    public synchronized boolean b(@Nullable GlideException glideException, Object obj, @NonNull ikm<R> ikmVar, boolean z) {
        this.q = true;
        this.r = glideException;
        this.l.a(this);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void c(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.o = true;
                this.l.a(this);
                gxg gxgVar = null;
                if (z) {
                    gxg gxgVar2 = this.n;
                    this.n = null;
                    gxgVar = gxgVar2;
                }
                if (gxgVar != null) {
                    gxgVar.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void d(@NonNull bqi bqiVar) {
    }

    @Override // com.oplus.aiunit.vision.syg
    public synchronized boolean e(@NonNull R r, @NonNull Object obj, ikm<R> ikmVar, @NonNull DataSource dataSource, boolean z) {
        this.p = true;
        this.m = r;
        this.l.a(this);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public synchronized void f(@NonNull R r, @Nullable utn<? super R> utnVar) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void g(@Nullable Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public R get() throws ExecutionException, InterruptedException {
        try {
            return j(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.oplus.aiunit.vision.ikm
    @Nullable
    public synchronized gxg getRequest() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.ikm
    public synchronized void h(@Nullable Drawable drawable) {
    }

    @Override // com.oplus.aiunit.vision.ikm
    public void i(@NonNull bqi bqiVar) {
        bqiVar.d(this.i, this.j);
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.o;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isDone() {
        boolean z;
        if (this.o || this.p) {
            z = true;
        } else if (!this.q) {
            z = false;
        }
        return z;
    }

    public final synchronized R j(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.k && !isDone()) {
                e9o.a();
            }
            if (this.o) {
                throw new CancellationException();
            }
            if (this.q) {
                throw new ExecutionException(this.r);
            }
            if (this.p) {
                return this.m;
            }
            if (l == null) {
                this.l.b(this, 0L);
            } else if (l.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.l.b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.q) {
                throw new ExecutionException(this.r);
            }
            if (this.o) {
                throw new CancellationException();
            }
            if (!this.p) {
                throw new TimeoutException();
            }
            return this.m;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStop() {
    }

    public String toString() {
        gxg gxgVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                gxgVar = null;
                if (this.o) {
                    str = "CANCELLED";
                } else if (this.q) {
                    str = "FAILURE";
                } else if (this.p) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    gxgVar = this.n;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (gxgVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + gxgVar + "]]";
    }

    public qyg(int i, int i2, boolean z, a aVar) {
        this.i = i;
        this.j = i2;
        this.k = z;
        this.l = aVar;
    }

    @Override // java.util.concurrent.Future
    public R get(long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return j(Long.valueOf(timeUnit.toMillis(j)));
    }
}
