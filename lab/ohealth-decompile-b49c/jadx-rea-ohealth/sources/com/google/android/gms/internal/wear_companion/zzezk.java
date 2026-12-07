package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzezk {
    public static final /* synthetic */ int zza = 0;
    private static final Map zzb = MapsKt.mapOf(TuplesKt.to(zziws.SUB_TEXT_CHANGED, zzezj.zza), TuplesKt.to(zziws.COLOR_CHANGED, zzeyn.zza), TuplesKt.to(zziws.WHEN_CHANGED, zzeyy.zza), TuplesKt.to(zziws.SHOW_WHEN_CHANGED, zzezb.zza), TuplesKt.to(zziws.SMALL_ICON_CHANGED, zzezc.zza), TuplesKt.to(zziws.LARGE_ICON_CHANGED, zzezd.zza), TuplesKt.to(zziws.ACTIONS_CHANGED, zzeze.zza), TuplesKt.to(zziws.SHOW_CHRONOMETER_CHANGED, zzezf.zza), TuplesKt.to(zziws.CHRONOMETER_COUNT_DOWN_CHANGED, zzezg.zza), TuplesKt.to(zziws.SHORT_CRITICAL_TEXT_CHANGED, zzezh.zza), TuplesKt.to(zziws.HAS_PROMOTABLE_CHARACTERISTICS_CHANGED, zzezi.zza), TuplesKt.to(zziws.NOTIFICATION_STYLE_CHANGED, zzeyo.zza), TuplesKt.to(zziws.CONTENT_TEXT_CHANGED, zzeyp.zza), TuplesKt.to(zziws.BIG_TEXT_CHANGED, zzeyq.zza), TuplesKt.to(zziws.BIG_TITLE_CHANGED, zzeyr.zza), TuplesKt.to(zziws.SUMMARY_TEXT_CHANGED, zzeys.zza), TuplesKt.to(zziws.PROGRESS_INDETERMINATE_CHANGED, zzeyt.zza), TuplesKt.to(zziws.PROGRESS_SEGMENTS_CHANGED, zzeyu.zza), TuplesKt.to(zziws.PROGRESS_POINTS_CHANGED, zzeyv.zza), TuplesKt.to(zziws.PROGRESS_VALUE_CHANGED, zzeyw.zza), TuplesKt.to(zziws.PROGRESS_TRACKER_ICON_CHANGED, zzeyx.zza), TuplesKt.to(zziws.PROGRESS_START_ICON_CHANGED, zzeyz.zza), TuplesKt.to(zziws.PROGRESS_END_ICON_CHANGED, zzeza.zza));

    public static final zzixb zza(ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "<this>");
        NotificationStyle style = parsedNotification.getStyle();
        return style instanceof InboxStyle ? zzixb.INBOX_STYLE : style instanceof BigTextStyle ? zzixb.BIG_TEXT_STYLE : style instanceof BigPictureStyle ? zzixb.BIG_PICTURE_STYLE : style instanceof MessagingStyle ? zzixb.MESSAGING_STYLE : style instanceof ProgressStyle ? zzixb.PROGRESS_STYLE : style instanceof StandardStyle ? zzixb.NO_STYLE : zzixb.OTHER_STYLE;
    }

    public static final List zzb(zzezu zzezuVar, zzezu newCachedItem) {
        Intrinsics.checkNotNullParameter(zzezuVar, "<this>");
        Intrinsics.checkNotNullParameter(newCachedItem, "newCachedItem");
        Set setEntrySet = zzb.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((zzeyg) ((Map.Entry) obj).getValue()).zza(zzezuVar, newCachedItem)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((zziws) ((Map.Entry) it.next()).getKey());
        }
        return CollectionsKt.toList(arrayList2);
    }
}
