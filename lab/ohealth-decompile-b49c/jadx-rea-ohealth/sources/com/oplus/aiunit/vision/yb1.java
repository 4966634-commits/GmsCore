package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;

/* loaded from: classes10.dex */
public abstract class yb1<T> implements bed<BaseResponse<T>> {
    public void a(BaseResponse baseResponse) {
    }

    public abstract void b(Throwable th, String str);

    @Override // com.oplus.aiunit.vision.bed
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onNext(BaseResponse<T> baseResponse) {
        try {
            if (baseResponse.getErrorCode() == 0) {
                d(baseResponse.getBody());
                return;
            }
            b(new Exception(baseResponse.getMessage()), baseResponse.getErrorCode() + ":" + baseResponse.getMessage());
            a(baseResponse);
        } catch (Exception e) {
            f2b.g("BaseObserver", "onNext Error!!!:" + e.getMessage());
        }
    }

    public abstract void d(T t);

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        b(th, t17.b(th));
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
    }
}
