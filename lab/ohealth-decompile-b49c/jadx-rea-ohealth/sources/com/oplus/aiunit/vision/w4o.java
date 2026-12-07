package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.disturb.algorithm.bean.ActivityEventInfo;
import com.heytap.health.sleep.disturb.algorithm.bean.ActivityEventPairInfo;
import com.heytap.health.sleep.disturb.algorithm.bean.AppStats;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jm\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2$\u0010\u000f\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018Jo\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2$\u0010\u000f\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0013Jc\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2$\u0010\u001c\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u001f\u0010 Jc\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2$\u0010!\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\"\u0010 J/\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$0\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b%\u0010&J;\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\r0\u00102\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\u0010H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0014\u0010,\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010*¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/w4o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "startTime", "endTime", "", "", "pkgList", "", "", "Lcom/heytap/health/sleep/disturb/algorithm/bean/ActivityEventInfo;", "activityEventInfo", "", "Lcom/heytap/health/sleep/disturb/algorithm/bean/AppStats;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;JJLjava/util/List;Ljava/util/Map;)Ljava/util/Map;", "", "eventType", "", "e", "(I)Z", "d", "Lcom/heytap/health/sleep/disturb/algorithm/bean/ActivityEventPairInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "perDayActEventInfo", "curActInfoList", "", "b", "(Landroid/content/Context;JLjava/util/List;Ljava/util/Map;Ljava/util/List;)V", "nextDayActEventInfo", "c", "infoList", "Lkotlin/Pair;", "f", "(Ljava/util/List;)Ljava/util/List;", "eventMap", "g", "(Ljava/util/Map;)Ljava/util/Map;", "I", "resumedEventType", "pausedEventType", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsageEventPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageEventPair.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventPair\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,304:1\n1869#2:305\n1870#2:308\n1878#2,3:309\n1869#2:312\n1869#2:313\n1869#2,2:314\n1870#2:316\n1870#2:317\n216#3,2:306\n*S KotlinDebug\n*F\n+ 1 UsageEventPair.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventPair\n*L\n57#1:305\n57#1:308\n270#1:309,3\n284#1:312\n287#1:313\n289#1:314,2\n287#1:316\n284#1:317\n63#1:306,2\n*E\n"})
/* loaded from: classes11.dex */
public final class w4o {

    @NotNull
    public static final w4o a = new w4o();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int resumedEventType = 1;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int pausedEventType = 2;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 UsageEventPair.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventPair\n*L\n1#1,328:1\n299#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((AppStats) t).getPackageName(), ((AppStats) t2).getPackageName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 UsageEventPair.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventPair\n*L\n1#1,328:1\n299#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public b(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((AppStats) t).getBeginTime()), Long.valueOf(((AppStats) t2).getBeginTime()));
        }
    }

    public final Map<String, List<ActivityEventPairInfo>> a(Context context, long startTime, long endTime, List<String> pkgList, Map<String, ? extends Map<String, ? extends List<ActivityEventInfo>>> activityEventInfo) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator<T> it = activityEventInfo.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry2 : map.entrySet()) {
                String str2 = (String) entry2.getKey();
                List<ActivityEventInfo> list = (List) entry2.getValue();
                w4o w4oVar = a;
                w4oVar.b(context, startTime, pkgList, linkedHashMap, list);
                ArrayList arrayList2 = arrayList;
                w4oVar.c(context, endTime, pkgList, linkedHashMap2, list);
                arrayList2.add(new ActivityEventPairInfo(str, str2, w4oVar.f(list)));
                arrayList = arrayList2;
            }
            linkedHashMap3.put(str, arrayList);
        }
        return linkedHashMap3;
    }

    public final void b(Context context, long startTime, List<String> pkgList, Map<String, Map<String, List<ActivityEventInfo>>> perDayActEventInfo, List<ActivityEventInfo> curActInfoList) {
        if (curActInfoList.isEmpty()) {
            return;
        }
        ActivityEventInfo activityEventInfo = (ActivityEventInfo) CollectionsKt.first((List) curActInfoList);
        if (e(activityEventInfo.getForeground())) {
            return;
        }
        jd6.c("UsageEventPair", "need handleActFirstEvent:" + activityEventInfo);
        if (perDayActEventInfo.isEmpty()) {
            perDayActEventInfo.putAll(x4o.a.c(context, pkgList, startTime - 21600000, startTime - 1));
        }
        if (perDayActEventInfo.isEmpty()) {
            return;
        }
        Map<String, List<ActivityEventInfo>> mapEmptyMap = perDayActEventInfo.get(activityEventInfo.getPackageName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (mapEmptyMap.isEmpty()) {
            return;
        }
        List<ActivityEventInfo> listEmptyList = mapEmptyMap.get(activityEventInfo.getActivityName());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty() && e(((ActivityEventInfo) CollectionsKt.last((List) listEmptyList)).getForeground())) {
            curActInfoList.add(0, new ActivityEventInfo(activityEventInfo.getPackageName(), activityEventInfo.getActivityName(), startTime, resumedEventType));
        }
    }

    public final void c(Context context, long endTime, List<String> pkgList, Map<String, Map<String, List<ActivityEventInfo>>> nextDayActEventInfo, List<ActivityEventInfo> curActInfoList) {
        if (curActInfoList.isEmpty()) {
            return;
        }
        ActivityEventInfo activityEventInfo = (ActivityEventInfo) CollectionsKt.last((List) curActInfoList);
        if (e(activityEventInfo.getForeground())) {
            jd6.c("UsageEventPair", "need handleActLastEvent:" + activityEventInfo);
            if (nextDayActEventInfo.isEmpty()) {
                nextDayActEventInfo.putAll(x4o.a.c(context, pkgList, endTime + 1, endTime + 21600000));
            }
            if (nextDayActEventInfo.isEmpty()) {
                return;
            }
            Map<String, List<ActivityEventInfo>> mapEmptyMap = nextDayActEventInfo.get(activityEventInfo.getPackageName());
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            if (mapEmptyMap.isEmpty()) {
                return;
            }
            List<ActivityEventInfo> listEmptyList = mapEmptyMap.get(activityEventInfo.getActivityName());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty() || e(((ActivityEventInfo) CollectionsKt.first((List) listEmptyList)).getForeground())) {
                return;
            }
            curActInfoList.add(new ActivityEventInfo(activityEventInfo.getPackageName(), activityEventInfo.getActivityName(), endTime, pausedEventType));
        }
    }

    public final boolean d(int eventType) {
        return eventType == pausedEventType;
    }

    public final boolean e(int eventType) {
        return eventType == resumedEventType;
    }

    public final List<Pair<ActivityEventInfo, ActivityEventInfo>> f(List<ActivityEventInfo> infoList) {
        ActivityEventInfo activityEventInfo;
        ArrayList arrayList = new ArrayList();
        if (!infoList.isEmpty() && infoList.size() != 1) {
            int size = infoList.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    activityEventInfo = null;
                    i2 = 0;
                    break;
                }
                activityEventInfo = infoList.get(i2);
                if (e(activityEventInfo.getForeground())) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 1;
            if (i3 < infoList.size() && activityEventInfo != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(activityEventInfo);
                int size2 = infoList.size();
                while (i3 < size2) {
                    ActivityEventInfo activityEventInfo2 = infoList.get(i3);
                    Intrinsics.checkNotNull(activityEventInfo);
                    if (e(activityEventInfo.getForeground())) {
                        if (e(activityEventInfo2.getForeground())) {
                            jd6.d("UsageEventPair", "continuous onResume!!");
                            activityEventInfo = activityEventInfo2;
                            i3++;
                        } else if (!d(activityEventInfo2.getForeground()) && activityEventInfo2.getForeground() == 23) {
                            activityEventInfo2.setForeground(pausedEventType);
                            jd6.d("UsageEventPair", "missing onPause!!");
                        }
                    } else if (d(activityEventInfo.getForeground())) {
                        if (d(activityEventInfo2.getForeground())) {
                            jd6.d("UsageEventPair", "continuous onPause!!");
                        } else if (activityEventInfo2.getForeground() == 23) {
                        }
                        i3++;
                    }
                    arrayList2.add(activityEventInfo2);
                    activityEventInfo = activityEventInfo2;
                    i3++;
                }
                for (Object obj : arrayList2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ActivityEventInfo activityEventInfo3 = (ActivityEventInfo) obj;
                    if (i % 2 == 1) {
                        arrayList.add(new Pair(arrayList2.get(i - 1), activityEventInfo3));
                    }
                    i = i4;
                }
            }
        }
        return arrayList;
    }

    public final Map<String, List<AppStats>> g(Map<String, List<ActivityEventPairInfo>> eventMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = eventMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) entry.getValue()).iterator();
            while (it2.hasNext()) {
                Iterator<T> it3 = ((ActivityEventPairInfo) it2.next()).getEventPairList().iterator();
                while (it3.hasNext()) {
                    Pair pair = (Pair) it3.next();
                    long timeStamp = ((ActivityEventInfo) pair.getFirst()).getTimeStamp();
                    long timeStamp2 = ((ActivityEventInfo) pair.getSecond()).getTimeStamp();
                    if (timeStamp < timeStamp2) {
                        arrayList.add(new AppStats(str, Math.abs(timeStamp2 - timeStamp), 1, timeStamp, timeStamp2));
                    }
                }
            }
            linkedHashMap.put(str, CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(arrayList, new b(new a()))));
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, List<AppStats>> h(@NotNull Context context, long startTime, long endTime, @NotNull List<String> pkgList, @NotNull Map<String, ? extends Map<String, ? extends List<ActivityEventInfo>>> activityEventInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        Intrinsics.checkNotNullParameter(activityEventInfo, "activityEventInfo");
        return g(a(context, startTime, endTime, pkgList, activityEventInfo));
    }
}
