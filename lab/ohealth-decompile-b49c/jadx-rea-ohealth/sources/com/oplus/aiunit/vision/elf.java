package com.oplus.aiunit.vision;

import com.google.common.collect.Range;
import java.lang.Comparable;
import java.util.Set;

/* loaded from: classes4.dex */
public interface elf<C extends Comparable> {
    Set<Range<C>> asRanges();

    elf<C> complement();

    boolean encloses(Range<C> range);

    boolean isEmpty();

    void removeAll(elf<C> elfVar);

    elf<C> subRangeSet(Range<C> range);
}
