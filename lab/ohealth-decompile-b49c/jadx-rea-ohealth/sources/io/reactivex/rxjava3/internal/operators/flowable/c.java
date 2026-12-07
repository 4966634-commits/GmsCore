package io.reactivex.rxjava3.internal.operators.flowable;

/* loaded from: classes12.dex */
public interface c<T> {
    void complete();

    void error(Throwable th);

    void next(T t);

    void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription);
}
