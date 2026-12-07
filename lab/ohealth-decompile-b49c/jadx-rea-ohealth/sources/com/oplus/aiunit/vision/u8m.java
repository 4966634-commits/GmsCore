package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.CommonBackBean;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class u8m extends yv0<CommonBackBean> {
    public final CountDownLatch i = new CountDownLatch(1);
    public final AtomicBoolean j = new AtomicBoolean(false);

    public boolean a() throws InterruptedException {
        try {
            this.i.await(60L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            fjm.c("SyncObserver", "result: ex " + e);
        }
        return this.j.get();
    }

    @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        super.onError(th);
        this.j.set(false);
        if (this.i.getCount() > 0) {
            this.i.countDown();
        }
    }

    @Override // com.oplus.aiunit.vision.yv0
    public void next(CommonBackBean commonBackBean) {
        f2b.o("SyncObserver", "Save data result code=" + commonBackBean.getErrorCode());
        this.j.set(commonBackBean.getErrorCode() == 0);
        if (this.i.getCount() > 0) {
            this.i.countDown();
        }
    }
}
