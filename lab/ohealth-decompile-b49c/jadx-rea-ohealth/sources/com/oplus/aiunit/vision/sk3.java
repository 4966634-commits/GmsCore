package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import io.reactivex.rxjava3.internal.observers.EmptyCompletableObserver;
import io.reactivex.rxjava3.internal.operators.completable.CompletableCreate;
import io.reactivex.rxjava3.internal.operators.completable.CompletableSubscribeOn;
import java.util.Objects;
import java.util.concurrent.Future;

/* loaded from: classes12.dex */
public abstract class sk3 implements dl3 {
    public static sk3 b() {
        return gfh.m(wk3.i);
    }

    public static sk3 c(cl3 cl3Var) {
        Objects.requireNonNull(cl3Var, "source is null");
        return gfh.m(new CompletableCreate(cl3Var));
    }

    public static sk3 d(gxl<? extends dl3> gxlVar) {
        Objects.requireNonNull(gxlVar, "supplier is null");
        return gfh.m(new uk3(gxlVar));
    }

    public static sk3 e(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return gfh.m(new xk3(th));
    }

    public static sk3 f(qr qrVar) {
        Objects.requireNonNull(qrVar, "action is null");
        return gfh.m(new yk3(qrVar));
    }

    public static sk3 g(Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return f(Functions.f(future));
    }

    public static NullPointerException l(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @Override // com.oplus.aiunit.vision.dl3
    public final void a(bl3 bl3Var) {
        Objects.requireNonNull(bl3Var, "observer is null");
        try {
            bl3 bl3VarZ = gfh.z(this, bl3Var);
            Objects.requireNonNull(bl3VarZ, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            j(bl3VarZ);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
            throw l(th);
        }
    }

    public final io.reactivex.rxjava3.disposables.a h() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        a(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    public final io.reactivex.rxjava3.disposables.a i(qr qrVar, a04<? super Throwable> a04Var) {
        Objects.requireNonNull(a04Var, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(a04Var, qrVar);
        a(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    public abstract void j(bl3 bl3Var);

    public final sk3 k(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.m(new CompletableSubscribeOn(this, fqhVar));
    }
}
