package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/xkj;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/snore/SnoreEnvNoise;", "snoreEnvNoiseList", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/hkj;", "b", "(Ljava/util/List;JJ)Lcom/oplus/aiunit/vision/hkj;", "d", "(JJ)Lcom/oplus/aiunit/vision/hkj;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class xkj {
    public static final int c(SnoreEnvNoise snoreEnvNoise, SnoreEnvNoise snoreEnvNoise2) {
        long dataTimestamp = snoreEnvNoise.getDataTimestamp() - snoreEnvNoise2.getDataTimestamp();
        if (dataTimestamp > 0) {
            return 1;
        }
        return dataTimestamp < 0 ? -1 : 0;
    }

    @NotNull
    public final hkj b(@NotNull List<SnoreEnvNoise> snoreEnvNoiseList, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(snoreEnvNoiseList, "snoreEnvNoiseList");
        if (snoreEnvNoiseList.isEmpty()) {
            return d(startTime, endTime);
        }
        CollectionsKt.sortWith(snoreEnvNoiseList, new Comparator() { // from class: com.oplus.aiunit.vision.wkj
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return xkj.c((SnoreEnvNoise) obj, (SnoreEnvNoise) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (SnoreEnvNoise snoreEnvNoise : snoreEnvNoiseList) {
            Integer value = snoreEnvNoise.getValue();
            if (iIntValue2 > value.intValue() || iIntValue2 == 0) {
                Intrinsics.checkNotNull(value);
                iIntValue2 = value.intValue();
            }
            if (iIntValue < value.intValue()) {
                Intrinsics.checkNotNull(value);
                iIntValue = value.intValue();
            }
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(snoreEnvNoise.getDataTimestamp());
            timeStampedData.setY(value.intValue());
            arrayList.add(timeStampedData);
        }
        hkj hkjVar = new hkj();
        hkjVar.h(startTime);
        hkjVar.g(endTime);
        hkjVar.d(arrayList);
        hkjVar.e(iIntValue);
        hkjVar.f(iIntValue2);
        return hkjVar;
    }

    public final hkj d(long startTime, long endTime) {
        ArrayList arrayList = new ArrayList();
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setY(-10.0f);
        timeStampedData.setTimestamp(startTime);
        arrayList.add(timeStampedData);
        hkj hkjVar = new hkj();
        hkjVar.h(startTime);
        hkjVar.g(endTime);
        hkjVar.d(arrayList);
        return hkjVar;
    }
}
