package io.reactivex.rxjava3.internal.disposables;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.ijb;

/* loaded from: classes12.dex */
public enum EmptyDisposable implements c6f<Object> {
    INSTANCE,
    NEVER;

    public static void complete(bed<?> bedVar) {
        bedVar.onSubscribe(INSTANCE);
        bedVar.onComplete();
    }

    public static void error(Throwable th, bed<?> bedVar) {
        bedVar.onSubscribe(INSTANCE);
        bedVar.onError(th);
    }

    @Override // com.oplus.aiunit.vision.sji
    public void clear() {
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.oplus.aiunit.vision.sji
    public Object poll() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(ijb<?> ijbVar) {
        ijbVar.onSubscribe(INSTANCE);
        ijbVar.onComplete();
    }

    public static void error(Throwable th, bl3 bl3Var) {
        bl3Var.onSubscribe(INSTANCE);
        bl3Var.onError(th);
    }

    public static void complete(bl3 bl3Var) {
        bl3Var.onSubscribe(INSTANCE);
        bl3Var.onComplete();
    }

    public static void error(Throwable th, eli<?> eliVar) {
        eliVar.onSubscribe(INSTANCE);
        eliVar.onError(th);
    }

    public static void error(Throwable th, ijb<?> ijbVar) {
        ijbVar.onSubscribe(INSTANCE);
        ijbVar.onError(th);
    }
}
