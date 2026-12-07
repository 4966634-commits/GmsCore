package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ICancelToken;
import com.oplus.aiunit.vision.ceq;
import com.oplus.aiunit.vision.deq;
import com.oplus.aiunit.vision.fgq;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.hgq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ktn;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.r2h;
import com.oplus.aiunit.vision.sug;
import com.oplus.aiunit.vision.x2h;
import com.oplus.aiunit.vision.xfq;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@KeepName
/* loaded from: classes3.dex */
public abstract class BasePendingResult<R extends p2h> extends hbe<R> {
    static final ThreadLocal zaa = new fgq();
    public static final /* synthetic */ int zad = 0;

    @KeepName
    private hgq resultGuardian;

    @NonNull
    protected final a zab;

    @NonNull
    protected final WeakReference zac;
    private final Object zae;
    private final CountDownLatch zaf;
    private final ArrayList zag;

    @Nullable
    private r2h zah;
    private final AtomicReference zai;

    @Nullable
    private p2h zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;

    @Nullable
    private ICancelToken zao;
    private volatile ceq zap;
    private boolean zaq;

    @VisibleForTesting
    public static class a<R extends p2h> extends xfq {
        public a() {
            this(Looper.getMainLooper());
        }

        public final void a(@NonNull r2h r2hVar, @NonNull p2h p2hVar) {
            int i = BasePendingResult.zad;
            sendMessage(obtainMessage(1, new Pair((r2h) ise.l(r2hVar), p2hVar)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i != 1) {
                if (i == 2) {
                    ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
                sb.append("Don't know how to handle message: ");
                sb.append(i);
                Log.wtf("BasePendingResult", sb.toString(), new Exception());
                return;
            }
            Pair pair = (Pair) message.obj;
            r2h r2hVar = (r2h) pair.first;
            p2h p2hVar = (p2h) pair.second;
            try {
                r2hVar.a(p2hVar);
            } catch (RuntimeException e) {
                BasePendingResult.zal(p2hVar);
                throw e;
            }
        }

        public a(@NonNull Looper looper) {
            super(looper);
        }
    }

    @Deprecated
    public BasePendingResult() {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(Looper.getMainLooper());
        this.zac = new WeakReference(null);
    }

    private final p2h zaa() {
        p2h p2hVar;
        synchronized (this.zae) {
            ise.s(!this.zal, "Result has already been consumed.");
            ise.s(isReady(), "Result is not ready.");
            p2hVar = this.zaj;
            this.zaj = null;
            this.zah = null;
            this.zal = true;
        }
        if (((deq) this.zai.getAndSet(null)) == null) {
            return (p2h) ise.l(p2hVar);
        }
        throw null;
    }

    private final void zab(p2h p2hVar) {
        this.zaj = p2hVar;
        this.zak = p2hVar.getStatus();
        this.zao = null;
        this.zaf.countDown();
        if (this.zam) {
            this.zah = null;
        } else {
            r2h r2hVar = this.zah;
            if (r2hVar != null) {
                a aVar = this.zab;
                aVar.removeMessages(2);
                aVar.a(r2hVar, zaa());
            } else if (this.zaj instanceof sug) {
                this.resultGuardian = new hgq(this, null);
            }
        }
        ArrayList arrayList = this.zag;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hbe.a) arrayList.get(i)).a(this.zak);
        }
        arrayList.clear();
    }

    public static void zal(@Nullable p2h p2hVar) {
        if (p2hVar instanceof sug) {
            try {
                ((sug) p2hVar).release();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(p2hVar)), e);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void addStatusListener(@NonNull hbe.a aVar) {
        ise.b(aVar != null, "Callback cannot be null.");
        synchronized (this.zae) {
            try {
                if (isReady()) {
                    aVar.a(this.zak);
                } else {
                    this.zag.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    @NonNull
    public final R await() throws InterruptedException {
        ise.k("await must not be called on the UI thread");
        ise.s(!this.zal, "Result has already been consumed");
        ise.s(this.zap == null, "Cannot await if then() has been called.");
        try {
            this.zaf.await();
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        }
        ise.s(isReady(), "Result is not ready.");
        return (R) zaa();
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void cancel() {
        synchronized (this.zae) {
            if (!this.zam && !this.zal) {
                ICancelToken iCancelToken = this.zao;
                if (iCancelToken != null) {
                    try {
                        iCancelToken.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                zal(this.zaj);
                this.zam = true;
                zab(createFailedResult(Status.RESULT_CANCELED));
            }
        }
    }

    @NonNull
    public abstract R createFailedResult(@NonNull Status status);

    @Deprecated
    public final void forceFailureUnlessReady(@NonNull Status status) {
        synchronized (this.zae) {
            try {
                if (!isReady()) {
                    setResult(createFailedResult(status));
                    this.zan = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final boolean isCanceled() {
        boolean z;
        synchronized (this.zae) {
            z = this.zam;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zaf.getCount() == 0;
    }

    public final void setCancelToken(@NonNull ICancelToken iCancelToken) {
        synchronized (this.zae) {
            this.zao = iCancelToken;
        }
    }

    public final void setResult(@NonNull R r) {
        synchronized (this.zae) {
            try {
                if (this.zan || this.zam) {
                    zal(r);
                    return;
                }
                isReady();
                ise.s(!isReady(), "Results have already been set");
                ise.s(!this.zal, "Result has already been consumed");
                zab(r);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void setResultCallback(@Nullable r2h<? super R> r2hVar) {
        synchronized (this.zae) {
            try {
                if (r2hVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z = true;
                ise.s(!this.zal, "Result has already been consumed.");
                if (this.zap != null) {
                    z = false;
                }
                ise.s(z, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(r2hVar, zaa());
                } else {
                    this.zah = r2hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    @NonNull
    public final <S extends p2h> ktn<S> then(@NonNull x2h<? super R, ? extends S> x2hVar) {
        ktn<S> ktnVarB;
        ise.s(!this.zal, "Result has already been consumed.");
        synchronized (this.zae) {
            try {
                ise.s(this.zap == null, "Cannot call then() twice.");
                ise.s(this.zah == null, "Cannot call then() if callbacks are set.");
                ise.s(!this.zam, "Cannot call then() if result was canceled.");
                this.zaq = true;
                this.zap = new ceq(this.zac);
                ktnVarB = this.zap.b(x2hVar);
                if (isReady()) {
                    this.zab.a(this.zap, zaa());
                } else {
                    this.zah = this.zap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ktnVarB;
    }

    public final boolean zaj() {
        boolean zIsCanceled;
        synchronized (this.zae) {
            try {
                if (((com.google.android.gms.common.api.c) this.zac.get()) == null || !this.zaq) {
                    cancel();
                }
                zIsCanceled = isCanceled();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIsCanceled;
    }

    public final void zak() {
        boolean z = true;
        if (!this.zaq && !((Boolean) zaa.get()).booleanValue()) {
            z = false;
        }
        this.zaq = z;
    }

    public final /* synthetic */ p2h zam() {
        return this.zaj;
    }

    public final void zan(@Nullable deq deqVar) {
        this.zai.set(deqVar);
    }

    @Deprecated
    public BasePendingResult(@NonNull Looper looper) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(looper);
        this.zac = new WeakReference(null);
    }

    @Override // com.oplus.aiunit.vision.hbe
    @NonNull
    public final R await(long j, @NonNull TimeUnit timeUnit) {
        if (j > 0) {
            ise.k("await must not be called on the UI thread when time is greater than zero.");
        }
        ise.s(!this.zal, "Result has already been consumed.");
        ise.s(this.zap == null, "Cannot await if then() has been called.");
        try {
            if (!this.zaf.await(j, timeUnit)) {
                forceFailureUnlessReady(Status.RESULT_TIMEOUT);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
        }
        ise.s(isReady(), "Result is not ready.");
        return (R) zaa();
    }

    @Override // com.oplus.aiunit.vision.hbe
    public final void setResultCallback(@NonNull r2h<? super R> r2hVar, long j, @NonNull TimeUnit timeUnit) {
        synchronized (this.zae) {
            try {
                if (r2hVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z = true;
                ise.s(!this.zal, "Result has already been consumed.");
                if (this.zap != null) {
                    z = false;
                }
                ise.s(z, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(r2hVar, zaa());
                } else {
                    this.zah = r2hVar;
                    a aVar = this.zab;
                    aVar.sendMessageDelayed(aVar.obtainMessage(2, this), timeUnit.toMillis(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public BasePendingResult(@Nullable com.google.android.gms.common.api.c cVar) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = new a(cVar != null ? cVar.d() : Looper.getMainLooper());
        this.zac = new WeakReference(cVar);
    }

    @VisibleForTesting
    public BasePendingResult(@NonNull a<R> aVar) {
        this.zae = new Object();
        this.zaf = new CountDownLatch(1);
        this.zag = new ArrayList();
        this.zai = new AtomicReference();
        this.zaq = false;
        this.zab = (a) ise.m(aVar, "CallbackHandler must not be null");
        this.zac = new WeakReference(null);
    }
}
