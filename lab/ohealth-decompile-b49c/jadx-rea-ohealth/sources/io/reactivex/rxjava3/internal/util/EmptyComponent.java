package io.reactivex.rxjava3.internal.util;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;

/* loaded from: classes12.dex */
public enum EmptyComponent implements v28<Object>, bed<Object>, ijb<Object>, eli<Object>, bl3, ktl, a {
    INSTANCE;

    public static <T> bed<T> asObserver() {
        return INSTANCE;
    }

    public static <T> itl<T> asSubscriber() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        gfh.u(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(Object obj) {
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        aVar.dispose();
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(Object obj) {
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        ktlVar.cancel();
    }
}
