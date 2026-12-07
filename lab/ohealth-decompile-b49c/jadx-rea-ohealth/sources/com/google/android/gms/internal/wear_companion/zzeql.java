package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeql implements zzepw {
    private static final zzeqk zza = new zzeqk(null);
    private static final String zzd;
    private static final zzepv zze;
    private final zzetg zzb;
    private Set zzc;

    static {
        String strZzb = zzbne.zzb("SuspendedAppsModelImpl");
        zzbni.zzb(strZzb);
        zzd = strZzb;
        zze = new zzepv(CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }

    public zzeql(zzetg communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.zzb = communicator;
        this.zzc = new LinkedHashSet();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepw
    public final boolean zza(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
        if (!Intrinsics.areEqual(rankingMap != null ? Boolean.valueOf(rankingMap.getRanking(notification.getKey(), ranking)) : null, Boolean.TRUE)) {
            return false;
        }
        if (ranking.isSuspended()) {
            String str = zzd;
            if (Log.isLoggable(str, 4)) {
                String key = notification.getKey();
                StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 40);
                sb.append("Blocking notification ");
                sb.append(key);
                sb.append(" due to focus mode");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            Set set = this.zzc;
            String key2 = notification.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            set.add(key2);
        }
        return ranking.isSuspended();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepw
    public final zzepv zzb(NotificationListenerService.RankingMap rankingMap) {
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        Set set = this.zzc;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            StatusBarNotification statusBarNotificationZzb = this.zzb.zzb((String) it.next());
            if (statusBarNotificationZzb != null) {
                arrayList.add(statusBarNotificationZzb);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(((StatusBarNotification) obj).getKey(), obj);
        }
        this.zzc = CollectionsKt.toMutableSet(linkedHashMap.keySet());
        String[] orderedKeys = rankingMap.getOrderedKeys();
        Intrinsics.checkNotNullExpressionValue(orderedKeys, "getOrderedKeys(...)");
        ArrayList arrayList2 = new ArrayList();
        for (String str : orderedKeys) {
            StatusBarNotification statusBarNotificationZzb2 = (StatusBarNotification) linkedHashMap.get(str);
            if (statusBarNotificationZzb2 == null) {
                zzetg zzetgVar = this.zzb;
                Intrinsics.checkNotNull(str);
                statusBarNotificationZzb2 = zzetgVar.zzb(str);
            }
            if (statusBarNotificationZzb2 != null) {
                arrayList2.add(statusBarNotificationZzb2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList2) {
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            if (rankingMap.getRanking(((StatusBarNotification) obj2).getKey(), ranking) && ranking.isSuspended()) {
                arrayList3.add(obj2);
            } else {
                arrayList4.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList3, arrayList4);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        Set set2 = this.zzc;
        List list3 = list2;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((StatusBarNotification) it2.next()).getKey());
        }
        set2.removeAll(arrayList5);
        Set set3 = this.zzc;
        List list4 = list;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((StatusBarNotification) it3.next()).getKey());
        }
        set3.addAll(arrayList6);
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : list4) {
            if (!linkedHashMap.keySet().contains(((StatusBarNotification) obj3).getKey())) {
                arrayList7.add(obj3);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : list3) {
            if (linkedHashMap.keySet().contains(((StatusBarNotification) obj4).getKey())) {
                arrayList8.add(obj4);
            }
        }
        return new zzepv(arrayList7, arrayList8);
    }
}
