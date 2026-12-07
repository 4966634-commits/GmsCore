package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzier {
    public static final zzids zza(zzidw zzidwVar, zziff watchFace) {
        Intrinsics.checkNotNullParameter(zzidwVar, "<this>");
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        String strZza = zzidwVar.zza();
        String strZzb = zzidwVar.zzb();
        Drawable drawableZzc = zzidwVar.zzc();
        List<zzidv> listZzd = zzidwVar.zzd();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzd, 10));
        for (zzidv zzidvVar : listZzd) {
            Intrinsics.checkNotNullParameter(zzidvVar, "<this>");
            Intrinsics.checkNotNullParameter(watchFace, "watchFace");
            arrayList.add(new zzidt(zzidvVar.zza(), zzidvVar.zzb(), zzidvVar.zzc(), zzidvVar.zzd(watchFace.zzd())));
        }
        return new zzids(strZza, strZzb, drawableZzc, arrayList);
    }
}
