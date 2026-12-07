package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import com.oplus.aiunit.vision.dgs;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.lt2;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.r7a;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.tg8;
import com.oplus.aiunit.vision.w6b;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, LifecycleObserver, AutoCloseable {
    public static final tg8 n = new tg8("MobileVisionBase", "");
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final w6b j;
    public final lt2 k;
    public final Executor l;
    public final nkm m;

    public MobileVisionBase(@NonNull w6b<DetectionResultT, r7a> w6bVar, @NonNull Executor executor) {
        this.j = w6bVar;
        lt2 lt2Var = new lt2();
        this.k = lt2Var;
        this.l = executor;
        w6bVar.c();
        this.m = w6bVar.a(executor, new Callable() { // from class: com.oplus.aiunit.vision.csq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                tg8 tg8Var = MobileVisionBase.n;
                return null;
            }
        }, lt2Var.b()).d(new tfd() { // from class: com.oplus.aiunit.vision.vyq
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                MobileVisionBase.n.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    public final /* synthetic */ Object B(r7a r7aVar) throws Exception {
        dgs dgsVarS = dgs.S("detectorTaskWithResource#run");
        dgsVarS.v();
        try {
            Object objI = this.j.i(r7aVar);
            dgsVarS.close();
            return objI;
        } catch (Throwable th) {
            try {
                dgsVarS.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (this.i.getAndSet(true)) {
            return;
        }
        this.k.a();
        this.j.e(this.l);
    }

    @NonNull
    public synchronized nkm<DetectionResultT> v(@NonNull final r7a r7aVar) {
        ise.m(r7aVar, "InputImage can not be null");
        if (this.i.get()) {
            return mmm.e(new MlKitException("This detector is already closed!", 14));
        }
        if (r7aVar.k() < 32 || r7aVar.g() < 32) {
            return mmm.e(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.j.a(this.l, new Callable() { // from class: com.oplus.aiunit.vision.qhq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.B(r7aVar);
            }
        }, this.k.b());
    }
}
