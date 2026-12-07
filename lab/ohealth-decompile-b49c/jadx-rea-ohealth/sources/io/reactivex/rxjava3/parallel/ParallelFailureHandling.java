package io.reactivex.rxjava3.parallel;

import com.oplus.aiunit.vision.mk1;

/* loaded from: classes12.dex */
public enum ParallelFailureHandling implements mk1<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // com.oplus.aiunit.vision.mk1
    public ParallelFailureHandling apply(Long l, Throwable th) {
        return this;
    }
}
