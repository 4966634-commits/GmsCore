package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.d8l;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$fetchStatData$1", f = "StepDetailViewModel.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStepDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$fetchStatData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,401:1\n1#2:402\n*E\n"})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$fetchStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$fetchStatData$1(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailViewModel$fetchStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$fetchStatData$1(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d8l d8lVar;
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
            Object objO = stepDetailSuspendRepoT0.o(localDate, localDate2, this);
            if (objO == coroutine_suspended) {
                return coroutine_suspended;
            }
            d8lVar = d8lVarW0;
            obj = objO;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d8lVar = (d8l) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        StepDetailViewModel stepDetailViewModel = this.this$0;
        List<StepStat> list = (List) obj;
        if (!list.isEmpty()) {
            List<StepStat> list2 = list;
            Iterator<T> it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Long lBoxLong = Boxing.boxLong(((StepStat) it.next()).getTimeStamp());
            while (it.hasNext()) {
                Long lBoxLong2 = Boxing.boxLong(((StepStat) it.next()).getTimeStamp());
                if (lBoxLong.compareTo(lBoxLong2) > 0) {
                    lBoxLong = lBoxLong2;
                }
            }
            stepDetailViewModel.S0(b.j(lBoxLong.longValue()));
            Iterator<T> it2 = list2.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Long lBoxLong3 = Boxing.boxLong(((StepStat) it2.next()).getTimeStamp());
            while (it2.hasNext()) {
                Long lBoxLong4 = Boxing.boxLong(((StepStat) it2.next()).getTimeStamp());
                if (lBoxLong3.compareTo(lBoxLong4) < 0) {
                    lBoxLong3 = lBoxLong4;
                }
            }
            stepDetailViewModel.statMaxDate = b.j(lBoxLong3.longValue());
            f2b.o("StepDetailViewModel", "fetchStatData update range:" + stepDetailViewModel.getStatMinDate() + "-" + stepDetailViewModel.statMaxDate);
        }
        ConcurrentHashMap<LocalDate, StepStat> concurrentHashMapA = d8lVar.a(list);
        f2b.c("StepDetailViewModel", "fetchStatData stat data has back:" + this.$startDate + "-" + this.$endDate);
        StepDetailViewModel stepDetailViewModel2 = this.this$0;
        stepDetailViewModel2.monthStat = stepDetailViewModel2.s0().m(concurrentHashMapA);
        if (!concurrentHashMapA.isEmpty()) {
            StepDetailViewModel stepDetailViewModel3 = this.this$0;
            Set<LocalDate> setKeySet = concurrentHashMapA.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it3 = setKeySet.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            LocalDate localDate3 = (LocalDate) it3.next();
            Intrinsics.checkNotNull(localDate3);
            while (it3.hasNext()) {
                LocalDate localDate4 = (LocalDate) it3.next();
                Intrinsics.checkNotNull(localDate4);
                if (localDate3.compareTo(localDate4) < 0) {
                    localDate3 = localDate4;
                }
            }
            stepDetailViewModel3.Q0(localDate3);
        }
        f2b.c("StepDetailViewModel", "fetchStatData maxValidDate:" + this.this$0.getMaxValidDate());
        this.this$0.u0().postValue(concurrentHashMapA);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailViewModel$fetchStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
