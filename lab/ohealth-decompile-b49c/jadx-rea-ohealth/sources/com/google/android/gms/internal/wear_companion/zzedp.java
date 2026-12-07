package com.google.android.gms.internal.wear_companion;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzedp {
    private zzedp() {
        throw null;
    }

    public static final /* synthetic */ long zzb(zzedp zzedpVar, zzjiq zzjiqVar) {
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m6242plusLRDsOJo(DurationKt.toDuration(zzjiqVar.zzc(), DurationUnit.SECONDS), DurationKt.toDuration(zzjiqVar.zzd(), DurationUnit.NANOSECONDS));
    }

    private final boolean zzc(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        List<Pair> listZip = CollectionsKt.zip(list, list2);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            return true;
        }
        for (Pair pair : listZip) {
            if (!zzehw.zza.zza((zzehw) pair.getFirst(), (zzehw) pair.getSecond())) {
                return false;
            }
        }
        return true;
    }

    public final boolean zza(zzedq old, zzedq zzedqVar) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(zzedqVar, "new");
        if (old.zza() == zzedqVar.zza() && Intrinsics.areEqual(old.zzb(), zzedqVar.zzb()) && Intrinsics.areEqual(old.zzd(), zzedqVar.zzd())) {
            return zzc(old.zzc(), zzedqVar.zzc());
        }
        return false;
    }

    public /* synthetic */ zzedp(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
