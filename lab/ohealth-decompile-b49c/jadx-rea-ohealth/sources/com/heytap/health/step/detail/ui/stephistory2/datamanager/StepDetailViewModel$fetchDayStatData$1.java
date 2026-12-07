package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.d8l;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$fetchDayStatData$1", f = "StepDetailViewModel.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStepDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$fetchDayStatData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,401:1\n1869#2,2:402\n*S KotlinDebug\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$fetchDayStatData$1\n*L\n187#1:402,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$fetchDayStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$fetchDayStatData$1(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailViewModel$fetchDayStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$fetchDayStatData$1(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objH;
        d8l d8lVar;
        ConcurrentHashMap value;
        StepStat stepStat;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d8l d8lVarW0 = this.this$0.w0();
            StepDetailSuspendRepo stepDetailSuspendRepoT0 = this.this$0.t0();
            LocalDate localDate = this.$startDate;
            LocalDate localDate2 = this.$endDate;
            this.L$0 = d8lVarW0;
            this.label = 1;
            objH = stepDetailSuspendRepoT0.h(localDate, localDate2, this);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
            d8lVar = d8lVarW0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d8lVar = (d8l) this.L$0;
            ResultKt.throwOnFailure(obj);
            objH = obj;
        }
        ConcurrentHashMap<LocalDate, StepStat> concurrentHashMapA = d8lVar.a((List) objH);
        f2b.c("StepDetailViewModel", "fetchDayStatData stat data has back:" + this.$startDate + "-" + this.$endDate);
        Set<Map.Entry<LocalDate, StepStat>> setEntrySet = concurrentHashMapA.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        StepDetailViewModel stepDetailViewModel = this.this$0;
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ConcurrentHashMap<LocalDate, StepStat> value2 = stepDetailViewModel.u0().getValue();
            StepStat stepStatB = (value2 == null || (stepStat = value2.get(entry.getKey())) == null) ? null : StepStat.b(stepStat, 0L, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0L, null, 0, 0, 0, 262143, null);
            if (stepStatB != null) {
                stepStatB.x(((StepStat) entry.getValue()).getMinStepFreq());
            }
            if (stepStatB != null) {
                stepStatB.w(((StepStat) entry.getValue()).getMaxStepFreq());
            }
            if (stepStatB != null) {
                stepStatB.A(((StepStat) entry.getValue()).getStepAverageHeartRate());
            }
            f2b.c("StepDetailViewModel", "fetchDayStatData " + entry.getKey() + Consistents.SPLIT_DOS + ((StepStat) entry.getValue()).getMinStepFreq() + Consistents.SPLIT_DOS + ((StepStat) entry.getValue()).getMaxStepFreq());
            if (stepStatB != null && (value = stepDetailViewModel.u0().getValue()) != null) {
            }
            if (Intrinsics.areEqual(entry.getKey(), stepDetailViewModel.j0().getValue())) {
                stepDetailViewModel.R();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailViewModel$fetchDayStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
