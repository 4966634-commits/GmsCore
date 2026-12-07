package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* loaded from: classes3.dex */
public final class zzegw implements Comparator {
    final /* synthetic */ Comparator zza;

    public zzegw(Comparator comparator) {
        this.zza = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.zza.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        return ComparisonsKt.compareValues(Boolean.valueOf(((zzegc) obj).zzc().getDeviceInfo().playbackType == 0), Boolean.valueOf(((zzegc) obj2).zzc().getDeviceInfo().playbackType == 0));
    }
}
