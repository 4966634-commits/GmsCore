package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzilw implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(((zzilv) obj).zza(), ((zzilv) obj2).zza());
    }
}
