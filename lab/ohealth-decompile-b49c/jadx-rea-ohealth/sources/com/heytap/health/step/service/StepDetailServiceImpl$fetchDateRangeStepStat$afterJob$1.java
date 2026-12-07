package com.heytap.health.step.service;

import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.service.StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1", f = "StepDetailServiceImpl.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<SportDataStat>> $afterStatListDb;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ StepDetailSuspendRepo $repository;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1(Ref.ObjectRef<List<SportDataStat>> objectRef, StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1> continuation) {
        super(2, continuation);
        this.$afterStatListDb = objectRef;
        this.$repository = stepDetailSuspendRepo;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1(this.$afterStatListDb, this.$repository, this.$startDate, this.$endDate, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef<List<SportDataStat>> objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<List<SportDataStat>> objectRef2 = this.$afterStatListDb;
            StepDetailSuspendRepo stepDetailSuspendRepo = this.$repository;
            LocalDate localDate = this.$startDate;
            LocalDate localDate2 = this.$endDate;
            this.L$0 = objectRef2;
            this.label = 1;
            Object objM = StepDetailSuspendRepo.m(stepDetailSuspendRepo, localDate, localDate2, 0, this, 4, null);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objM;
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            t = obj;
        }
        objectRef.element = t;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
