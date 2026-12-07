package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0013\u0010\u0014Ja\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0017\u001a\u00020\u000e2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0019\u001a\u00020\u000b2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\bH\u0003¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0001¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/d5o;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "bucketType", "", "beginTime", "endTime", "", "shouldHandleLast", "Landroid/util/ArrayMap;", "", "Landroid/util/LongSparseArray;", "Lcom/oplus/aiunit/vision/wi0;", "e", "(Landroid/content/Context;IJJZ)Landroid/util/ArrayMap;", "b", "(I)J", "Lkotlin/Pair;", "bucketPair", "pkg", "timePair", DataCollection.COUNT, "", "statsOut", "", "d", "(Lkotlin/Pair;Ljava/lang/String;Lkotlin/Pair;ZLjava/util/Map;)V", "timeStart", "c", "(IJ)J", "timeEnd", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJ)Z", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class d5o {

    @NotNull
    public static final d5o a = new d5o();

    @JvmStatic
    @VisibleForTesting
    public static final boolean a(long timeStart, long timeEnd) {
        long j = timeEnd - timeStart;
        return 0 <= j && j < 86400001;
    }

    @JvmStatic
    @VisibleForTesting
    public static final long b(int bucketType) {
        if (bucketType == 0) {
            return 86400000L;
        }
        if (bucketType != 1) {
            return bucketType != 2 ? -1L : 60000L;
        }
        return 3600000L;
    }

    @JvmStatic
    public static final long c(int bucketType, long timeStart) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(agn.a);
        calendar.setTimeInMillis(timeStart);
        if (bucketType == 0) {
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        } else if (bucketType == 1) {
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
        } else if (bucketType == 2) {
            calendar.set(13, 0);
            calendar.set(14, 0);
        }
        return calendar.getTimeInMillis();
    }

    @JvmStatic
    @VisibleForTesting
    public static final void d(@NotNull Pair<Integer, Long> bucketPair, @NotNull String pkg, @NotNull Pair<Long, Long> timePair, boolean count, @NotNull Map<String, LongSparseArray<AppStats>> statsOut) {
        int i;
        String str;
        long j;
        long j2;
        long j3;
        Map<String, LongSparseArray<AppStats>> statsOut2 = statsOut;
        Intrinsics.checkNotNullParameter(bucketPair, "bucketPair");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(timePair, "timePair");
        Intrinsics.checkNotNullParameter(statsOut2, "statsOut");
        long jLongValue = timePair.getFirst().longValue();
        long jLongValue2 = timePair.getSecond().longValue();
        long jLongValue3 = bucketPair.getSecond().longValue();
        int iIntValue = bucketPair.getFirst().intValue();
        String str2 = "UsageTransformManager";
        if (!a(jLongValue, jLongValue2)) {
            ll2.a("UsageTransformManager", "process a abnormal time pair: " + jLongValue + AbstractJsonLexerKt.COMMA + jLongValue2);
            return;
        }
        long jC = c(iIntValue, jLongValue);
        long j4 = jC + jLongValue3;
        boolean z = count;
        while (jLongValue < jLongValue2) {
            long jMin = Math.min(j4, jLongValue2);
            long j5 = jMin - jLongValue;
            LongSparseArray<AppStats> longSparseArray = statsOut2.get(pkg);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray<>();
                statsOut2.put(pkg, longSparseArray);
            }
            AppStats appStats = longSparseArray.get(jC);
            if (appStats == null) {
                j = jLongValue2;
                str = str2;
                j2 = jLongValue3;
                i = iIntValue;
                AppStats appStats2 = new AppStats(pkg, 0L, 0, 0L, 0L, 0, 0L, 0L, 254, null);
                jLongValue = jLongValue;
                appStats2.g(jLongValue);
                j3 = jMin;
                appStats2.k(j3);
                jC = jC;
                longSparseArray.put(jC, appStats2);
                appStats = appStats2;
            } else {
                i = iIntValue;
                str = str2;
                j = jLongValue2;
                j2 = jLongValue3;
                j3 = jMin;
            }
            if (z) {
                appStats.j(appStats.getCount() + 1);
                z = false;
            }
            appStats.g(Math.min(appStats.getBeginTime(), jLongValue));
            appStats.k(Math.max(appStats.getEndTime(), j3));
            appStats.h(jC);
            int i2 = i;
            appStats.i(i2);
            appStats.l(pkg);
            appStats.m(appStats.getTotalTimeUsed() + j5);
            long j6 = j2;
            if (appStats.getTotalTimeUsed() > j6) {
                str2 = str;
                ll2.a(str2, "transform error, illegal stats " + appStats + ",but interval is " + j6);
                appStats.m(j6);
            } else {
                str2 = str;
            }
            long j7 = j3 + j6;
            jC += j6;
            long j8 = j3;
            iIntValue = i2;
            j4 = j7;
            jLongValue3 = j6;
            jLongValue = j8;
            statsOut2 = statsOut;
            jLongValue2 = j;
        }
    }

    @JvmStatic
    @VisibleForTesting
    @NotNull
    public static final ArrayMap<String, LongSparseArray<AppStats>> e(@NotNull Context context, int bucketType, long beginTime, long endTime, boolean shouldHandleLast) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jB = agn.b(beginTime);
        ll2.c("UsageTransformManager", "queryUsageStats buck:" + bucketType + " begin:" + ((Object) agn.a(beginTime)) + " to:" + ((Object) agn.a(endTime)) + ' ' + beginTime + ' ' + endTime + ' ' + jB);
        List<String> listE = e4e.e(context);
        Intrinsics.checkNotNullExpressionValue(listE, "getLauncherAppNameList(context)");
        Map<String, mi0> mapG = yc7.g(context, listE, beginTime, endTime, jB, shouldHandleLast);
        ArrayMap<String, LongSparseArray<AppStats>> arrayMap = new ArrayMap<>();
        long jB2 = b(bucketType);
        if (jB2 < 0) {
            ll2.a("UsageTransformManager", Intrinsics.stringPlus("illegal argument bucketType=", Integer.valueOf(bucketType)));
            return arrayMap;
        }
        Iterator<Map.Entry<String, mi0>> it = mapG.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().a().iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                d(new Pair(Integer.valueOf(bucketType), Long.valueOf(jB2)), ((ExtraAppUsage) pair.getFirst()).getPackageName(), new Pair(Long.valueOf(((ExtraAppUsage) pair.getFirst()).getTimeStamp()), Long.valueOf(((ExtraAppUsage) pair.getSecond()).getTimeStamp())), true, arrayMap);
            }
        }
        return arrayMap;
    }
}
