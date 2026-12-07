package com.heytap.health.sport;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sport.SportChartDataUtils", f = "SportChartDataUtils.kt", i = {0, 0, 0, 0, 0}, l = {157}, m = "getDilutionData4ChartV2", n = {"data", Constants.EXTRA_PARAMS, "callback", "typeList", "sportStartTime"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes11.dex */
public final class SportChartDataUtils$getDilutionData4ChartV2$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportChartDataUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataUtils$getDilutionData4ChartV2$1(SportChartDataUtils sportChartDataUtils, Continuation<? super SportChartDataUtils$getDilutionData4ChartV2$1> continuation) {
        super(continuation);
        this.this$0 = sportChartDataUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j(null, 0L, null, null, this);
    }
}
