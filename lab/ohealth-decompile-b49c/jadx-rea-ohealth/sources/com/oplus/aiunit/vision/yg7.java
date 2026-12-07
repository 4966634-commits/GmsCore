package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.metric.MetricData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\b*\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/databaseengine/model/metric/MetricData;", "Lcom/heytap/databaseengine/model/MetadataUnit;", "d", "(Lcom/heytap/databaseengine/model/metric/MetricData;)Lcom/heytap/databaseengine/model/MetadataUnit;", "Lcom/oplus/aiunit/vision/ji7;", "e", "(Lcom/heytap/databaseengine/model/MetadataUnit;)Lcom/oplus/aiunit/vision/ji7;", "", "", "c", "(Ljava/util/List;)Ljava/lang/Integer;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxRepository.kt\ncom/heytap/sports/fatmax/FatMaxRepositoryKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,304:1\n1563#2:305\n1634#2,3:306\n*S KotlinDebug\n*F\n+ 1 FatMaxRepository.kt\ncom/heytap/sports/fatmax/FatMaxRepositoryKt\n*L\n302#1:305\n302#1:306,3\n*E\n"})
/* loaded from: classes7.dex */
public final class yg7 {
    public static final Integer c(List<FatMaxTrendPoint> list) {
        if (list.isEmpty()) {
            return null;
        }
        List<FatMaxTrendPoint> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((FatMaxTrendPoint) it.next()).getHr()));
        }
        return Integer.valueOf(MathKt.roundToInt(CollectionsKt.averageOfInt(arrayList)));
    }

    public static final MetadataUnit d(MetricData metricData) {
        return new MetadataUnit(null, metricData.getSsoid(), metricData.getTimestamp(), metricData.getTimestamp(), metricData.getDataClient(), null, 0, metricData.getType(), metricData.getValue(), null, 0, null, 3681, null);
    }

    @NotNull
    public static final FatMaxTrendPoint e(@NotNull MetadataUnit metadataUnit) {
        Intrinsics.checkNotNullParameter(metadataUnit, "<this>");
        return new FatMaxTrendPoint(metadataUnit.getStartTimestamp(), MathKt.roundToInt(metadataUnit.getValue()), z45.t(metadataUnit.getStartTimestamp()));
    }
}
