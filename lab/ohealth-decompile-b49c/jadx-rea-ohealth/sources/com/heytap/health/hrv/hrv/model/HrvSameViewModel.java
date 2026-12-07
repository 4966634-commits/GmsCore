package com.heytap.health.hrv.hrv.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.hrv.model.HrvSameViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.fk9;
import com.oplus.aiunit.vision.xk9;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/hrv/hrv/model/HrvSameViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "hrvStatList", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "healthFrgType", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "Lcom/oplus/aiunit/vision/xk9;", "o", "(JJLjava/util/List;Lcom/heytap/health/healthbase/util/HealthFrgType;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)Lcom/oplus/aiunit/vision/xk9;", "Lcom/oplus/aiunit/vision/fk9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/fk9;", "transform", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvSameViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gk9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvSameViewModel.r();
        }
    });

    public static final fk9 r() {
        return new fk9();
    }

    @NotNull
    public final xk9 o(long chartLowestVisibleTime, long chartHighestVisibleTime, @NotNull List<PhysicalMentalStat> hrvStatList, @NotNull HealthFrgType healthFrgType, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvStatList, "hrvStatList");
        Intrinsics.checkNotNullParameter(healthFrgType, "healthFrgType");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        return p().b(chartLowestVisibleTime, chartHighestVisibleTime, hrvStatList, healthFrgType, hrvDataType);
    }

    public final fk9 p() {
        return (fk9) this.transform.getValue();
    }
}
