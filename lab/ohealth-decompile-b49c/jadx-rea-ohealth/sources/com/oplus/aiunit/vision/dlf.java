package com.oplus.aiunit.vision;

import com.google.common.collect.Range;
import java.lang.Comparable;
import java.util.Map;

/* loaded from: classes4.dex */
public interface dlf<K extends Comparable, V> {
    Map<Range<K>, V> asMapOfRanges();
}
