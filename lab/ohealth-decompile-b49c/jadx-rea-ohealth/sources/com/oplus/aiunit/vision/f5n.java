package com.oplus.aiunit.vision;

import java.util.Map;
import org.threeten.bp.format.ResolverStyle;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public interface f5n {
    <R extends a5n> R adjustInto(R r, long j);

    long getFrom(b5n b5nVar);

    boolean isDateBased();

    boolean isSupportedBy(b5n b5nVar);

    boolean isTimeBased();

    ValueRange range();

    ValueRange rangeRefinedBy(b5n b5nVar);

    b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle);
}
