package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcvb {
    public static final zzcub zza(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        zzcub zzcubVar = new zzcub(null, null, null, null, 15, null);
        block.invoke(zzcubVar);
        if (zzcubVar.zza().isEmpty()) {
            throw new IllegalStateException("ConnectionParams needs to be enabled for at least one ConnectionType & SetupStatus");
        }
        if (zzcubVar.zza().keySet().contains(ConnectionType.TETHERED)) {
            throw new IllegalStateException("ConnectionParams is not allowed for TETHERED");
        }
        return zzcubVar;
    }

    public static final void zzb(zzcub zzcubVar, String... packages) {
        Intrinsics.checkNotNullParameter(zzcubVar, "<this>");
        Intrinsics.checkNotNullParameter(packages, "packages");
        CollectionsKt.addAll(zzcubVar.zzc(), packages);
    }

    public static final void zzc(zzcub zzcubVar, String... capabilities) {
        Intrinsics.checkNotNullParameter(zzcubVar, "<this>");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        CollectionsKt.addAll(zzcubVar.zzd(), capabilities);
    }

    public static final void zzd(zzcub zzcubVar, String... filters) {
        Intrinsics.checkNotNullParameter(zzcubVar, "<this>");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Set setZze = zzcubVar.zze();
        ArrayList arrayList = new ArrayList(filters.length);
        for (String str : filters) {
            arrayList.add(new zzcva(zzg(str), ConnectionParams.DataItemFilter.FilterType.FILTER_LITERAL));
        }
        CollectionsKt.addAll(setZze, arrayList);
    }

    public static final void zze(zzcub zzcubVar, String... filters) {
        Intrinsics.checkNotNullParameter(zzcubVar, "<this>");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Set setZze = zzcubVar.zze();
        ArrayList arrayList = new ArrayList(filters.length);
        for (String str : filters) {
            arrayList.add(new zzcva(zzg(str), ConnectionParams.DataItemFilter.FilterType.FILTER_PREFIX));
        }
        CollectionsKt.addAll(setZze, arrayList);
    }

    public static final zzcuz zzf(List list, ConnectionType connectionType, WatchSetupStatus setupStatus) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        Intrinsics.checkNotNullParameter(setupStatus, "setupStatus");
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzcub zzcubVar = (zzcub) it.next();
            Set set = (Set) zzcubVar.zza().get(connectionType);
            if (set != null && set.contains(setupStatus)) {
                CollectionsKt.addAll(hashSet, zzcubVar.zzd());
                CollectionsKt.addAll(hashSet2, zzcubVar.zzc());
                CollectionsKt.addAll(hashSet3, zzcubVar.zze());
            }
        }
        return new zzcuz(CollectionsKt.toList(hashSet), CollectionsKt.toList(hashSet2), CollectionsKt.toList(hashSet3));
    }

    private static final Uri zzg(String str) {
        Uri uriBuild = new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority("*").path(str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
