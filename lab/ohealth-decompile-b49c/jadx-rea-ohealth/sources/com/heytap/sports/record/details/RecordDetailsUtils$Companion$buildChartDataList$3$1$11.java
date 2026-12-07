package com.heytap.sports.record.details;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.core.widget.charts.data.RecordCombinedData;
import com.heytap.sports.record.details.RecordDetailsUtils;
import com.oplus.aiunit.vision.SportChartOriginData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsUtils$Companion$buildChartDataList$3$1$11", f = "RecordDetailsUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecordDetailsUtils$Companion$buildChartDataList$3$1$11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecordCombinedData>, Object> {
    final /* synthetic */ String $chartType;
    final /* synthetic */ Ref.ObjectRef<Function1<Float, Float>> $checkValue;
    final /* synthetic */ Ref.ObjectRef<String> $jhKey;
    final /* synthetic */ Map<String, List<SportChartOriginData>> $map;
    final /* synthetic */ OneTimeSport $oneTimeSport;
    final /* synthetic */ Ref.BooleanRef $useZeroValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecordDetailsUtils$Companion$buildChartDataList$3$1$11(Ref.ObjectRef<String> objectRef, OneTimeSport oneTimeSport, Ref.BooleanRef booleanRef, String str, Map<String, ? extends List<SportChartOriginData>> map, Ref.ObjectRef<Function1<Float, Float>> objectRef2, Continuation<? super RecordDetailsUtils$Companion$buildChartDataList$3$1$11> continuation) {
        super(2, continuation);
        this.$jhKey = objectRef;
        this.$oneTimeSport = oneTimeSport;
        this.$useZeroValue = booleanRef;
        this.$chartType = str;
        this.$map = map;
        this.$checkValue = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordDetailsUtils$Companion$buildChartDataList$3$1$11(this.$jhKey, this.$oneTimeSport, this.$useZeroValue, this.$chartType, this.$map, this.$checkValue, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecordDetailsUtils.Companion companion = RecordDetailsUtils.INSTANCE;
        String str = this.$jhKey.element;
        long startTimestamp = this.$oneTimeSport.getStartTimestamp();
        boolean z = this.$useZeroValue.element;
        String str2 = this.$chartType;
        List<SportChartOriginData> listEmptyList = this.$map.get(this.$jhKey.element);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return companion.m(str, startTimestamp, z, str2, listEmptyList, this.$checkValue.element);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RecordCombinedData> continuation) {
        return ((RecordDetailsUtils$Companion$buildChartDataList$3$1$11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
