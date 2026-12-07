package com.oplus.wearable.linkservice.sdk.internal;

import android.os.RemoteException;
import com.oplus.aiunit.vision.jbe;
import com.oplus.aiunit.vision.n2h;
import com.oplus.wearable.linkservice.sdk.IWearableCallback;
import com.oplus.wearable.linkservice.sdk.common.Status;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
class PendingResultImpl extends IWearableCallback.Stub implements jbe {
    CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private boolean mSuccess;

    public n2h await() throws InterruptedException {
        try {
            this.mCountDownLatch.await();
            return this.mSuccess ? Status.SUCCESS : Status.TIMEOUT;
        } catch (InterruptedException unused) {
            return Status.INTERRUPTED;
        }
    }

    @Override // com.oplus.wearable.linkservice.sdk.IWearableCallback
    public void onResult(Status status) throws RemoteException {
        this.mSuccess = status == Status.SUCCESS;
        this.mCountDownLatch.countDown();
    }

    public n2h await(long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            this.mCountDownLatch.await(j, timeUnit);
            if (this.mSuccess) {
                return Status.SUCCESS;
            }
            return Status.TIMEOUT;
        } catch (InterruptedException unused) {
            return Status.INTERRUPTED;
        }
    }
}
