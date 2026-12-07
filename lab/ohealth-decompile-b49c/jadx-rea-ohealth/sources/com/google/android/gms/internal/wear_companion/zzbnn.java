package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzbnn {
    private final List zza;
    private final List zzb;

    public zzbnn(List levelDurations) {
        Intrinsics.checkNotNullParameter(levelDurations, "levelDurations");
        List list = levelDurations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long rawValue = ((Duration) it.next()).getRawValue();
            if (!Duration.m6238isInfiniteimpl(rawValue)) {
                rawValue = DurationKt.toDuration(Duration.m6225getInWholeMinutesimpl(rawValue), DurationUnit.MINUTES);
            }
            arrayList.add(Duration.m6211boximpl(rawValue));
        }
        this.zza = arrayList;
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            long rawValue2 = ((Duration) it2.next()).getRawValue();
            arrayList3.add(Duration.m6238isInfiniteimpl(rawValue2) ? new zzbnt() : new zzbnq(Duration.m6225getInWholeMinutesimpl(rawValue2)));
        }
        this.zzb = arrayList3;
    }

    public final List zza() {
        return this.zzb;
    }

    public final void zzb(long j, long j2) {
        Iterator it = this.zzb.iterator();
        while (it.hasNext()) {
            ((zzbns) it.next()).zza(j, j2);
        }
    }
}
