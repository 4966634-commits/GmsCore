package com.heytap.health.menstrual_period.viewmodel;

import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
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
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomViewModel$queryCurDaySymptom$1", f = "SymptomViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSymptomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomViewModel$queryCurDaySymptom$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomViewModel$queryCurDaySymptom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $curDate;
    int label;
    final /* synthetic */ SymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomViewModel$queryCurDaySymptom$1(SymptomViewModel symptomViewModel, LocalDate localDate, Continuation<? super SymptomViewModel$queryCurDaySymptom$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomViewModel;
        this.$curDate = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomViewModel$queryCurDaySymptom$1(this.this$0, this.$curDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SymptomViewModel$queryCurDaySymptom$1 symptomViewModel$queryCurDaySymptom$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepositoryK = this.this$0.K();
            LocalDate localDate = this.$curDate;
            Intrinsics.checkNotNull(localDate);
            long jV = y45.v(localDate);
            LocalDate localDate2 = this.$curDate;
            Intrinsics.checkNotNull(localDate2);
            long jI = y45.i(localDate2);
            this.label = 1;
            symptomViewModel$queryCurDaySymptom$1 = this;
            obj = symptomRepositoryK.h(jV, jI, symptomViewModel$queryCurDaySymptom$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            symptomViewModel$queryCurDaySymptom$1 = this;
        }
        List<SymptomWithTime> list = (List) obj;
        f2b.o("SymptomViewModel", "queryCurDaySymptom change state:" + list);
        symptomViewModel$queryCurDaySymptom$1.this$0.H().setValue(list);
        Map<LocalDate, List<SymptomWithTime>> value = symptomViewModel$queryCurDaySymptom$1.this$0.E().getValue();
        if (value != null) {
            LocalDate localDate3 = symptomViewModel$queryCurDaySymptom$1.$curDate;
            Intrinsics.checkNotNull(localDate3);
            value.put(localDate3, list);
        }
        if (value != null) {
            symptomViewModel$queryCurDaySymptom$1.this$0.E().postValue(value);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomViewModel$queryCurDaySymptom$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
