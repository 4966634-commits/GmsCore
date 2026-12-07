package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.rcr;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzemx implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(Boolean.valueOf((rcr.a(obj2).getFlags() & 4) != 0), Boolean.valueOf((rcr.a(obj).getFlags() & 4) != 0));
    }
}
