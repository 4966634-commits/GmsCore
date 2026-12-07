package com.heytap.health.cardiovascular.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.cardiovascular.model.DataType;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.SignsData;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;", "originData", "Ljava/util/LinkedHashMap;", "", "Lcom/heytap/health/cardiovascular/util/QuicklyCheckupV2DateUtil$Companion$a;", "Lkotlin/collections/LinkedHashMap;", "b", "(Lcom/heytap/health/cardiovascular/model/MultipleSignsAnalysis;)Ljava/util/LinkedHashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightDataConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightDataConvert.kt\ncom/heytap/health/cardiovascular/util/InsightDataConvertKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,133:1\n1869#2:134\n1563#2:135\n1634#2,3:136\n1563#2:139\n1634#2,3:140\n1870#2:143\n1869#2,2:146\n216#3,2:144\n216#3,2:148\n*S KotlinDebug\n*F\n+ 1 InsightDataConvert.kt\ncom/heytap/health/cardiovascular/util/InsightDataConvertKt\n*L\n40#1:134\n45#1:135\n45#1:136,3\n47#1:139\n47#1:140,3\n40#1:143\n97#1:146,2\n71#1:144,2\n125#1:148,2\n*E\n"})
/* loaded from: classes8.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> a(@Nullable MultipleSignsAnalysis multipleSignsAnalysis) {
        Integer num;
        if (multipleSignsAnalysis == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<SignsData> details = multipleSignsAnalysis.getDetails();
        if (details != null) {
            for (SignsData signsData : details) {
                List<Long> timeList = signsData.getTimeList();
                int size = timeList != null ? timeList.size() : 0;
                List<Long> values = signsData.getValues();
                int iMin = Math.min(size, values != null ? values.size() : 0);
                int type = DataType.INSLEEP.getType();
                Integer type2 = signsData.getType();
                if (type2 != null && type == type2.intValue()) {
                    for (int i = 0; i < iMin; i++) {
                        List<Long> timeList2 = signsData.getTimeList();
                        Intrinsics.checkNotNull(timeList2);
                        long jLongValue = timeList2.get(i).longValue();
                        List<Long> values2 = signsData.getValues();
                        Intrinsics.checkNotNull(values2);
                        long jLongValue2 = values2.get(i).longValue() * 1000;
                        linkedHashMap2.put(Integer.valueOf((int) jLongValue), Integer.valueOf((((int) ((jLongValue2 - z45.n(z45.t(jLongValue2))) / 1000)) + 14400) % 86400));
                    }
                } else {
                    int type3 = DataType.SLEEP_HR.getType();
                    Integer type4 = signsData.getType();
                    if (type4 != null && type3 == type4.intValue()) {
                        for (int i2 = 0; i2 < iMin; i2++) {
                            List<Long> timeList3 = signsData.getTimeList();
                            Intrinsics.checkNotNull(timeList3);
                            long jLongValue3 = timeList3.get(i2).longValue();
                            List<Long> values3 = signsData.getValues();
                            Intrinsics.checkNotNull(values3);
                            long jLongValue4 = values3.get(i2).longValue();
                            List<Integer> safeUpperLimit = signsData.getSafeUpperLimit();
                            int iIntValue = (safeUpperLimit == null || (num = (Integer) CollectionsKt.getOrNull(safeUpperLimit, i2)) == null) ? 0 : num.intValue();
                            linkedHashMap.put(Integer.valueOf((int) jLongValue3), TuplesKt.to(Integer.valueOf((int) jLongValue4), Boolean.valueOf(jLongValue4 > 0 && iIntValue > 0 && jLongValue4 > ((long) iIntValue))));
                        }
                    }
                }
            }
        }
        LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> linkedHashMap3 = new LinkedHashMap<>();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            Pair pair = (Pair) entry.getValue();
            linkedHashMap3.put(entry.getKey(), new QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar(iIntValue2, ((Number) pair.component1()).intValue(), ((Boolean) pair.component2()).booleanValue(), (Integer) linkedHashMap2.get(Integer.valueOf(iIntValue2)), null));
        }
        return linkedHashMap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> b(@Nullable MultipleSignsAnalysis multipleSignsAnalysis) {
        Integer num;
        ArrayList arrayList;
        if (multipleSignsAnalysis == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<SignsData> details = multipleSignsAnalysis.getDetails();
        if (details != null) {
            for (SignsData signsData : details) {
                List<Long> timeList = signsData.getTimeList();
                int size = timeList != null ? timeList.size() : 0;
                List<Long> values = signsData.getValues();
                int iMin = Math.min(size, values != null ? values.size() : 0);
                int type = DataType.WRIST_TEMPER.getType();
                Integer type2 = signsData.getType();
                if (type2 != null && type == type2.intValue()) {
                    List<Long> values2 = signsData.getValues();
                    if (values2 != null) {
                        List<Long> list = values2;
                        List<Integer> baselines = signsData.getBaselines();
                        if (baselines == null) {
                            baselines = CollectionsKt.emptyList();
                        }
                        List listZip = CollectionsKt.zip(list, baselines);
                        if (listZip != null) {
                            List<Pair> list2 = listZip;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (Pair pair : list2) {
                                arrayList2.add(Long.valueOf(((Number) pair.getFirst()).longValue() - ((Number) pair.getSecond()).longValue()));
                            }
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Float.valueOf(((Number) it.next()).longValue() / 100.0f));
                            }
                        } else {
                            arrayList = null;
                        }
                        for (int i = 0; i < iMin; i++) {
                            List<Long> timeList2 = signsData.getTimeList();
                            Intrinsics.checkNotNull(timeList2);
                            linkedHashMap2.put(Integer.valueOf((int) timeList2.get(i).longValue()), arrayList != null ? (Float) CollectionsKt.getOrNull(arrayList, i) : null);
                        }
                    }
                } else {
                    int type3 = DataType.SLEEP_HR.getType();
                    Integer type4 = signsData.getType();
                    if (type4 != null && type3 == type4.intValue()) {
                        for (int i2 = 0; i2 < iMin; i2++) {
                            List<Long> timeList3 = signsData.getTimeList();
                            Intrinsics.checkNotNull(timeList3);
                            long jLongValue = timeList3.get(i2).longValue();
                            List<Long> values3 = signsData.getValues();
                            Intrinsics.checkNotNull(values3);
                            long jLongValue2 = values3.get(i2).longValue();
                            List<Integer> safeUpperLimit = signsData.getSafeUpperLimit();
                            linkedHashMap.put(Integer.valueOf((int) jLongValue), TuplesKt.to(Integer.valueOf((int) jLongValue2), Boolean.valueOf(jLongValue2 > 0 && jLongValue2 > ((long) ((safeUpperLimit == null || (num = (Integer) CollectionsKt.getOrNull(safeUpperLimit, i2)) == null) ? 0 : num.intValue())))));
                        }
                    }
                }
            }
        }
        LinkedHashMap<Integer, QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar> linkedHashMap3 = new LinkedHashMap<>();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Pair pair2 = (Pair) entry.getValue();
            linkedHashMap3.put(entry.getKey(), new QuicklyCheckupV2DateUtil.Companion.SleepHrChartBar(iIntValue, ((Number) pair2.component1()).intValue(), ((Boolean) pair2.component2()).booleanValue(), null, (Float) linkedHashMap2.get(Integer.valueOf(iIntValue))));
        }
        return linkedHashMap3;
    }
}
