package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ConnectionRestrictions;
import com.google.android.gms.wearable.DataItemFilter;
import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcuy {
    public static final ConnectionParams zza(ConnectionType connectionType, boolean z) {
        Intrinsics.checkNotNullParameter(connectionType, "<this>");
        if (connectionType != ConnectionType.TETHERED) {
            return zzcvb.zzf(zzcuw.zza(), connectionType, z ? WatchSetupStatus.STARTED : WatchSetupStatus.FINISHED);
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final ConnectionParams zzb(ConnectionParams connectionParams, ConnectionParams connectionParams2) {
        Intrinsics.checkNotNullParameter(connectionParams, "<this>");
        if (connectionParams2 == null) {
            return connectionParams;
        }
        List listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) connectionParams.getAllowedCapabilities(), (Iterable) connectionParams2.getAllowedCapabilities()));
        List listDistinct2 = CollectionsKt.distinct(CollectionsKt.plus((Collection) connectionParams.getAllowedPackages(), (Iterable) connectionParams2.getAllowedPackages()));
        List<ConnectionParams.DataItemFilter> listPlus = CollectionsKt.plus((Collection) connectionParams.getAllowedDataItemFilters(), (Iterable) connectionParams2.getAllowedDataItemFilters());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        for (ConnectionParams.DataItemFilter dataItemFilter : listPlus) {
            arrayList.add(new zzcva(dataItemFilter.getUri(), dataItemFilter.getFilterType()));
        }
        return new zzcuz(listDistinct, listDistinct2, CollectionsKt.distinct(arrayList));
    }

    public static final boolean zzc(ConnectionParams connectionParams, ConnectionParams that) {
        Intrinsics.checkNotNullParameter(connectionParams, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        if (Intrinsics.areEqual(connectionParams, that)) {
            return true;
        }
        return Intrinsics.areEqual(CollectionsKt.toSet(connectionParams.getAllowedCapabilities()), CollectionsKt.toSet(that.getAllowedCapabilities())) && Intrinsics.areEqual(CollectionsKt.toSet(connectionParams.getAllowedPackages()), CollectionsKt.toSet(that.getAllowedPackages())) && Intrinsics.areEqual(CollectionsKt.toSet(connectionParams.getAllowedDataItemFilters()), CollectionsKt.toSet(that.getAllowedDataItemFilters()));
    }

    public static final ConnectionRestrictions zzd(ConnectionParams connectionParams) {
        Intrinsics.checkNotNullParameter(connectionParams, "<this>");
        ConnectionRestrictions.Builder allowedPackages = ConnectionRestrictions.builder().setAllowedCapabilities(connectionParams.getAllowedCapabilities()).setAllowedPackages(connectionParams.getAllowedPackages());
        List<ConnectionParams.DataItemFilter> allowedDataItemFilters = connectionParams.getAllowedDataItemFilters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allowedDataItemFilters, 10));
        for (ConnectionParams.DataItemFilter dataItemFilter : allowedDataItemFilters) {
            DataItemFilter.Builder uri = DataItemFilter.builder().setUri(dataItemFilter.getUri());
            int i = zzcux.zza[dataItemFilter.getFilterType().ordinal()];
            int i2 = 1;
            if (i == 1) {
                i2 = 0;
            } else if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(uri.setFilterType(i2).build());
        }
        ConnectionRestrictions connectionRestrictionsBuild = allowedPackages.setAllowedDataItemFilters(arrayList).build();
        Intrinsics.checkNotNullExpressionValue(connectionRestrictionsBuild, "build(...)");
        return connectionRestrictionsBuild;
    }
}
