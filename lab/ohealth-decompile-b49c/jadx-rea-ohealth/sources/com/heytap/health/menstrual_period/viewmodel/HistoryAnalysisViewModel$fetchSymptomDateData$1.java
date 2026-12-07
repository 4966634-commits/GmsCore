package com.heytap.health.menstrual_period.viewmodel;

import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel$fetchSymptomDateData$1", f = "HistoryAnalysisViewModel.kt", i = {0}, l = {166}, m = "invokeSuspend", n = {"allSymptom"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nHistoryAnalysisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchSymptomDateData$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,250:1\n536#2:251\n521#2,6:252\n*S KotlinDebug\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchSymptomDateData$1\n*L\n169#1:251\n169#1:252,6\n*E\n"})
/* loaded from: classes10.dex */
final class HistoryAnalysisViewModel$fetchSymptomDateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    Object L$0;
    int label;
    final /* synthetic */ HistoryAnalysisViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryAnalysisViewModel$fetchSymptomDateData$1(HistoryAnalysisViewModel historyAnalysisViewModel, long j, long j2, Continuation<? super HistoryAnalysisViewModel$fetchSymptomDateData$1> continuation) {
        super(2, continuation);
        this.this$0 = historyAnalysisViewModel;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryAnalysisViewModel$fetchSymptomDateData$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            map = (Map) this.this$0.allSymptomLiveData.getValue();
            if (map == null || map.isEmpty()) {
                HistoryAnalysisViewModel historyAnalysisViewModel = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.label = 1;
                obj = historyAnalysisViewModel.R(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            long j = this.$startTime;
            long j2 = this.$endTime;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (y45.n((LocalDate) entry.getKey(), y45.A(j, null, 1, null), y45.A(j2, null, 1, null))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            this.this$0._symptomDateList.postValue(linkedHashMap);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        map = (Map) obj;
        long j3 = this.$startTime;
        long j22 = this.$endTime;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (r11.hasNext()) {
        }
        this.this$0._symptomDateList.postValue(linkedHashMap2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HistoryAnalysisViewModel$fetchSymptomDateData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
