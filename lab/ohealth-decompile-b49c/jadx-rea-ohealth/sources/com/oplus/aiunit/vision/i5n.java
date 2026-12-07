package com.oplus.aiunit.vision;

import org.threeten.bp.Duration;

/* loaded from: classes6.dex */
public interface i5n {
    <R extends a5n> R addTo(R r, long j);

    long between(a5n a5nVar, a5n a5nVar2);

    Duration getDuration();

    boolean isDateBased();

    boolean isDurationEstimated();

    boolean isSupportedBy(a5n a5nVar);

    boolean isTimeBased();
}
