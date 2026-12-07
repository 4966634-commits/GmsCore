package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class o09 extends fqh.c {
    public final String i;
    public final fqh.c j;

    public o09(String str, fqh.c cVar) {
        this.i = str;
        this.j = cVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.j.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.j.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.fqh.c
    public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.j.schedule(new nz8(this.i, runnable), j, timeUnit);
    }
}
