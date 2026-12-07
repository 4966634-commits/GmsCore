package com.oplus.aiunit.vision;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.disturb.algorithm.bean.ActivityEventInfo;
import com.heytap.health.sleep.disturb.algorithm.bean.AppStats;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042$\u0010\n\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00060\u0006H\u0003¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015JS\u0010\u0019\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00180\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJI\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010\u001f\u001a\u00020\u000b2$\u0010\n\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00180\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\u000b2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0006H\u0002¢\u0006\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/x4o;", "", "<init>", "()V", "Landroid/app/usage/UsageEvents$Event;", NotificationCompat.CATEGORY_EVENT, "", "", "", "Lcom/heytap/health/sleep/disturb/algorithm/bean/ActivityEventInfo;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/usage/UsageEvents$Event;Ljava/util/Map;)V", "Landroid/content/Context;", "context", "", "startTime", "endTime", "Lcom/heytap/health/sleep/disturb/algorithm/bean/AppStats;", "g", "(Landroid/content/Context;JJ)Ljava/util/Map;", "", "pkgList", "", "c", "(Landroid/content/Context;Ljava/util/List;JJ)Ljava/util/Map;", "d", "", "b", "(Ljava/util/List;Landroid/app/usage/UsageEvents$Event;)Z", "e", "(Ljava/util/Map;)V", "f", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsageEventUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageEventUtils.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,189:1\n1869#2,2:190\n1011#2,2:192\n1869#2,2:196\n1869#2,2:201\n216#3:194\n216#3:195\n217#3:198\n217#3:199\n216#3:200\n217#3:203\n*S KotlinDebug\n*F\n+ 1 UsageEventUtils.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventUtils\n*L\n28#1:190,2\n147#1:192,2\n172#1:196,2\n184#1:201,2\n169#1:194\n171#1:195\n171#1:198\n169#1:199\n183#1:200\n183#1:203\n*E\n"})
/* loaded from: classes11.dex */
public final class x4o {

    @NotNull
    public static final x4o a = new x4o();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 UsageEventUtils.kt\ncom/heytap/health/sleep/disturb/algorithm/UsageEventUtils\n*L\n1#1,328:1\n147#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((ActivityEventInfo) t).getTimeStamp()), Long.valueOf(((ActivityEventInfo) t2).getTimeStamp()));
        }
    }

    @JvmStatic
    public static final void a(UsageEvents.Event event, Map<String, Map<String, List<ActivityEventInfo>>> result) {
        String packageName = event.getPackageName();
        Map<String, List<ActivityEventInfo>> linkedHashMap = result.get(packageName);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map<String, List<ActivityEventInfo>> map = linkedHashMap;
        String className = event.getClassName();
        List<ActivityEventInfo> arrayList = map.get(className);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        List<ActivityEventInfo> list = arrayList;
        Intrinsics.checkNotNull(packageName);
        Intrinsics.checkNotNull(className);
        list.add(new ActivityEventInfo(packageName, className, event.getTimeStamp(), event.getEventType()));
        if (list.size() > 1) {
            CollectionsKt.sortWith(list, new a());
        }
        map.put(className, list);
        result.put(packageName, map);
    }

    public final boolean b(List<String> pkgList, UsageEvents.Event event) {
        if ((event.getEventType() != 1 && event.getEventType() != 2 && event.getEventType() != 23) || !pkgList.contains(event.getPackageName())) {
            return false;
        }
        mh0 mh0VarA = mh0.INSTANCE.a();
        Intrinsics.checkNotNullExpressionValue(event.getPackageName(), "getPackageName(...)");
        return !mh0VarA.a(r4);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map<String, Map<String, List<ActivityEventInfo>>> c(@NotNull Context context, @NotNull List<String> pkgList, long startTime, long endTime) {
        int i;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("usagestats");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
            UsageEvents usageEventsQueryEvents = ((UsageStatsManager) systemService).queryEvents(startTime, endTime);
            UsageEvents.Event event = new UsageEvents.Event();
            i = 0;
            while (usageEventsQueryEvents.hasNextEvent()) {
                try {
                    i2++;
                    usageEventsQueryEvents.getNextEvent(event);
                    if (b(pkgList, event)) {
                        i++;
                        a(event, linkedHashMap);
                    }
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    f2b.o("UsageUtils", "getActivityEventInfo: totalCounts = " + i2 + ", usedCounts = " + i);
                    if (!ml0.p()) {
                    }
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            th = th2;
            i = 0;
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("UsageUtils", "getActivityEventInfo error " + thM4892exceptionOrNullimpl);
        }
        f2b.o("UsageUtils", "getActivityEventInfo: totalCounts = " + i2 + ", usedCounts = " + i);
        if (!ml0.p()) {
            return linkedHashMap;
        }
        e(linkedHashMap);
        return linkedHashMap;
    }

    public final Map<String, List<AppStats>> d(Context context, List<String> pkgList, long startTime, long endTime) {
        Map<String, List<AppStats>> mapH = w4o.a.h(context, startTime, endTime, pkgList, c(context, pkgList, startTime, endTime));
        if (!ml0.p()) {
            f(mapH);
        }
        return mapH;
    }

    public final void e(Map<String, ? extends Map<String, ? extends List<ActivityEventInfo>>> result) {
        for (Map.Entry<String, ? extends Map<String, ? extends List<ActivityEventInfo>>> entry : result.entrySet()) {
            entry.getKey();
            Iterator<Map.Entry<String, ? extends List<ActivityEventInfo>>> it = entry.getValue().entrySet().iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    f2b.c("UsageUtils", "original:" + ((ActivityEventInfo) it2.next()));
                }
            }
        }
    }

    public final void f(Map<String, List<AppStats>> result) {
        Iterator<Map.Entry<String, List<AppStats>>> it = result.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                f2b.c("UsageUtils", "result:" + ((AppStats) it2.next()));
            }
        }
    }

    @NotNull
    public final Map<String, List<AppStats>> g(@NotNull Context context, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        wv8 wv8Var = wv8.a;
        f2b.o("UsageUtils", "queryUsageStats startTime:" + wv8Var.x(startTime, "yyy-MM-dd HH:mm") + ", endTime:" + wv8Var.x(endTime, "yyy-MM-dd HH:mm"));
        List<String> listC = a4e.a.c(context);
        f2b.o("UsageUtils", "pkgList size:" + listC.size());
        if (!ml0.p()) {
            for (String str : listC) {
                if (str != null) {
                    f2b.c("UsageUtils", "pkg:" + str);
                }
            }
        }
        return d(context, listC, startTime, endTime);
    }
}
