package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes12.dex */
public final class osc extends fqh {
    public static final RxThreadFactory j = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));
    public final ThreadFactory i;

    public osc() {
        this(j);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new io.reactivex.rxjava3.internal.schedulers.a(this.i);
    }

    public osc(ThreadFactory threadFactory) {
        this.i = threadFactory;
    }
}
