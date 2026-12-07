package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.health.sleep.disturb.algorithm.bean.AppStats;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u0012\u0010\u000f\u001a#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000f\u001a9\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, d2 = {"", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/DisturbSleep;", "f", "(JJ)Ljava/util/List;", "g", "", "Lcom/oplus/aiunit/vision/s4o;", "usageList", "", "e", "(JJLjava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "d", "disturbSleepList", "b", "c", "", "date", "Lcom/heytap/databaseengine/model/DisturbSleepStat;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;JJI)Ljava/util/List;", "Ljava/util/HashMap;", "", "Ljava/util/HashMap;", "appNameCache", "sleep_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsageDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageDataUtil.kt\ncom/heytap/health/sleep/disturb/util/UsageDataUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,373:1\n1869#2,2:374\n1011#2,2:376\n1869#2,2:378\n1869#2,2:380\n1869#2,2:384\n1869#2,2:386\n216#3,2:382\n*S KotlinDebug\n*F\n+ 1 UsageDataUtil.kt\ncom/heytap/health/sleep/disturb/util/UsageDataUtilKt\n*L\n104#1:374,2\n111#1:376,2\n114#1:378,2\n139#1:380,2\n213#1:384,2\n252#1:386,2\n168#1:382,2\n*E\n"})
/* loaded from: classes11.dex */
public final class v4o {

    @NotNull
    public static final HashMap<String, String> a = new HashMap<>();

    public static final List<DisturbSleep> a(List<s4o> list) {
        List<DisturbSleep> listC = c(b(d(list)));
        ArrayList arrayList = new ArrayList();
        for (DisturbSleep disturbSleep : listC) {
            if (disturbSleep.getUseTime() > 0) {
                jd6.a("UsageDataUtil", "one app data: " + disturbSleep);
                arrayList.add(disturbSleep);
            }
        }
        return arrayList;
    }

    public static final List<DisturbSleep> b(List<DisturbSleep> list) {
        ArrayList arrayList = new ArrayList();
        for (DisturbSleep disturbSleep : list) {
            if (arrayList.isEmpty()) {
                arrayList.add(disturbSleep);
            } else {
                DisturbSleep disturbSleep2 = (DisturbSleep) arrayList.get(arrayList.size() - 1);
                if (TextUtils.equals(disturbSleep2.getPackageName(), disturbSleep.getPackageName())) {
                    long startTimestamp = (disturbSleep.getStartTimestamp() - (disturbSleep2.getStartTimestamp() + (disturbSleep2.getUseTime() * 1000))) / 1000;
                    if (startTimestamp > 0 || disturbSleep.getStartTimestamp() < disturbSleep2.getStartTimestamp()) {
                        arrayList.add(disturbSleep);
                    } else {
                        disturbSleep2.setUseTime(disturbSleep2.getUseTime() + disturbSleep.getUseTime() + ((int) startTimestamp));
                    }
                } else {
                    arrayList.add(disturbSleep);
                }
            }
        }
        return arrayList;
    }

    public static final List<DisturbSleep> c(List<DisturbSleep> list) {
        ArrayList arrayList = new ArrayList();
        for (DisturbSleep disturbSleep : list) {
            int useTime = disturbSleep.getUseTime();
            long startTimestamp = disturbSleep.getStartTimestamp();
            long j = 1800000;
            long j2 = startTimestamp % j;
            int i = ((int) (j - j2)) / 1000;
            if (useTime <= i) {
                arrayList.add(disturbSleep);
            } else {
                DisturbSleep disturbSleep2 = new DisturbSleep();
                disturbSleep2.setPackageName(disturbSleep.getPackageName());
                disturbSleep2.setAppName(disturbSleep.getAppName());
                disturbSleep2.setSsoid(disturbSleep.getSsoid());
                disturbSleep2.setStartTimestamp(startTimestamp);
                disturbSleep2.setUseTime(i);
                arrayList.add(disturbSleep2);
                long j3 = (startTimestamp - j2) + j;
                int i2 = useTime - i;
                int i3 = i2 / 1800;
                int i4 = i3 + 1;
                for (int i5 = 0; i5 < i4; i5++) {
                    DisturbSleep disturbSleep3 = new DisturbSleep();
                    disturbSleep3.setPackageName(disturbSleep.getPackageName());
                    disturbSleep3.setAppName(disturbSleep.getAppName());
                    disturbSleep3.setSsoid(disturbSleep.getSsoid());
                    disturbSleep3.setStartTimestamp((i5 * 1800000) + j3);
                    if (i5 < i3) {
                        disturbSleep3.setUseTime(1800);
                    } else {
                        disturbSleep3.setUseTime(i2 % 1800);
                    }
                    arrayList.add(disturbSleep3);
                }
            }
        }
        return arrayList;
    }

    public static final List<DisturbSleep> d(List<s4o> list) {
        String str;
        ArrayList arrayList = new ArrayList();
        String ssoid = bm.a().getSsoid();
        for (s4o s4oVar : list) {
            Long duration = s4oVar.getDuration();
            Intrinsics.checkNotNull(duration);
            int iIntValue = new BigDecimal(duration.longValue()).divide(new BigDecimal(1000), 0, RoundingMode.HALF_UP).intValue();
            if (iIntValue > 0) {
                DisturbSleep disturbSleep = new DisturbSleep();
                disturbSleep.setSsoid(ssoid);
                disturbSleep.setPackageName(s4oVar.getPackageName());
                Long startTime = s4oVar.getStartTime();
                Intrinsics.checkNotNull(startTime);
                disturbSleep.setStartTimestamp(startTime.longValue());
                disturbSleep.setUseTime(iIntValue);
                HashMap<String, String> map = a;
                if (map.containsKey(s4oVar.getPackageName())) {
                    str = map.get(s4oVar.getPackageName());
                } else {
                    String strB = b4e.b(s4oVar.getPackageName());
                    String packageName = s4oVar.getPackageName();
                    Intrinsics.checkNotNull(packageName);
                    map.put(packageName, strB);
                    str = strB;
                }
                disturbSleep.setAppName(str);
                arrayList.add(disturbSleep);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(long j, long j2, List<s4o> list) {
        Long lValueOf;
        x4o x4oVar = x4o.a;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        Iterator<T> it = x4oVar.g(contextA, j, j2).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int size = ((List) entry.getValue()).size();
            s4o s4oVar = null;
            for (int i = 0; i < size; i++) {
                AppStats appStats = (AppStats) ((List) entry.getValue()).get(i);
                if (s4oVar == null) {
                    s4oVar = new s4o(appStats.getPackageName(), Long.valueOf(appStats.getBeginTime()), Long.valueOf(appStats.getTotalTimeUsed()));
                } else {
                    Long startTime = s4oVar.getStartTime();
                    if (startTime != null) {
                        long jLongValue = startTime.longValue();
                        Long duration = s4oVar.getDuration();
                        Intrinsics.checkNotNull(duration);
                        lValueOf = Long.valueOf(jLongValue + duration.longValue());
                    } else {
                        lValueOf = null;
                    }
                    if (TextUtils.equals(s4oVar.getPackageName(), appStats.getPackageName())) {
                        long beginTime = appStats.getBeginTime();
                        if (lValueOf != null && beginTime == lValueOf.longValue()) {
                            Long duration2 = s4oVar.getDuration();
                            s4oVar.d(duration2 != null ? Long.valueOf(duration2.longValue() + appStats.getTotalTimeUsed()) : null);
                        } else {
                            list.add(s4oVar);
                            s4oVar = new s4o(appStats.getPackageName(), Long.valueOf(appStats.getBeginTime()), Long.valueOf(appStats.getTotalTimeUsed()));
                        }
                    }
                }
                if (i == size - 1) {
                    list.add(s4oVar);
                }
            }
        }
    }

    @NotNull
    public static final List<DisturbSleep> f(long j, long j2) {
        if (j > 0 && j2 > 0 && j < j2) {
            return g(j, j2);
        }
        jd6.c("UsageDataUtil", "queryDisturbData parameter error!");
        List<DisturbSleep> list = Collections.EMPTY_LIST;
        Intrinsics.checkNotNullExpressionValue(list, "emptyList(...)");
        return list;
    }

    @NotNull
    public static final List<DisturbSleep> g(long j, long j2) {
        jd6.c("UsageDataUtil", "queryDisturbDataFromLocal");
        ArrayList arrayList = new ArrayList();
        e(j, j2, arrayList);
        return a(arrayList);
    }

    @NotNull
    public static final List<DisturbSleepStat> h(@NotNull List<? extends DisturbSleep> disturbSleepList, long j, long j2, int i) {
        List list;
        Intrinsics.checkNotNullParameter(disturbSleepList, "disturbSleepList");
        wv8 wv8Var = wv8.a;
        jd6.c("UsageDataUtil", "convert stat " + j + " ,:" + wv8Var.x(j, "yyy-MMM-dd HH:mm") + "/" + j2 + " ,:" + wv8Var.x(j2, "yyy-MMM-dd HH:mm") + " /" + i);
        String ssoid = bm.a().getSsoid();
        HashMap map = new HashMap();
        for (DisturbSleep disturbSleep : disturbSleepList) {
            jd6.a("UsageDataUtil", "db details item:" + disturbSleep);
            if (!map.containsKey(disturbSleep.getPackageName())) {
                map.put(disturbSleep.getPackageName(), new ArrayList());
            }
            long startTimestamp = disturbSleep.getStartTimestamp();
            if (j <= startTimestamp && startTimestamp < j2 && (list = (List) map.get(disturbSleep.getPackageName())) != null) {
                list.add(disturbSleep);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            List arrayList2 = (List) map.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            DisturbSleepStat disturbSleepStat = new DisturbSleepStat();
            disturbSleepStat.setPackageName(str);
            disturbSleepStat.setDate(i);
            disturbSleepStat.setAppName(b4e.b(str));
            disturbSleepStat.setSsoid(ssoid);
            disturbSleepStat.setTimezone(h55.s(null));
            disturbSleepStat.setLunchCount(0);
            disturbSleepStat.setTotalDuration(uc6.s(arrayList2));
            arrayList.add(disturbSleepStat);
            jd6.c("UsageDataUtil", "stat item: " + disturbSleepStat);
        }
        return arrayList;
    }
}
