package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzihz implements Comparator {
    final /* synthetic */ zziic zza;

    public zzihz(zziic zziicVar) {
        this.zza = zziicVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String displayName = ((zzifg) obj).getDisplayName();
        zziic zziicVar = this.zza;
        String lowerCase = displayName.toLowerCase(zziicVar.zzj);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = ((zzifg) obj2).getDisplayName().toLowerCase(zziicVar.zzj);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
    }
}
