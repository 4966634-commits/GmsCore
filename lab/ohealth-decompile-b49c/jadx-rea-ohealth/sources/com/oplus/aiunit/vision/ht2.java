package com.oplus.aiunit.vision;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes9.dex */
public class ht2 extends CountDownLatch {
    public ht2(int i) {
        super(i);
    }

    public void a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
