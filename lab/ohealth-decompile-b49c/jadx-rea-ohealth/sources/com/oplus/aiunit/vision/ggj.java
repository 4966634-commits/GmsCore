package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.newsleep.SleepAdvice;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.health.sleep.bean.SleepDayBean;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJI\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u001a\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b$\u0010#J\u001f\u0010(\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)JY\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150\t2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150\tH\u0002¢\u0006\u0004\b-\u0010.J+\u00102\u001a\u00020\u00192\u0006\u00100\u001a\u00020/2\b\u0010%\u001a\u0004\u0018\u00010\u00152\b\u00101\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b2\u00103J'\u00107\u001a\u00020\u00042\u0006\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u00108J%\u00109\u001a\b\u0012\u0004\u0012\u00020/0\t2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/ggj;", "", "<init>", "()V", "", "beforeChartLowestVisibleTime", "beforeChartHighestVisibleTime", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBeanList", "Lcom/oplus/aiunit/vision/p6j;", "c", "(JJJJLjava/util/List;)Lcom/oplus/aiunit/vision/p6j;", "Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;", "sleepAdviceList", "Lcom/oplus/aiunit/vision/yfj;", "d", "(JJJJLjava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/yfj;", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "curList", "beforeList", "sleepLawBean", "", "g", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/p6j;)V", "startTime", "endTime", "dataList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JJLjava/util/List;)Ljava/util/List;", "", "f", "(Ljava/util/List;)I", CmcdData.STREAM_TYPE_LIVE, "sleepMainData", "", "array", "j", "(Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;[I)V", "beforeMainSleepList", "curMainSleepList", "Lcom/oplus/aiunit/vision/eej;", "e", "(JJJJLjava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/eej;", "Lcom/oplus/aiunit/vision/fej;", "sleepStandardDayBean", "sleepAdvice", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fej;Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;Lcom/heytap/databaseengine/model/newsleep/SleepAdvice;)V", "hourMinute", "curMinTime", "beforeMinTime", CmcdData.STREAMING_FORMAT_HLS, "(IJJ)J", "k", "(JJ)Ljava/util/List;", "Lcom/oplus/aiunit/vision/w5j;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "getSleepIndexAlgorithm", "()Lcom/oplus/aiunit/vision/w5j;", "sleepIndexAlgorithm", "Lcom/oplus/aiunit/vision/efj;", "b", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/efj;", "sleepStatTransform", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepWeekLawTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepWeekLawTransform.kt\ncom/heytap/health/sleep/week/model/SleepWeekLawTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,651:1\n1869#2,2:652\n1869#2,2:654\n1869#2,2:656\n1869#2,2:658\n1869#2,2:660\n1869#2,2:662\n1869#2,2:664\n1869#2,2:666\n1869#2:668\n1869#2,2:669\n1869#2,2:671\n1870#2:673\n1869#2:674\n1869#2,2:675\n1869#2,2:677\n1870#2:679\n*S KotlinDebug\n*F\n+ 1 SleepWeekLawTransform.kt\ncom/heytap/health/sleep/week/model/SleepWeekLawTransform\n*L\n65#1:652,2\n108#1:654,2\n140#1:656,2\n199#1:658,2\n343#1:660,2\n404#1:662,2\n433#1:664,2\n464#1:666,2\n523#1:668\n527#1:669,2\n534#1:671,2\n523#1:673\n550#1:674\n554#1:675,2\n561#1:677,2\n550#1:679\n*E\n"})
/* loaded from: classes11.dex */
public final class ggj {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepIndexAlgorithm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.egj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ggj.n();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepStatTransform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fgj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ggj.o();
        }
    });

    public static final w5j n() {
        return new w5j();
    }

    public static final efj o() {
        return new efj();
    }

    @NotNull
    public final p6j c(long beforeChartLowestVisibleTime, long beforeChartHighestVisibleTime, long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<SleepDayBean> sleepDayBeanList) {
        SleepMainData sleepMainData;
        SleepMainData sleepMainData2;
        Intrinsics.checkNotNullParameter(sleepDayBeanList, "sleepDayBeanList");
        p6j p6jVar = new p6j();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (sleepDayBeanList.isEmpty()) {
            p6jVar.n(-10000);
            return p6jVar;
        }
        f2b.o("SleepWeekLawTransform", "buildSleepWeekCardData beforeStartTime2:" + beforeChartLowestVisibleTime + "/beforeEndTime:" + beforeChartHighestVisibleTime + "/startTime:" + chartLowestVisibleTime + "/endTime:" + chartHighestVisibleTime);
        for (SleepDayBean sleepDayBean : sleepDayBeanList) {
            long timestamp = sleepDayBean.getTimestamp();
            if (beforeChartLowestVisibleTime <= timestamp && timestamp <= beforeChartHighestVisibleTime && sleepDayBean.getMainSleep() != null && (sleepMainData2 = m().b(sleepDayBean, 0, 0L, 0L).getSleepMainData()) != null) {
                arrayList.add(sleepMainData2);
            }
            long timestamp2 = sleepDayBean.getTimestamp();
            if (chartLowestVisibleTime <= timestamp2 && timestamp2 <= chartHighestVisibleTime && sleepDayBean.getMainSleep() != null && (sleepMainData = m().b(sleepDayBean, 0, 0L, 0L).getSleepMainData()) != null) {
                arrayList2.add(sleepMainData);
            }
        }
        p6jVar.n(f(arrayList2));
        p6jVar.h(f(arrayList));
        g(arrayList2, arrayList, p6jVar);
        if (!arrayList2.isEmpty()) {
            p6jVar.k(i(chartLowestVisibleTime, chartHighestVisibleTime, arrayList2));
        }
        return p6jVar;
    }

    @NotNull
    public final yfj d(long beforeChartLowestVisibleTime, long beforeChartHighestVisibleTime, long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<SleepDayBean> sleepDayBeanList, @NotNull List<SleepAdvice> sleepAdviceList) {
        SleepMainData sleepMainData;
        SleepMainData sleepMainData2;
        Intrinsics.checkNotNullParameter(sleepDayBeanList, "sleepDayBeanList");
        Intrinsics.checkNotNullParameter(sleepAdviceList, "sleepAdviceList");
        f2b.o("SleepWeekLawTransform", "buildSleepWeekCardData beforeStartTime:" + beforeChartLowestVisibleTime + "/beforeEndTime:" + beforeChartHighestVisibleTime + "/startTime:" + chartLowestVisibleTime + "/endTime:" + chartHighestVisibleTime);
        p6j p6jVar = new p6j();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (sleepDayBeanList.isEmpty()) {
            p6jVar.n(-10000);
        } else {
            for (SleepDayBean sleepDayBean : sleepDayBeanList) {
                long timestamp = sleepDayBean.getTimestamp();
                if (beforeChartLowestVisibleTime <= timestamp && timestamp <= beforeChartHighestVisibleTime && sleepDayBean.getMainSleep() != null && (sleepMainData2 = m().b(sleepDayBean, 0, 0L, 0L).getSleepMainData()) != null) {
                    arrayList.add(sleepMainData2);
                }
                long timestamp2 = sleepDayBean.getTimestamp();
                if (chartLowestVisibleTime <= timestamp2 && timestamp2 <= chartHighestVisibleTime && sleepDayBean.getMainSleep() != null && (sleepMainData = m().b(sleepDayBean, 0, 0L, 0L).getSleepMainData()) != null) {
                    arrayList2.add(sleepMainData);
                }
            }
            p6jVar.n(f(arrayList2));
            p6jVar.h(f(arrayList));
            g(arrayList2, arrayList, p6jVar);
            if (!arrayList2.isEmpty()) {
                p6jVar.k(i(chartLowestVisibleTime, chartHighestVisibleTime, arrayList2));
            }
        }
        yfj yfjVar = new yfj();
        yfjVar.b(p6jVar);
        yfjVar.c(e(beforeChartLowestVisibleTime, beforeChartHighestVisibleTime, chartLowestVisibleTime, chartHighestVisibleTime, sleepAdviceList, arrayList, arrayList2));
        return yfjVar;
    }

    public final SleepStandardBean e(long beforeChartLowestVisibleTime, long beforeChartHighestVisibleTime, long chartLowestVisibleTime, long chartHighestVisibleTime, List<SleepAdvice> sleepAdviceList, List<SleepMainData> beforeMainSleepList, List<SleepMainData> curMainSleepList) {
        List<SleepStandardDayBean> listK = k(chartLowestVisibleTime, chartHighestVisibleTime);
        List<SleepStandardDayBean> listK2 = k(beforeChartLowestVisibleTime, beforeChartHighestVisibleTime);
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        for (SleepStandardDayBean sleepStandardDayBean : listK) {
            SleepMainData sleepMainData = null;
            for (SleepMainData sleepMainData2 : curMainSleepList) {
                if (sleepStandardDayBean.getCurMinTime() == wv8.a.f(sleepMainData2.getDate())) {
                    sleepMainData = sleepMainData2;
                    z2 = true;
                }
            }
            SleepAdvice sleepAdvice = null;
            for (SleepAdvice sleepAdvice2 : sleepAdviceList) {
                if (sleepStandardDayBean.getBeforeMinTime() == sleepAdvice2.getDataTimestamp()) {
                    sleepAdvice = sleepAdvice2;
                    z = true;
                }
            }
            p(sleepStandardDayBean, sleepMainData, sleepAdvice);
            if (sleepStandardDayBean.getIsStandard()) {
                i2++;
            }
        }
        boolean z3 = false;
        boolean z4 = false;
        for (SleepStandardDayBean sleepStandardDayBean2 : listK2) {
            SleepMainData sleepMainData3 = null;
            for (SleepMainData sleepMainData4 : beforeMainSleepList) {
                if (sleepStandardDayBean2.getCurMinTime() == wv8.a.f(sleepMainData4.getDate())) {
                    sleepMainData3 = sleepMainData4;
                    z3 = true;
                }
            }
            SleepAdvice sleepAdvice3 = null;
            for (SleepAdvice sleepAdvice4 : sleepAdviceList) {
                if (sleepStandardDayBean2.getBeforeMinTime() == sleepAdvice4.getDataTimestamp()) {
                    sleepAdvice3 = sleepAdvice4;
                    z4 = true;
                }
            }
            p(sleepStandardDayBean2, sleepMainData3, sleepAdvice3);
            if (sleepStandardDayBean2.getIsStandard()) {
                i++;
            }
        }
        SleepStandardBean sleepStandardBean = new SleepStandardBean();
        sleepStandardBean.b().addAll(listK);
        sleepStandardBean.a().addAll(listK2);
        sleepStandardBean.h(i2);
        sleepStandardBean.e(i);
        sleepStandardBean.g(z2);
        sleepStandardBean.f(z);
        sleepStandardBean.d(z3);
        sleepStandardBean.c(z4);
        return sleepStandardBean;
    }

    public final int f(List<SleepMainData> dataList) {
        int size = dataList.size();
        if (size < 4) {
            return -10000;
        }
        int iL = l(dataList);
        double d2 = ((iL * 200.0d) / 1440.0d) / (size - 1);
        double d3 = d2 - 100;
        f2b.c("SleepWeekLawTransform", "x:" + iL + "/x1:" + d2 + "/num:" + size + "/score:" + d3);
        double dPow = (d3 * 1.791125d) - 78.6635d;
        if (dPow > 100.0d) {
            dPow = 100.0d;
        }
        if (dPow <= 30.0d) {
            double d4 = 1;
            dPow = (10 * (d4 / (Math.pow(2.7183d, dPow * (-0.1d)) + d4))) + 20;
        }
        f2b.c("SleepWeekLawTransform", "calculateScore score:" + dPow);
        v2b.e("SleepWeekLawTransform", "calculateScore score:" + dPow);
        return (int) dPow;
    }

    public final void g(List<SleepMainData> curList, List<SleepMainData> beforeList, p6j sleepLawBean) {
        int i;
        if (!curList.isEmpty()) {
            int i2 = 0;
            long jB = 0;
            int i3 = 0;
            long j = 0;
            for (SleepMainData sleepMainData : curList) {
                if (sleepMainData.getTotalSleepTime() > 0) {
                    int i4 = i2 + 1;
                    int iA = v5j.a.a((int) sleepMainData.getSleepInTimeMinutesOffset());
                    if (iA > 0) {
                        j += iA;
                        i3++;
                        i = i4;
                    } else {
                        i = i4;
                        f2b.o("SleepWeekLawTransform", "date:" + sleepMainData.getDate() + "/cur sleepInTime error:" + sleepMainData.getSleepInTimeMinutesOffset());
                    }
                    jB += r14.b((int) sleepMainData.getSleepOutTimeMinutesOffset()) - 1;
                    i2 = i;
                }
            }
            if (i2 > 0) {
                sleepLawBean.m((int) (jB / i2));
            }
            if (i3 > 0) {
                sleepLawBean.l((int) (j / i3));
            }
        }
        if (beforeList.isEmpty()) {
            return;
        }
        long jB2 = 0;
        int i5 = 0;
        int i6 = 0;
        long j2 = 0;
        for (SleepMainData sleepMainData2 : beforeList) {
            if (sleepMainData2.getTotalSleepTime() > 0) {
                i5++;
                int iA2 = v5j.a.a((int) sleepMainData2.getSleepInTimeMinutesOffset());
                if (iA2 > 0) {
                    j2 += iA2;
                    i6++;
                } else {
                    f2b.o("SleepWeekLawTransform", "date:" + sleepMainData2.getDate() + "/before sleepInTime error:" + sleepMainData2.getSleepInTimeMinutesOffset());
                }
                jB2 += r9.b((int) sleepMainData2.getSleepOutTimeMinutesOffset());
            }
        }
        if (i5 > 0) {
            sleepLawBean.j((int) (jB2 / i5));
        }
        if (i6 > 0) {
            sleepLawBean.i((int) (j2 / i6));
        }
    }

    public final long h(int hourMinute, long curMinTime, long beforeMinTime) {
        if (hourMinute / 60 >= 20) {
            curMinTime = beforeMinTime;
        }
        return (hourMinute * 60000) + curMinTime;
    }

    public final List<SleepMainData> i(long startTime, long endTime, List<SleepMainData> dataList) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= epochDay) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusDays(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                SleepMainData sleepMainData = new SleepMainData();
                sleepMainData.setDate(wv8.a.d(epochMilli));
                arrayList.add(sleepMainData);
                if (j == epochDay) {
                    break;
                }
                j++;
            }
        }
        for (SleepMainData sleepMainData2 : dataList) {
            int epochDay2 = (int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(wv8.a.f(sleepMainData2.getDate())), zoneIdSystemDefault).toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay());
            if (epochDay2 >= 0 && epochDay2 < arrayList.size()) {
                arrayList.set(epochDay2, sleepMainData2);
            }
        }
        return arrayList;
    }

    public final void j(SleepMainData sleepMainData, int[] array) {
        long jO = wv8.a.o(sleepMainData.getSleepInTime());
        int size = sleepMainData.getSleepUnitDataList().size();
        for (int i = 0; i < size; i++) {
            SleepPiece sleepPiece = sleepMainData.getSleepUnitDataList().get(i);
            long j = 60000;
            int endTimestamp = (int) ((sleepPiece.getEndTimestamp() - sleepPiece.getStartTimestamp()) / j);
            if (sleepPiece.getSleepType() != 0) {
                int startTimestamp = (int) ((sleepPiece.getStartTimestamp() - jO) / j);
                if (startTimestamp < 0 || startTimestamp >= 1440) {
                    f2b.o("SleepWeekLawTransform", "fillData offsetMinute error curDayStartTime:" + jO + "/" + sleepPiece.getStartTimestamp() + "/offsetMinute:" + startTimestamp);
                } else {
                    f2b.c("SleepWeekLawTransform", "durationMinute:" + endTimestamp + ", offsetStart:" + startTimestamp + ", offsetEnd:" + (startTimestamp + endTimestamp));
                    for (int i2 = 0; i2 < endTimestamp; i2++) {
                        int i3 = startTimestamp + i2;
                        if (i3 > 0 && i3 < array.length) {
                            array[i3] = 1;
                        }
                    }
                }
            }
        }
    }

    public final List<SleepStandardDayBean> k(long startTime, long endTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay();
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= epochDay) {
            while (true) {
                long epochMilli = localDateTimeOfInstant.plusDays(j).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                SleepStandardDayBean sleepStandardDayBean = new SleepStandardDayBean();
                sleepStandardDayBean.k(epochMilli);
                sleepStandardDayBean.j(wv8.a.o(epochMilli));
                sleepStandardDayBean.i(epochMilli - 86400000);
                arrayList.add(sleepStandardDayBean);
                if (j == epochDay) {
                    break;
                }
                j++;
            }
        }
        return arrayList;
    }

    public final int l(List<SleepMainData> dataList) {
        int size = dataList.size();
        int[][] iArr = new int[size][];
        for (int i = 0; i < size; i++) {
            iArr[i] = new int[1440];
        }
        int size2 = dataList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            j(dataList.get(i2), iArr[i2]);
        }
        int i3 = size - 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int[] iArr2 = iArr[i4];
            int i6 = i4 + 1;
            int[] iArr3 = iArr[i6];
            int length = iArr2.length;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                if (iArr2[i8] == iArr3[i8]) {
                    i5++;
                    i7++;
                }
            }
            f2b.c("SleepWeekLawTransform", ":" + i4 + " day, Number of sleeps of the same data type:" + i7 + ", total:" + i5);
            i4 = i6;
        }
        return i5;
    }

    public final efj m() {
        return (efj) this.sleepStatTransform.getValue();
    }

    public final void p(SleepStandardDayBean sleepStandardDayBean, SleepMainData sleepMainData, SleepAdvice sleepAdvice) {
        if (sleepMainData != null) {
            sleepStandardDayBean.m(sleepMainData.getSleepInTime());
            sleepStandardDayBean.o(sleepMainData.getSleepOutTime());
            sleepStandardDayBean.q(sleepMainData.getTotalSleepTime());
            sleepStandardDayBean.n(sleepMainData);
        }
        if (sleepAdvice != null) {
            sleepStandardDayBean.f(h(sleepAdvice.getBedtime(), sleepStandardDayBean.getCurMinTime(), sleepStandardDayBean.getBeforeMinTime()) + 1800000);
            sleepStandardDayBean.g(h(sleepAdvice.getOutBedtime(), sleepStandardDayBean.getCurMinTime(), sleepStandardDayBean.getBeforeMinTime()));
            sleepStandardDayBean.h(sleepAdvice.getDuration());
            sleepStandardDayBean.l(sleepAdvice);
        }
        if (sleepStandardDayBean.getTotalSleepTime() <= 0 || sleepStandardDayBean.getAdviceSleepTime() <= 0 || sleepStandardDayBean.getAdviceSleepTime() > sleepStandardDayBean.getTotalSleepTime()) {
            return;
        }
        sleepStandardDayBean.p(true);
    }
}
