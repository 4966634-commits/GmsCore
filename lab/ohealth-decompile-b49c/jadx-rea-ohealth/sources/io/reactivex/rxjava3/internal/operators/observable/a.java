package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.gk8;

/* loaded from: classes12.dex */
public final class a<K, T> extends gk8<K, T> {
    public final ObservableGroupBy$State<T, K> j;

    public a(K k, ObservableGroupBy$State<T, K> observableGroupBy$State) {
        super(k);
        this.j = observableGroupBy$State;
    }

    public static <T, K> a<K, T> f1(K k, int i, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, boolean z) {
        return new a<>(k, new ObservableGroupBy$State(i, observableGroupBy$GroupByObserver, k, z));
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.j.subscribe(bedVar);
    }

    public void onComplete() {
        this.j.onComplete();
    }

    public void onError(Throwable th) {
        this.j.onError(th);
    }

    public void onNext(T t) {
        this.j.onNext(t);
    }
}
