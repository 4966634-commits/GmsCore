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
@DebugMetadata(c = "com.heytap.health.step.service.StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1", f = "StepDetailServiceImpl.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ Ref.ObjectRef<List<SportDataStat>> $beforeStatListDb;
    final /* synthetic */ StepDetailSuspendRepo $repository;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1(Ref.ObjectRef<List<SportDataStat>> objectRef, StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1> continuation) {
        super(2, continuation);
        this.$beforeStatListDb = objectRef;
        this.$repository = stepDetailSuspendRepo;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1(this.$beforeStatListDb, this.$repository, this.$beforeStartDate, this.$beforeEndDate, continuation);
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
            Ref.ObjectRef<List<SportDataStat>> objectRef2 = this.$beforeStatListDb;
            StepDetailSuspendRepo stepDetailSuspendRepo = this.$repository;
            LocalDate localDate = this.$beforeStartDate;
            LocalDate localDate2 = this.$beforeEndDate;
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
        return ((StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
