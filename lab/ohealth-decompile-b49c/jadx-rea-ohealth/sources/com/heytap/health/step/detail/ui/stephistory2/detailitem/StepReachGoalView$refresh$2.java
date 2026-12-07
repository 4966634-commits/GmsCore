package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.adl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.zcl;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$refresh$2", f = "StepReachGoalView.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, 252, 260}, m = "invokeSuspend", n = {"$this$withContext", "beforeStepStatList", "afterStepStatList", "$this$withContext", "beforeStepStatList", "afterStepStatList", "chartReady", "$this$withContext", "beforeStepStatList", "afterStepStatList", "chartReady"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes11.dex */
public final class StepReachGoalView$refresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$refresh$2(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, List<StepStat> list, LocalDate localDate3, LocalDate localDate4, List<StepStat> list2, Continuation<? super StepReachGoalView$refresh$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$beforeStatList = list;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
        this.$afterStatList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StepReachGoalView$refresh$2 stepReachGoalView$refresh$2 = new StepReachGoalView$refresh$2(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList, this.$startDate, this.$endDate, this.$afterStatList, continuation);
        stepReachGoalView$refresh$2.L$0 = obj;
        return stepReachGoalView$refresh$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01c6, code lost:
    
        if (r3.P(r4, r5, r3, r4, r12, r13, r20) != r9) goto L31;
     */
    /* JADX WARN: Type inference failed for: r5v17, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v20, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        boolean z;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailReachGoalView", "refresh:" + coroutineScope);
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
            if (this.this$0.getMode() == BaseItemView.CARD_MODE.YEAR) {
                objectRef5.element = this.this$0.dataHandler.l(this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList);
                StepItemDataHandler stepItemDataHandler = this.this$0.dataHandler;
                LocalDate localDate = this.$startDate;
                LocalDate localDate2 = this.$endDate;
                LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
                Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
                objectRef6.element = stepItemDataHandler.l(localDate, (LocalDate) RangesKt.coerceAtMost(localDate2, localDateWith), this.$afterStatList);
            } else {
                objectRef5.element = this.this$0.dataHandler.k(this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList);
                objectRef6.element = this.this$0.dataHandler.k(this.$startDate, this.$endDate, this.$afterStatList);
            }
            zcl.c("StepDetailReachGoalView", "refresh beforeStartDate:" + this.$beforeStartDate + ",beforeEndDate:" + this.$beforeEndDate + ",startDate:" + this.$startDate + ",endDate:" + this.$endDate);
            adl.Companion companion = adl.INSTANCE;
            adl.Companion.c(companion, "StepDetailReachGoalView", "refresh beforeStatList:", this.$beforeStatList, 0, 8, null);
            adl.Companion.c(companion, "StepDetailReachGoalView", "refresh afterStatList:", this.$afterStatList, 0, 8, null);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            StepReachGoalView$refresh$2$chartReady$1 stepReachGoalView$refresh$2$chartReady$1 = new StepReachGoalView$refresh$2$chartReady$1(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, objectRef5, objectRef6, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = objectRef5;
            this.L$2 = objectRef6;
            this.label = 1;
            objWithContext = BuildersKt.withContext(main, stepReachGoalView$refresh$2$chartReady$1, this);
            if (objWithContext != coroutine_suspended) {
                objectRef = objectRef5;
                objectRef2 = objectRef6;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$2;
            Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$1;
            ResultKt.throwOnFailure(obj);
            objectRef2 = objectRef7;
            objectRef = objectRef8;
            objWithContext = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            z = this.Z$0;
            objectRef3 = (Ref.ObjectRef) this.L$2;
            objectRef4 = (Ref.ObjectRef) this.L$1;
            ResultKt.throwOnFailure(obj);
            StepReachGoalView stepReachGoalView = this.this$0;
            LocalDate localDate3 = this.$beforeStartDate;
            LocalDate localDate4 = this.$beforeEndDate;
            LocalDate localDate5 = this.$startDate;
            LocalDate localDate6 = this.$endDate;
            List list = (List) objectRef4.element;
            List list2 = (List) objectRef3.element;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef4);
            this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef3);
            this.Z$0 = z;
            this.label = 3;
        }
        boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
        if (!zBooleanValue) {
            return Unit.INSTANCE;
        }
        StepReachGoalView stepReachGoalView2 = this.this$0;
        LocalDate localDate7 = this.$beforeStartDate;
        LocalDate localDate8 = this.$beforeEndDate;
        LocalDate localDate9 = this.$startDate;
        LocalDate localDate10 = this.$endDate;
        List list3 = (List) objectRef.element;
        List list4 = (List) objectRef2.element;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = objectRef;
        this.L$2 = objectRef2;
        this.Z$0 = zBooleanValue;
        this.label = 2;
        if (stepReachGoalView2.R(localDate7, localDate8, localDate9, localDate10, list3, list4, this) != coroutine_suspended) {
            objectRef3 = objectRef2;
            objectRef4 = objectRef;
            z = zBooleanValue;
            StepReachGoalView stepReachGoalView3 = this.this$0;
            LocalDate localDate32 = this.$beforeStartDate;
            LocalDate localDate42 = this.$beforeEndDate;
            LocalDate localDate52 = this.$startDate;
            LocalDate localDate62 = this.$endDate;
            List list5 = (List) objectRef4.element;
            List list22 = (List) objectRef3.element;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objectRef4);
            this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef3);
            this.Z$0 = z;
            this.label = 3;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepReachGoalView$refresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
