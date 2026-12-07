package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nJC\u0010\u0011\u001a*\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rj\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e`\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/d8l;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/zdl;", "statList", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "timeDbList", "Ljava/util/HashMap;", "", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "Lkotlin/collections/HashMap;", "b", "(Ljava/util/List;)Ljava/util/HashMap;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepDataHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDataHandle.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDataHandle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1869#2,2:67\n1869#2,2:69\n*S KotlinDebug\n*F\n+ 1 StepDataHandle.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDataHandle\n*L\n20#1:67,2\n33#1:69,2\n*E\n"})
/* loaded from: classes11.dex */
public final class d8l {
    @NotNull
    public final ConcurrentHashMap<LocalDate, StepStat> a(@NotNull List<StepStat> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        ConcurrentHashMap<LocalDate, StepStat> concurrentHashMap = new ConcurrentHashMap<>();
        for (StepStat stepStat : statList) {
            concurrentHashMap.put(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(stepStat.getTimeStamp()), stepStat);
        }
        return concurrentHashMap;
    }

    @NotNull
    public final HashMap<LocalDate, List<HealthSingleBarEntry>> b(@NotNull List<? extends TimeStampedData> timeDbList) {
        Intrinsics.checkNotNullParameter(timeDbList, "timeDbList");
        HashMap<LocalDate, List<HealthSingleBarEntry>> map = new HashMap<>();
        for (TimeStampedData timeStampedData : timeDbList) {
            LocalDateTime localDateTimeK = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.k(timeStampedData.getTimestamp());
            LocalDate localDate = localDateTimeK.toLocalDate();
            int hour = localDateTimeK.getHour();
            int minute = localDateTimeK.getMinute();
            if (map.containsKey(localDate)) {
                List<HealthSingleBarEntry> copyOnWriteArrayList = map.get(localDate);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                }
                float f = minute < 30 ? hour : hour + 0.5f;
                if (((HealthSingleBarEntry) CollectionsKt.last((List) copyOnWriteArrayList)).getX() == f) {
                    HealthSingleBarEntry healthSingleBarEntry = (HealthSingleBarEntry) CollectionsKt.last((List) copyOnWriteArrayList);
                    healthSingleBarEntry.setY(healthSingleBarEntry.getY() + timeStampedData.getY());
                } else {
                    copyOnWriteArrayList.add(new HealthSingleBarEntry(f, timeStampedData.getY(), Long.valueOf(timeStampedData.getTimestamp()), xt7.b(com.heytap.health.step.R$color.step_29CD68)));
                }
            } else {
                map.put(localDate, new CopyOnWriteArrayList(CollectionsKt.mutableListOf(new HealthSingleBarEntry(hour, timeStampedData.getY(), Long.valueOf(timeStampedData.getTimestamp()), xt7.b(com.heytap.health.step.R$color.step_29CD68)))));
            }
        }
        return map;
    }
}
