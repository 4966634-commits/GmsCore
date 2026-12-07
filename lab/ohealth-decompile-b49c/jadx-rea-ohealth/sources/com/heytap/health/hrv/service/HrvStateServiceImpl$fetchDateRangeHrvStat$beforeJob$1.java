package com.heytap.health.hrv.service;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.z45;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.service.HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1", f = "HrvStateServiceImpl.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ Ref.ObjectRef<List<PhysicalMentalStat>> $beforeStatListDb;
    final /* synthetic */ int $groupUnitType;
    final /* synthetic */ StressDetailRepository $repository;
    final /* synthetic */ String $ssoid;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1(Ref.ObjectRef<List<PhysicalMentalStat>> objectRef, StressDetailRepository stressDetailRepository, String str, LocalDate localDate, LocalDate localDate2, int i, Continuation<? super HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1> continuation) {
        super(2, continuation);
        this.$beforeStatListDb = objectRef;
        this.$repository = stressDetailRepository;
        this.$ssoid = str;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$groupUnitType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1(this.$beforeStatListDb, this.$repository, this.$ssoid, this.$beforeStartDate, this.$beforeEndDate, this.$groupUnitType, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef<List<PhysicalMentalStat>> objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<List<PhysicalMentalStat>> objectRef2 = this.$beforeStatListDb;
            StressDetailRepository stressDetailRepository = this.$repository;
            String str = this.$ssoid;
            Intrinsics.checkNotNull(str);
            long jX = z45.x(this.$beforeStartDate);
            long jX2 = z45.x(this.$beforeEndDate);
            int i2 = this.$groupUnitType;
            this.L$0 = objectRef2;
            this.label = 1;
            Object objD = stressDetailRepository.d(str, jX, jX2, i2, this);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objD;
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
        return ((HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
