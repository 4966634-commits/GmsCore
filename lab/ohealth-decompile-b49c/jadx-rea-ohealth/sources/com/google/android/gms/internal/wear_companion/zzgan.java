package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgan implements zzgcw {
    private final ImmutableMap zza;
    private final ImmutableMap zzb;
    private final ImmutableMap zzc;
    private final ImmutableMap zzd;
    private final Comparator zze;
    private final Comparator zzf;

    public zzgan(ImmutableMap muteStates, ImmutableMap notificationRecency, ImmutableMap notificationFrequency, ImmutableMap installationTime) {
        Intrinsics.checkNotNullParameter(muteStates, "muteStates");
        Intrinsics.checkNotNullParameter(notificationRecency, "notificationRecency");
        Intrinsics.checkNotNullParameter(notificationFrequency, "notificationFrequency");
        Intrinsics.checkNotNullParameter(installationTime, "installationTime");
        this.zza = muteStates;
        this.zzb = notificationRecency;
        this.zzc = notificationFrequency;
        this.zzd = installationTime;
        Comparator comparatorReversed = new zzgal().reversed();
        Intrinsics.checkNotNullExpressionValue(comparatorReversed, "reversed(...)");
        this.zze = comparatorReversed;
        Comparator comparatorReversed2 = new zzgam().reversed();
        Intrinsics.checkNotNullExpressionValue(comparatorReversed2, "reversed(...)");
        this.zzf = comparatorReversed2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcw
    public final Collection zza() {
        Collection collectionValues = this.zza.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcw
    public final List zzb(NotificationFilteringModel.Filter criterion) {
        Intrinsics.checkNotNullParameter(criterion, "criterion");
        int i = zzgaj.zza[criterion.ordinal()];
        if (i == 1) {
            Collection collectionValues = this.zza.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return CollectionsKt.sortedWith(collectionValues, new zzgak());
        }
        if (i == 2) {
            Set setEntrySet = this.zzb.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            List listSortedWith = CollectionsKt.sortedWith(setEntrySet, this.zze);
            ArrayList arrayList = new ArrayList();
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                NotificationMuteState notificationMuteState = (NotificationMuteState) this.zza.get(((Map.Entry) it.next()).getKey());
                if (notificationMuteState != null) {
                    arrayList.add(notificationMuteState);
                }
            }
            return arrayList;
        }
        if (i == 3) {
            Set setEntrySet2 = this.zzc.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            List listSortedWith2 = CollectionsKt.sortedWith(setEntrySet2, this.zzf);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listSortedWith2.iterator();
            while (it2.hasNext()) {
                NotificationMuteState notificationMuteState2 = (NotificationMuteState) this.zza.get(((Map.Entry) it2.next()).getKey());
                if (notificationMuteState2 != null) {
                    arrayList2.add(notificationMuteState2);
                }
            }
            return arrayList2;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Set setEntrySet3 = this.zzd.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
        List listSortedWith3 = CollectionsKt.sortedWith(setEntrySet3, this.zze);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listSortedWith3.iterator();
        while (it3.hasNext()) {
            NotificationMuteState notificationMuteState3 = (NotificationMuteState) this.zza.get(((Map.Entry) it3.next()).getKey());
            if (notificationMuteState3 != null) {
                arrayList3.add(notificationMuteState3);
            }
        }
        return arrayList3;
    }
}
