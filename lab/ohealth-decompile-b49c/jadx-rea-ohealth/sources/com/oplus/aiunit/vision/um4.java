package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;

/* loaded from: classes8.dex */
public abstract class um4<T> implements bed<DBBaseResponse<T>> {
    public void a(DBBaseResponse dBBaseResponse) {
    }

    public abstract void b(Throwable th, String str);

    @Override // com.oplus.aiunit.vision.bed
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onNext(DBBaseResponse<T> dBBaseResponse) {
        try {
            if (dBBaseResponse.getErrorCode() == 0) {
                d(dBBaseResponse.getBody());
                return;
            }
            b(new Exception(dBBaseResponse.getMessage()), dBBaseResponse.getErrorCode() + ":" + dBBaseResponse.getMessage());
            a(dBBaseResponse);
        } catch (Exception e) {
            wm4.b("BaseObserver", "onNext Error!!!:" + e.getMessage());
        }
    }

    public abstract void d(T t);

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        b(th, q42.syncCloudEncrypt.X(th));
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
    }
}
