package com.oplus.aiunit.vision;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class mrq extends Thread {
    public final WeakReference<AdvertisingIdClient> i;
    public final long j;
    public final CountDownLatch k = new CountDownLatch(1);
    public boolean l = false;

    public mrq(AdvertisingIdClient advertisingIdClient, long j) {
        this.i = new WeakReference<>(advertisingIdClient);
        this.j = j;
        start();
    }

    public final void a() {
        AdvertisingIdClient advertisingIdClient = this.i.get();
        if (advertisingIdClient != null) {
            advertisingIdClient.zza();
            this.l = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.k.await(this.j, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
