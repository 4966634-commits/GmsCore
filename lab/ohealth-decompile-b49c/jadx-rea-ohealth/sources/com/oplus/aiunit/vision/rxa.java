package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ju\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\n\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000f0\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012Jo\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2,\u0010\u0015\u001a(\u0012\u0004\u0012\u00020\n\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000f0\u00142\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0019\u0010\u001aJy\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2,\u0010\u0015\u001a(\u0012\u0004\u0012\u00020\n\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000f0\u00142\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00162\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJS\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2,\u0010\u0015\u001a(\u0012\u0004\u0012\u00020\n\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000f0\u0014H\u0001¢\u0006\u0004\b\u001f\u0010 JM\u0010$\u001a&\u0012\u0004\u0012\u00020\n\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f0\u000f0\u000f2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u0014H\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/rxa;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "beginTime", "endTime", "", "", "dateArray", "weekDateArray", "", "shouldHandleLast", "", "Lcom/oplus/aiunit/vision/i45;", "e", "(Landroid/content/Context;JJLjava/util/List;Ljava/util/List;Z)Ljava/util/Map;", "date", "Landroid/util/ArrayMap;", "dailyUsageMap", "Lkotlin/Triple;", "timeTriple", "", "d", "(Landroid/content/Context;Ljava/lang/String;Landroid/util/ArrayMap;Lkotlin/Triple;Z)V", "Lcom/oplus/aiunit/vision/g55;", "dailyUsageCache", "c", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aiunit/vision/g55;Landroid/util/ArrayMap;Lkotlin/Triple;Z)V", "b", "(Ljava/lang/String;Ljava/util/List;Landroid/util/ArrayMap;)V", "Landroid/util/LongSparseArray;", "Lcom/oplus/aiunit/vision/wi0;", "appUsageMaps", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/util/ArrayMap;)Ljava/util/Map;", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class rxa {

    @NotNull
    public static final rxa a = new rxa();

    @JvmStatic
    public static final Map<String, Map<String, Map<String, i45>>> a(ArrayMap<String, LongSparseArray<AppStats>> appUsageMaps) {
        ArrayMap arrayMap = new ArrayMap();
        new LinkedHashMap();
        new LinkedHashMap();
        Collection<LongSparseArray<AppStats>> collectionValues = appUsageMaps.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "appUsageMaps.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            LongSparseArray appStatsList = (LongSparseArray) it.next();
            Intrinsics.checkNotNullExpressionValue(appStatsList, "appStatsList");
            int size = appStatsList.size();
            for (int i = 0; i < size; i++) {
                appStatsList.keyAt(i);
                AppStats appStats = (AppStats) appStatsList.valueAt(i);
                int[] iArrI = agn.i(appStats.getBucketTime());
                Intrinsics.checkNotNullExpressionValue(iArrI, "splitDateHour(appStats.bucketTime)");
                Map arrayMap2 = (Map) arrayMap.get(String.valueOf(iArrI[0]));
                if (arrayMap2 == null) {
                    arrayMap2 = new ArrayMap();
                    arrayMap.put(String.valueOf(iArrI[0]), arrayMap2);
                }
                Map arrayMap3 = (Map) arrayMap2.get(String.valueOf(iArrI[1]));
                if (arrayMap3 == null) {
                    arrayMap3 = new ArrayMap();
                    arrayMap2.put(String.valueOf(iArrI[1]), arrayMap3);
                }
                arrayMap3.put(appStats.getPackageName(), new i45(appStats.getPackageName(), iArrI[0], iArrI[1], appStats.getCount(), appStats.getTotalTimeUsed()));
            }
        }
        return arrayMap;
    }

    @JvmStatic
    @VisibleForTesting
    public static final void b(@NotNull String date, @NotNull List<String> dateArray, @NotNull ArrayMap<String, Map<String, Map<String, i45>>> dailyUsageMap) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dateArray, "dateArray");
        Intrinsics.checkNotNullParameter(dailyUsageMap, "dailyUsageMap");
        if (dateArray.contains(date) || dailyUsageMap.containsKey(date)) {
            return;
        }
        dailyUsageMap.put(date, new ArrayMap());
    }

    @JvmStatic
    @VisibleForTesting
    public static final void c(@NotNull Context context, @NotNull String date, @NotNull g55 dailyUsageCache, @NotNull ArrayMap<String, Map<String, Map<String, i45>>> dailyUsageMap, @NotNull Triple<Long, Long, Long> timeTriple, boolean shouldHandleLast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dailyUsageCache, "dailyUsageCache");
        Intrinsics.checkNotNullParameter(dailyUsageMap, "dailyUsageMap");
        Intrinsics.checkNotNullParameter(timeTriple, "timeTriple");
        Map<String, Map<String, i45>> mapA = dailyUsageCache.a(date);
        long jLongValue = timeTriple.getFirst().longValue();
        long jLongValue2 = timeTriple.getSecond().longValue();
        ll2.c("UsageLoadDataUtils", "start queryUsageStats: maybeStartTime = " + jLongValue + ", beginTime = " + jLongValue2);
        if (mapA == null || mapA.isEmpty()) {
            long j = 86400000 + jLongValue;
            mapA = a(j >= jLongValue2 ? d5o.e(context, 1, Math.max(jLongValue, jLongValue2), j, shouldHandleLast) : new ArrayMap<>()).get(date);
            if (mapA == null) {
                mapA = new ArrayMap<>();
            }
            dailyUsageCache.b(date, mapA);
        }
        dailyUsageMap.put(date, mapA);
    }

    @JvmStatic
    @VisibleForTesting
    public static final void d(@NotNull Context context, @NotNull String date, @NotNull ArrayMap<String, Map<String, Map<String, i45>>> dailyUsageMap, @NotNull Triple<Long, Long, Long> timeTriple, boolean shouldHandleLast) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(dailyUsageMap, "dailyUsageMap");
        Intrinsics.checkNotNullParameter(timeTriple, "timeTriple");
        long jLongValue = timeTriple.getFirst().longValue();
        long jLongValue2 = timeTriple.getSecond().longValue();
        long jLongValue3 = timeTriple.getThird().longValue();
        ll2.c("UsageLoadDataUtils", "start queryUsageStats: maybeStartTime = " + jLongValue + ", beginTime = " + jLongValue2 + ", endTime = " + jLongValue3);
        Map<String, Map<String, i45>> arrayMap = a(d5o.e(context, 1, Math.max(jLongValue, jLongValue2), jLongValue3, shouldHandleLast)).get(date);
        if (arrayMap == null) {
            arrayMap = new ArrayMap<>();
        }
        dailyUsageMap.put(date, arrayMap);
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Map<String, Map<String, i45>>> e(@NotNull Context context, long beginTime, long endTime, @NotNull List<String> dateArray, @Nullable List<String> weekDateArray, boolean shouldHandleLast) {
        Object objM4889constructorimpl;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(dateArray, "dateArray");
        ArrayMap arrayMap = new ArrayMap();
        g55 g55VarA = ntb.a();
        ll2.c("UsageLoadDataUtils", "transformSevenUsageData() beginTime = " + beginTime + " , endTime = " + endTime + " , dateArray = " + ((Object) agn.h(dateArray)));
        for (String str : dateArray) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(Integer.parseInt(str)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = 0;
            }
            long jG = agn.g(((Number) objM4889constructorimpl).intValue());
            ll2.c("UsageLoadDataUtils", "transformSevenUsageData: " + str + ", maybeStartTime = " + jG + ", beginTime=" + beginTime + ", endTime=" + endTime);
            Triple triple = new Triple(Long.valueOf(jG), Long.valueOf(beginTime), Long.valueOf(endTime));
            if (agn.e(str)) {
                d(context2, str, arrayMap, triple, shouldHandleLast);
            } else {
                c(context2, str, g55VarA, arrayMap, triple, shouldHandleLast);
            }
            context2 = context;
        }
        if (weekDateArray != null) {
            Iterator<T> it = weekDateArray.iterator();
            while (it.hasNext()) {
                b((String) it.next(), dateArray, arrayMap);
            }
        }
        return arrayMap;
    }
}
