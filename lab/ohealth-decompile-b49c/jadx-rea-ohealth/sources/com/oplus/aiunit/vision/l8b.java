package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicBoolean;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes9.dex */
public abstract class l8b implements io.reactivex.rxjava3.disposables.a {
    public final AtomicBoolean i = new AtomicBoolean();

    public abstract void a();

    @Override // io.reactivex.rxjava3.disposables.a
    public final void dispose() {
        if (this.i.compareAndSet(false, true)) {
            if (vv0.b()) {
                a();
            } else {
                oc0.b().scheduleDirect(new Runnable() { // from class: com.oplus.aiunit.vision.k8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.a();
                    }
                });
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return this.i.get();
    }
}
