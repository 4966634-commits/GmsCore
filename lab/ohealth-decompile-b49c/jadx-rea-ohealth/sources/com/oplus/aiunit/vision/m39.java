package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/m39;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/HeartRate;", "heartRates", "Lcom/oplus/aiunit/vision/q49;", "heartRateStatList", "Lcom/oplus/aiunit/vision/y29;", "c", "(Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/y29;", "Lcom/heytap/health/core/widget/charts/data/HealthCandleEntry;", "f", "(Ljava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateCardTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateCardTransform.kt\ncom/heytap/health/heartrate/model/HeartRateCardTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1869#2,2:85\n1869#2,2:87\n*S KotlinDebug\n*F\n+ 1 HeartRateCardTransform.kt\ncom/heytap/health/heartrate/model/HeartRateCardTransform\n*L\n27#1:85,2\n58#1:87,2\n*E\n"})
/* loaded from: classes10.dex */
public final class m39 {
    public static final int d(HeartRate o1, HeartRate o2) {
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        return Intrinsics.compare(o1.getDataCreatedTimestamp(), o2.getDataCreatedTimestamp());
    }

    public static final int e(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @NotNull
    public final y29 c(@NotNull List<HeartRate> heartRates, @NotNull List<q49> heartRateStatList) {
        Intrinsics.checkNotNullParameter(heartRates, "heartRates");
        Intrinsics.checkNotNullParameter(heartRateStatList, "heartRateStatList");
        f2b.o("HeartRateCardTransform", "heartRates size:" + heartRates.size() + "/heartRateStatList size:" + heartRateStatList.size());
        ArrayList arrayList = new ArrayList();
        for (HeartRate heartRate : heartRates) {
            if (heartRate.getHeartRateType() == 0 || heartRate.getHeartRateType() == 2 || heartRate.getHeartRateType() == 7) {
                arrayList.add(heartRate);
            }
        }
        if (arrayList.size() > 1) {
            final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.k39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(m39.d((HeartRate) obj, (HeartRate) obj2));
                }
            };
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.l39
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m39.e(function2, obj, obj2);
                }
            });
        }
        y29 y29Var = new y29();
        if (!heartRateStatList.isEmpty()) {
            y29Var.h(heartRateStatList.get(0));
        }
        y29Var.i(arrayList);
        y29Var.g(f(arrayList));
        return y29Var;
    }

    public final List<HealthCandleEntry> f(List<HeartRate> heartRates) {
        ArrayList arrayList = new ArrayList();
        if (heartRates.isEmpty()) {
            arrayList.add(new HealthCandleEntry(-1.0f, 0.0f, 0.0f));
        } else {
            Iterator<T> it = heartRates.iterator();
            while (it.hasNext()) {
                int hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(((HeartRate) it.next()).getDataCreatedTimestamp()), ZoneId.systemDefault()).getHour();
                if (arrayList.isEmpty()) {
                    arrayList.add(new HealthCandleEntry(hour, r0.getHeartRateValue(), r0.getHeartRateValue()));
                } else {
                    HealthCandleEntry healthCandleEntry = (HealthCandleEntry) arrayList.get(arrayList.size() - 1);
                    float f = hour;
                    if (healthCandleEntry.getX() == f) {
                        healthCandleEntry.setLow(Math.min(healthCandleEntry.getLow(), r0.getHeartRateValue()));
                        healthCandleEntry.setHigh(Math.max(healthCandleEntry.getHigh(), r0.getHeartRateValue()));
                    } else {
                        arrayList.add(new HealthCandleEntry(f, r0.getHeartRateValue(), r0.getHeartRateValue()));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new HealthCandleEntry(-1.0f, 0.0f, 0.0f));
        }
        return arrayList;
    }
}
