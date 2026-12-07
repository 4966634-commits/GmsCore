package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/s12;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/BreathRate;", "breathRateList", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/p02;", "c", "(Ljava/util/List;JJ)Lcom/oplus/aiunit/vision/p02;", "f", "(JJ)Lcom/oplus/aiunit/vision/p02;", "time", "g", "(J)J", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBreathRateTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BreathRateTransform.kt\ncom/heytap/health/sleep/day/model/BreathRateTransform\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,122:1\n216#2,2:123\n*S KotlinDebug\n*F\n+ 1 BreathRateTransform.kt\ncom/heytap/health/sleep/day/model/BreathRateTransform\n*L\n60#1:123,2\n*E\n"})
/* loaded from: classes11.dex */
public final class s12 {
    public static final int d(BreathRate breathRate, BreathRate breathRate2) {
        long dataCreatedTimestamp = breathRate.getDataCreatedTimestamp() - breathRate2.getDataCreatedTimestamp();
        if (dataCreatedTimestamp > 0) {
            return 1;
        }
        return dataCreatedTimestamp < 0 ? -1 : 0;
    }

    public static final int e(TimeStampedCandleEntry timeStampedCandleEntry, TimeStampedCandleEntry timeStampedCandleEntry2) {
        long timestamp = timeStampedCandleEntry.getTimestamp() - timeStampedCandleEntry2.getTimestamp();
        if (timestamp > 0) {
            return 1;
        }
        return timestamp < 0 ? -1 : 0;
    }

    @NotNull
    public final p02 c(@NotNull List<BreathRate> breathRateList, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(breathRateList, "breathRateList");
        if (breathRateList.isEmpty()) {
            return f(startTime, endTime);
        }
        CollectionsKt.sortWith(breathRateList, new Comparator() { // from class: com.oplus.aiunit.vision.q12
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return s12.d((BreathRate) obj, (BreathRate) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(48);
        Iterator<BreathRate> it = breathRateList.iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (it.hasNext()) {
            long jG = g(it.next().getDataCreatedTimestamp());
            long j = 1800000 + jG;
            float fIntValue = r11.getValue().intValue() / 10.0f;
            if (f2 > fIntValue || f2 == f) {
                f2 = fIntValue;
            }
            if (f3 < fIntValue) {
                f3 = fIntValue;
            }
            if (map.containsKey(Long.valueOf(jG))) {
                TimeStampedCandleEntry timeStampedCandleEntry = (TimeStampedCandleEntry) map.get(Long.valueOf(jG));
                Intrinsics.checkNotNull(timeStampedCandleEntry);
                if (timeStampedCandleEntry.getHigh() < fIntValue) {
                    timeStampedCandleEntry.setHigh(fIntValue);
                }
                if (timeStampedCandleEntry.getLow() > fIntValue) {
                    timeStampedCandleEntry.setLow(fIntValue);
                }
            } else {
                TimeStampedCandleEntry timeStampedCandleEntry2 = new TimeStampedCandleEntry();
                timeStampedCandleEntry2.setTimestamp(jG);
                timeStampedCandleEntry2.setEndTimestamp(j);
                timeStampedCandleEntry2.setLow(fIntValue);
                timeStampedCandleEntry2.setHigh(fIntValue);
                map.put(Long.valueOf(jG), timeStampedCandleEntry2);
            }
            f = 0.0f;
        }
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add(((Map.Entry) it2.next()).getValue());
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.r12
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return s12.e((TimeStampedCandleEntry) obj, (TimeStampedCandleEntry) obj2);
            }
        });
        p02 p02Var = new p02();
        p02Var.h(startTime);
        p02Var.g(endTime);
        p02Var.f(f2);
        p02Var.e(f3);
        p02Var.d(arrayList);
        return p02Var;
    }

    public final p02 f(long startTime, long endTime) {
        ArrayList arrayList = new ArrayList();
        TimeStampedCandleEntry timeStampedCandleEntry = new TimeStampedCandleEntry();
        timeStampedCandleEntry.setLow(0.0f);
        timeStampedCandleEntry.setHigh(0.0f);
        timeStampedCandleEntry.setTimestamp(startTime);
        TimeStampedCandleEntry timeStampedCandleEntry2 = new TimeStampedCandleEntry();
        timeStampedCandleEntry2.setLow(0.0f);
        timeStampedCandleEntry2.setHigh(0.0f);
        timeStampedCandleEntry2.setTimestamp(endTime);
        arrayList.add(timeStampedCandleEntry);
        arrayList.add(timeStampedCandleEntry2);
        p02 p02Var = new p02();
        p02Var.h(startTime);
        p02Var.g(endTime);
        p02Var.d(arrayList);
        return p02Var;
    }

    public final long g(long time) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
        int minute = localDateTimeOfInstant.getMinute();
        int i = 30;
        if (minute >= 0 && minute < 30) {
            i = 0;
        }
        return localDateTimeOfInstant.withMinute(i).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
