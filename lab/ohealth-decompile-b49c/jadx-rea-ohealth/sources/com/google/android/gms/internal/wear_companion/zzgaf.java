package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgaf {
    public static final com.google.android.clockwork.api.common.settings.zzaq zza(Set set, Set explicitlyUnmuted) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Intrinsics.checkNotNullParameter(explicitlyUnmuted, "explicitlyUnmuted");
        Set<zzgab> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
        for (zzgab zzgabVar : set2) {
            com.google.android.clockwork.api.common.settings.zzal zzalVarZzd = com.google.android.clockwork.api.common.settings.zzap.zzd();
            zzalVarZzd.zza(zzgabVar.zza());
            zzalVarZzd.zzb(zzgad.zza(zzgabVar.zzb()));
            zzalVarZzd.zzc(com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_BLOCKED);
            arrayList.add((com.google.android.clockwork.api.common.settings.zzap) zzalVarZzd.zzR());
        }
        Set<zzgab> set3 = explicitlyUnmuted;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
        for (zzgab zzgabVar2 : set3) {
            com.google.android.clockwork.api.common.settings.zzal zzalVarZzd2 = com.google.android.clockwork.api.common.settings.zzap.zzd();
            zzalVarZzd2.zza(zzgabVar2.zza());
            zzalVarZzd2.zzb(zzgad.zza(zzgabVar2.zzb()));
            zzalVarZzd2.zzc(com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_UNBLOCKED);
            arrayList2.add((com.google.android.clockwork.api.common.settings.zzap) zzalVarZzd2.zzR());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : set2) {
            if (((zzgab) obj).zzb() == AppType.WATCH) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((zzgab) it.next()).zza());
        }
        com.google.android.clockwork.api.common.settings.zzah zzahVarZzd = com.google.android.clockwork.api.common.settings.zzaq.zzd();
        zzahVarZzd.zza(arrayList4);
        zzahVarZzd.zzb(CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2));
        zzjjo zzjjoVarZzR = zzahVarZzd.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
        return (com.google.android.clockwork.api.common.settings.zzaq) zzjjoVarZzR;
    }

    public static final Set zzb(com.google.android.clockwork.api.common.settings.zzaq zzaqVar) {
        Intrinsics.checkNotNullParameter(zzaqVar, "<this>");
        List listZzb = zzaqVar.zzb();
        Intrinsics.checkNotNullExpressionValue(listZzb, "getAppList(...)");
        ArrayList<com.google.android.clockwork.api.common.settings.zzap> arrayList = new ArrayList();
        for (Object obj : listZzb) {
            if (((com.google.android.clockwork.api.common.settings.zzap) obj).zzc() == com.google.android.clockwork.api.common.settings.zzak.BLOCKING_STATUS_UNBLOCKED) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (com.google.android.clockwork.api.common.settings.zzap zzapVar : arrayList) {
            String strZza = zzapVar.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPackageName(...)");
            com.google.android.clockwork.api.common.settings.zzao zzaoVarZzb = zzapVar.zzb();
            Intrinsics.checkNotNullExpressionValue(zzaoVarZzb, "getType(...)");
            arrayList2.add(new zzgab(strZza, zzgad.zzb(zzaoVarZzb)));
        }
        return CollectionsKt.toMutableSet(arrayList2);
    }

    public static final Set zzc(com.google.android.clockwork.api.common.settings.zzaq zzaqVar) {
        Intrinsics.checkNotNullParameter(zzaqVar, "<this>");
        ArrayList arrayList = new ArrayList();
        List listZza = zzaqVar.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getPackageNameList(...)");
        List<String> list = listZza;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            Intrinsics.checkNotNull(str);
            arrayList2.add(new zzgab(str, AppType.WATCH));
        }
        for (com.google.android.clockwork.api.common.settings.zzap zzapVar : zzaqVar.zzb()) {
            int i = zzgae.zza[zzapVar.zzc().ordinal()];
            if (i == 1 || i == 2) {
                String strZza = zzapVar.zza();
                Intrinsics.checkNotNullExpressionValue(strZza, "getPackageName(...)");
                com.google.android.clockwork.api.common.settings.zzao zzaoVarZzb = zzapVar.zzb();
                Intrinsics.checkNotNullExpressionValue(zzaoVarZzb, "getType(...)");
                arrayList.add(new zzgab(strZza, zzgad.zzb(zzaoVarZzb)));
            } else if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CollectionsKt.toMutableSet(CollectionsKt.union(arrayList2, arrayList));
    }
}
