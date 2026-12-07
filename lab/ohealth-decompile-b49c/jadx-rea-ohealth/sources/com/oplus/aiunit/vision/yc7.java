package com.oplus.aiunit.vision;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJS\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u00132\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u00072\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e0\u00062\n\u0010#\u001a\u00060!j\u0002`\"H\u0003¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\u00020\u00142\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001d\u001a\u00020\u0007H\u0003¢\u0006\u0004\b(\u0010)Jw\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062$\u0010+\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00130\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH\u0003¢\u0006\u0004\b,\u0010-JK\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0\u001e0\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u00182\n\u0010#\u001a\u00060!j\u0002`\"H\u0003¢\u0006\u0004\b/\u00100J5\u00102\u001a\u00020$2\u0018\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0\u001e0\u00182\n\u0010#\u001a\u00060!j\u0002`\"H\u0003¢\u0006\u0004\b2\u00103Jc\u00105\u001a\u00020$2$\u00104\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00130\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u00182\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b5\u00106Jc\u00108\u001a\u00020$2$\u00107\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00130\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u00182\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b8\u00106J]\u0010:\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00130\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000bH\u0003¢\u0006\u0004\b:\u0010;J5\u0010=\u001a\u00020$2$\u0010<\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00130\u0013H\u0003¢\u0006\u0004\b=\u0010>J#\u0010@\u001a\u00020$2\u0006\u0010?\u001a\u00020\u00072\n\u0010#\u001a\u00060!j\u0002`\"H\u0003¢\u0006\u0004\b@\u0010AJ=\u0010B\u001a\u00020$2\u0006\u0010\n\u001a\u00020\t2$\u0010<\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00180\u00170\u0017H\u0003¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020D2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/oplus/aiunit/vision/yc7;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "pkgList", "Landroid/app/usage/UsageEvents$Event;", NotificationCompat.CATEGORY_EVENT, "", "d", "(Landroid/content/Context;Ljava/util/List;Landroid/app/usage/UsageEvents$Event;)Z", "", "startTime", "endTime", "earlyStartTime", "shouldCheckLast", "", "Lcom/oplus/aiunit/vision/mi0;", "g", "(Landroid/content/Context;Ljava/util/List;JJJZ)Ljava/util/Map;", "", "", "Lcom/oplus/aiunit/vision/gs;", "map", "b", "(Ljava/util/Map;)Ljava/util/Map;", "pkgName", "Lkotlin/Pair;", "Lcom/oplus/aiunit/vision/tc7;", "appExtraAppUsage", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "stringBuilder", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V", "list", "c", "(Ljava/util/List;Ljava/lang/String;)Lcom/oplus/aiunit/vision/mi0;", "Lcom/oplus/aiunit/vision/fs;", "activityEventInfo", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/util/List;Ljava/util/Map;JJZ)Ljava/util/Map;", "infoList", "n", "(JJLjava/util/List;Ljava/lang/StringBuilder;)Ljava/util/List;", "pairs", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "nextDailyData", "k", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Landroid/content/Context;J)V", "perDailyData", "j", "isGetCurrentDate", "e", "(Landroid/content/Context;Ljava/util/List;JJZ)Ljava/util/Map;", "result", "o", "(Ljava/util/Map;)V", "tag", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/StringBuilder;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/usage/UsageEvents$Event;Ljava/util/Map;)V", "", "f", "(Landroid/app/usage/UsageEvents$Event;)I", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class yc7 {

    @NotNull
    public static final yc7 a = new yc7();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((fs) t).getTimeStamp()), Long.valueOf(((fs) t2).getTimeStamp()));
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((fs) ((Pair) t).getFirst()).getTimeStamp()), Long.valueOf(((fs) ((Pair) t2).getFirst()).getTimeStamp()));
        }
    }

    @JvmStatic
    public static final void a(UsageEvents.Event event, Map<String, Map<String, List<fs>>> result) {
        String packageName = event.getPackageName();
        Map<String, List<fs>> linkedHashMap = result.get(packageName);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map<String, List<fs>> map = linkedHashMap;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) event.getClassName());
        sb.append('/');
        sb.append(f(event));
        String string = sb.toString();
        List<fs> arrayList = map.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        List<fs> list = arrayList;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        list.add(new fs(packageName, string, event.getTimeStamp(), event.getEventType()));
        if (list.size() > 1) {
            CollectionsKt.sortWith(list, new a());
        }
        map.put(string, list);
        result.put(packageName, map);
    }

    @JvmStatic
    public static final Map<String, mi0> b(Map<String, List<gs>> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        boolean zD = ll2.d();
        for (Map.Entry<String, List<gs>> entry : map.entrySet()) {
            String key = entry.getKey();
            mi0 mi0VarC = c(entry.getValue(), key);
            linkedHashMap.put(key, mi0VarC);
            if (zD) {
                l(key, mi0VarC.a(), sb);
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final mi0 c(List<gs> list, String pkgName) {
        ArrayList arrayList = new ArrayList();
        mi0 mi0Var = new mi0(pkgName, arrayList);
        if (!list.isEmpty()) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(((gs) it.next()).a());
            }
            if (arrayList2.size() > 1) {
                CollectionsKt.sortWith(arrayList2, new b());
            }
            long j = 0;
            for (Pair pair : arrayList2) {
                long timeStamp = ((fs) pair.getFirst()).getTimeStamp();
                if (timeStamp >= j) {
                    long jMax = Math.max(((fs) pair.getSecond()).getTimeStamp(), j);
                    for (Pair pair2 : arrayList2) {
                        long timeStamp2 = ((fs) pair2.getFirst()).getTimeStamp();
                        if (timeStamp2 >= timeStamp && timeStamp2 <= jMax) {
                            jMax = Math.max(jMax, ((fs) pair2.getSecond()).getTimeStamp());
                            j = jMax;
                        }
                    }
                    arrayList.add(new Pair(new ExtraAppUsage(pkgName, timeStamp, 1), new ExtraAppUsage(pkgName, j, 2)));
                }
            }
        }
        return mi0Var;
    }

    @JvmStatic
    @VisibleForTesting
    public static final boolean d(@Nullable Context context, @NotNull List<String> pkgList, @NotNull UsageEvents.Event event) {
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event.getEventType() == 1 || event.getEventType() == 2 || event.getEventType() == 23) && pkgList.contains(event.getPackageName())) {
            return !lh0.b(context).a(event.getPackageName());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map<String, Map<String, List<fs>>> e(Context context, List<String> pkgList, long startTime, long endTime, boolean isGetCurrentDate) {
        int i;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Object systemService;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            systemService = context.getSystemService("usagestats");
        } catch (Throwable th) {
            th = th;
            i = 0;
        }
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        }
        UsageEvents usageEventsQueryEvents = ((UsageStatsManager) systemService).queryEvents(startTime, endTime);
        UsageEvents.Event event = new UsageEvents.Event();
        i = 0;
        while (usageEventsQueryEvents.hasNextEvent()) {
            try {
                i2++;
                usageEventsQueryEvents.getNextEvent(event);
                if (d(context, pkgList, event)) {
                    i++;
                    a(event, linkedHashMap);
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (isGetCurrentDate) {
                }
                return linkedHashMap;
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            ll2.b("ExtraUsageUtils", Intrinsics.stringPlus("getActivityEventInfo error ", thM4892exceptionOrNullimpl));
        }
        if (isGetCurrentDate) {
            ll2.c("ExtraUsageUtils", "getActivityEventInfo: totalCounts = " + i2 + ", usedCounts = " + i);
            if (ll2.d()) {
                o(linkedHashMap);
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final int f(UsageEvents.Event event) {
        Object objM4889constructorimpl;
        Object objInvoke;
        int iIntValue = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            objInvoke = event.getClass().getMethod("getInstanceId", null).invoke(event, null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        iIntValue = ((Integer) objInvoke).intValue();
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            ll2.b("ExtraUsageUtils", Intrinsics.stringPlus("getActivityInstanceId ", thM4892exceptionOrNullimpl.getMessage()));
        }
        return iIntValue;
    }

    @JvmStatic
    @NotNull
    public static final Map<String, mi0> g(@NotNull Context context, @NotNull List<String> pkgList, long startTime, long endTime, long earlyStartTime, boolean shouldCheckLast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        return b(i(context, pkgList, e(context, pkgList, earlyStartTime, endTime, true), startTime, earlyStartTime, shouldCheckLast));
    }

    @JvmStatic
    public static final void h(List<Pair<fs, fs>> pairs, StringBuilder stringBuilder) {
        Iterator<T> it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            stringBuilder.append(((Object) e4e.f(((fs) pair.getFirst()).getActivityName())) + " activityResumedTime:" + (((fs) pair.getSecond()).getTimeStamp() - ((fs) pair.getFirst()).getTimeStamp()) + " resumeTime:" + ((fs) pair.getFirst()).getTimeStamp() + ' ' + ((Object) agn.a(((fs) pair.getFirst()).getTimeStamp())) + " pausedTime:" + ((fs) pair.getSecond()).getTimeStamp() + ' ' + ((Object) agn.a(((fs) pair.getSecond()).getTimeStamp())));
            stringBuilder.append("\n");
            m("handWillPrintActivityPairData", stringBuilder);
        }
    }

    @JvmStatic
    public static final Map<String, List<gs>> i(Context context, List<String> pkgList, Map<String, ? extends Map<String, ? extends List<fs>>> activityEventInfo, long startTime, long earlyStartTime, boolean shouldCheckLast) {
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        long j;
        StringBuilder sb;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        boolean z = agn.b(System.currentTimeMillis()) != earlyStartTime;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        boolean zD = ll2.d();
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = activityEventInfo.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            if (zD) {
                sb2.append("appName:" + ((Object) e4e.f(str3)) + '\n');
            }
            for (Map.Entry entry2 : map.entrySet()) {
                String str4 = (String) entry2.getKey();
                List list = (List) entry2.getValue();
                j(linkedHashMap2, list, pkgList, context, earlyStartTime);
                if (z) {
                    linkedHashMap = linkedHashMap3;
                    k(linkedHashMap, list, pkgList, context, earlyStartTime);
                    j = earlyStartTime;
                    sb = sb2;
                    arrayList = arrayList2;
                    str = str3;
                    str2 = str4;
                } else {
                    linkedHashMap = linkedHashMap3;
                    if (shouldCheckLast && ((fs) CollectionsKt.last(list)).getForeground() == 1) {
                        str = str3;
                        str2 = str4;
                        list.add(new fs(str3, str4, System.currentTimeMillis(), 2));
                    } else {
                        str = str3;
                        str2 = str4;
                    }
                    j = earlyStartTime;
                    sb = sb2;
                    arrayList = arrayList2;
                }
                arrayList.add(new gs(str, str2, n(startTime, j, list, sb)));
                linkedHashMap3 = linkedHashMap;
                str3 = str;
                arrayList2 = arrayList;
                sb2 = sb;
            }
            linkedHashMap4.put(str3, arrayList2);
        }
        return linkedHashMap4;
    }

    @JvmStatic
    public static final void j(Map<String, Map<String, List<fs>>> perDailyData, List<fs> infoList, List<String> pkgList, Context context, long earlyStartTime) {
        List<fs> list = infoList;
        if (list == null || list.isEmpty()) {
            return;
        }
        fs fsVar = (fs) CollectionsKt.first((List) infoList);
        if (fsVar.getForeground() == 1) {
            return;
        }
        if (perDailyData.isEmpty()) {
            perDailyData.putAll(e(context, pkgList, earlyStartTime - 86400000, earlyStartTime - 1, false));
        }
        if (perDailyData.isEmpty()) {
            return;
        }
        Map<String, List<fs>> mapEmptyMap = perDailyData.get(fsVar.getPackageName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
            return;
        }
        List<fs> listEmptyList = mapEmptyMap.get(fsVar.getActivityName());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<fs> list2 = listEmptyList;
        if (list2 == null || list2.isEmpty() || ((fs) CollectionsKt.last((List) listEmptyList)).getForeground() != 1) {
            return;
        }
        infoList.add(0, new fs(fsVar.getPackageName(), fsVar.getActivityName(), earlyStartTime, 1));
    }

    @JvmStatic
    public static final void k(Map<String, Map<String, List<fs>>> nextDailyData, List<fs> infoList, List<String> pkgList, Context context, long earlyStartTime) {
        List<fs> list = infoList;
        if (list == null || list.isEmpty()) {
            return;
        }
        fs fsVar = (fs) CollectionsKt.last((List) infoList);
        if (fsVar.getForeground() != 1) {
            return;
        }
        if (nextDailyData.isEmpty()) {
            nextDailyData.putAll(e(context, pkgList, earlyStartTime + 86400000, earlyStartTime + 172800000, false));
        }
        if (nextDailyData.isEmpty()) {
            return;
        }
        Map<String, List<fs>> mapEmptyMap = nextDailyData.get(fsVar.getPackageName());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
            return;
        }
        List<fs> listEmptyList = mapEmptyMap.get(fsVar.getActivityName());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<fs> list2 = listEmptyList;
        if (list2 == null || list2.isEmpty() || ((fs) CollectionsKt.first((List) listEmptyList)).getForeground() == 1) {
            return;
        }
        infoList.add(new fs(fsVar.getPackageName(), fsVar.getActivityName(), earlyStartTime + 86399999, 2));
    }

    @JvmStatic
    public static final void l(String pkgName, List<Pair<ExtraAppUsage, ExtraAppUsage>> appExtraAppUsage, StringBuilder stringBuilder) {
        stringBuilder.append("packageName:" + ((Object) e4e.f(pkgName)) + " \n");
        Iterator<T> it = appExtraAppUsage.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ExtraAppUsage extraAppUsage = (ExtraAppUsage) pair.getFirst();
            ExtraAppUsage extraAppUsage2 = (ExtraAppUsage) pair.getSecond();
            stringBuilder.append(((Object) e4e.f(pkgName)) + " resumedTime:" + (extraAppUsage2.getTimeStamp() - extraAppUsage.getTimeStamp()) + " resumeTime:" + extraAppUsage.getTimeStamp() + ' ' + ((Object) agn.a(extraAppUsage.getTimeStamp())) + " endTime:" + extraAppUsage2.getTimeStamp() + ' ' + ((Object) agn.a(extraAppUsage2.getTimeStamp())));
            stringBuilder.append("\n");
            m("handlePrintAppOriginDataInfo", stringBuilder);
        }
        stringBuilder.append("\n");
    }

    @JvmStatic
    public static final void m(String tag, StringBuilder stringBuilder) {
        Object objM4889constructorimpl;
        ll2.a("ExtraUsageUtils", tag + " info with :\n " + ((Object) stringBuilder));
        try {
            Result.Companion companion = Result.INSTANCE;
            if (stringBuilder.length() >= 512000) {
                ll2.a("ExtraUsageUtils", Intrinsics.stringPlus(tag, " stringBuilder length more than 500kb, need to clear"));
                stringBuilder.delete(0, stringBuilder.length() - 1);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            ll2.b("ExtraUsageUtils", "judgeStringBuilderLength error");
        }
    }

    @JvmStatic
    public static final List<Pair<fs, fs>> n(long startTime, long earlyStartTime, List<fs> infoList, StringBuilder stringBuilder) {
        ArrayList arrayList = new ArrayList();
        List<fs> list = infoList;
        if (list != null && !list.isEmpty() && infoList.size() != 1) {
            fs fsVar = (fs) CollectionsKt.first((List) infoList);
            ArrayList<fs> arrayList2 = new ArrayList();
            arrayList2.add(fsVar);
            for (fs fsVar2 : infoList) {
                if (fsVar.getForeground() != 1 || fsVar2.getForeground() != 1) {
                    if (fsVar.getForeground() == 1 || fsVar2.getForeground() == 1) {
                        arrayList2.add(fsVar2);
                        fsVar = fsVar2;
                    } else if (fsVar.getForeground() == 23) {
                        ll2.f("ExtraUsageUtils", "pairActivityEvent perEventInfo is stop and nextEventInfo is also not resume, there lost a resume event between perEventInfo and nextEventInfo ,should ignore, perEventInfo:" + fsVar + "  nextEventInfo:" + fsVar2);
                    } else if (fsVar.getForeground() == 2 && fsVar2.getForeground() == 23) {
                        ll2.f("ExtraUsageUtils", "onResume-onPause-onStop ignore stop,because the onResume and onPause is the really pair");
                    } else {
                        ll2.f("ExtraUsageUtils", "pairActivityEvent perEventInfo is pause and nextEventInfo is also pause, there lost a resume event between perEventInfo and nextEventInfo ,should ignore, perEventInfo:" + fsVar + "  nextEventInfo:" + fsVar2);
                    }
                }
            }
            for (fs fsVar3 : arrayList2) {
                if (fsVar3.getForeground() == 23) {
                    fsVar3.e(2);
                }
            }
            int i = 0;
            if (startTime != earlyStartTime) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (Object obj : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    fs fsVar4 = (fs) obj;
                    if (fsVar4.getTimeStamp() > startTime) {
                        arrayList4.add(fsVar4);
                    } else {
                        arrayList3.add(fsVar4);
                    }
                    i2 = i3;
                }
                if (!arrayList4.isEmpty() && !arrayList3.isEmpty() && ((fs) CollectionsKt.first((List) arrayList4)).getForeground() == 2) {
                    arrayList4.add(0, new fs(fsVar.getPackageName(), fsVar.getActivityName(), startTime, 1));
                }
                arrayList2 = arrayList4;
            }
            if (!arrayList2.isEmpty() && ((fs) CollectionsKt.first((List) arrayList2)).getForeground() == 2) {
                arrayList2.remove(0);
            }
            for (Object obj2 : arrayList2) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                fs fsVar5 = (fs) obj2;
                if (i % 2 == 1) {
                    arrayList.add(new Pair(arrayList2.get(i - 1), fsVar5));
                }
                i = i4;
            }
            if (ll2.d()) {
                h(arrayList, stringBuilder);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void o(Map<String, ? extends Map<String, ? extends List<fs>>> result) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, ? extends Map<String, ? extends List<fs>>> entry : result.entrySet()) {
            sb.append("\n");
            sb.append("packageName:" + ((Object) e4e.f(entry.getKey())) + "->\n");
            for (Map.Entry<String, ? extends List<fs>> entry2 : entry.getValue().entrySet()) {
                sb.append("activity:" + ((Object) e4e.f(entry2.getKey())) + "->\n");
                for (fs fsVar : entry2.getValue()) {
                    sb.append("activity:" + ((Object) e4e.f(fsVar.getActivityName())) + ' ' + fsVar.getForeground() + ' ' + fsVar.getTimeStamp() + ' ' + ((Object) agn.a(fsVar.getTimeStamp())));
                    sb.append("\n");
                }
                sb.append("\n");
            }
            sb.append("\n");
            m("printActivityOriginData", sb);
        }
        sb.append("\n");
    }
}
