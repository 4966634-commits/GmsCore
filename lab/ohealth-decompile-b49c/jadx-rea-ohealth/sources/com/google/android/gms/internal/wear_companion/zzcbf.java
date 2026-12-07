package com.google.android.gms.internal.wear_companion;

import java.io.File;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzcbf implements Comparator {
    final /* synthetic */ Map zza;

    public zzcbf(Map map) {
        this.zza = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Map map = this.zza;
        return ComparisonsKt.compareValues((Long) map.get((File) obj2), (Long) map.get((File) obj));
    }
}
