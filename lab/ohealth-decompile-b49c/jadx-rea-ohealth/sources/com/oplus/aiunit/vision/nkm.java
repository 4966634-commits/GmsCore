package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public abstract class nkm<TResult> {
    @NonNull
    public nkm<TResult> a(@NonNull Executor executor, @NonNull kfd kfdVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public nkm<TResult> b(@NonNull lfd<TResult> lfdVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public nkm<TResult> c(@NonNull Executor executor, @NonNull lfd<TResult> lfdVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    public abstract nkm<TResult> d(@NonNull tfd tfdVar);

    @NonNull
    public abstract nkm<TResult> e(@NonNull Executor executor, @NonNull tfd tfdVar);

    @NonNull
    public abstract nkm<TResult> f(@NonNull qgd<? super TResult> qgdVar);

    @NonNull
    public abstract nkm<TResult> g(@NonNull Executor executor, @NonNull qgd<? super TResult> qgdVar);

    @NonNull
    public <TContinuationResult> nkm<TContinuationResult> h(@NonNull b74<TResult, TContinuationResult> b74Var) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> nkm<TContinuationResult> i(@NonNull Executor executor, @NonNull b74<TResult, TContinuationResult> b74Var) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    public <TContinuationResult> nkm<TContinuationResult> j(@NonNull Executor executor, @NonNull b74<TResult, nkm<TContinuationResult>> b74Var) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @Nullable
    public abstract Exception k();

    public abstract TResult l();

    public abstract <X extends Throwable> TResult m(@NonNull Class<X> cls) throws Throwable;

    public abstract boolean n();

    public abstract boolean o();

    public abstract boolean p();

    @NonNull
    public <TContinuationResult> nkm<TContinuationResult> q(@NonNull ntl<TResult, TContinuationResult> ntlVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    public <TContinuationResult> nkm<TContinuationResult> r(@NonNull Executor executor, @NonNull ntl<TResult, TContinuationResult> ntlVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
