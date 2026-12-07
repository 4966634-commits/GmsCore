package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzcai implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues((String) ((Map.Entry) obj2).getKey(), (String) ((Map.Entry) obj).getKey());
    }
}
