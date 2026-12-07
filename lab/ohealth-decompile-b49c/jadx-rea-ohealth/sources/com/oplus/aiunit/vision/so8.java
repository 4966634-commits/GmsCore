package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.oplus.aiunit.vision.fqh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class so8 extends fqh {
    public final Handler i;
    public final boolean j;

    public static final class a extends fqh.c {
        public final Handler i;
        public final boolean j;
        public volatile boolean k;

        public a(Handler handler, boolean z) {
            this.i = handler;
            this.j = z;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k = true;
            this.i.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        @SuppressLint({"NewApi"})
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.k) {
                return io.reactivex.rxjava3.disposables.a.u();
            }
            b bVar = new b(this.i, gfh.x(runnable));
            Message messageObtain = Message.obtain(this.i, bVar);
            messageObtain.obj = this;
            if (this.j) {
                messageObtain.setAsynchronous(true);
            }
            this.i.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.k) {
                return bVar;
            }
            this.i.removeCallbacks(bVar);
            return io.reactivex.rxjava3.disposables.a.u();
        }
    }

    public static final class b implements Runnable, io.reactivex.rxjava3.disposables.a {
        public final Handler i;
        public final Runnable j;
        public volatile boolean k;

        public b(Handler handler, Runnable runnable) {
            this.i = handler;
            this.j = runnable;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.i.removeCallbacks(this);
            this.k = true;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.j.run();
            } catch (Throwable th) {
                gfh.u(th);
            }
        }
    }

    public so8(Handler handler, boolean z) {
        this.i = handler;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new a(this.i, this.j);
    }

    @Override // com.oplus.aiunit.vision.fqh
    @SuppressLint({"NewApi"})
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.i, gfh.x(runnable));
        Message messageObtain = Message.obtain(this.i, bVar);
        if (this.j) {
            messageObtain.setAsynchronous(true);
        }
        this.i.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
