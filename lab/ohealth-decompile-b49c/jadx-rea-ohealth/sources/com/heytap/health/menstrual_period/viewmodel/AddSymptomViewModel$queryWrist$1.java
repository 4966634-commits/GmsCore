package com.heytap.health.menstrual_period.viewmodel;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.AddSymptomViewModel$queryWrist$1", f = "AddSymptomViewModel.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AddSymptomViewModel$queryWrist$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $date;
    int label;
    final /* synthetic */ AddSymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddSymptomViewModel$queryWrist$1(AddSymptomViewModel addSymptomViewModel, LocalDate localDate, Continuation<? super AddSymptomViewModel$queryWrist$1> continuation) {
        super(2, continuation);
        this.this$0 = addSymptomViewModel;
        this.$date = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddSymptomViewModel$queryWrist$1(this.this$0, this.$date, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AddSymptomViewModel$queryWrist$1 addSymptomViewModel$queryWrist$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepositoryZ = this.this$0.z();
            long jV = y45.v(this.$date);
            long jI = y45.i(this.$date);
            this.label = 1;
            addSymptomViewModel$queryWrist$1 = this;
            obj = symptomRepositoryZ.j(jV, jI, addSymptomViewModel$queryWrist$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            addSymptomViewModel$queryWrist$1 = this;
        }
        Float f = (Float) obj;
        f2b.o("SymptomDetailViewModel", "queryWrist:" + f);
        addSymptomViewModel$queryWrist$1.this$0.E().setValue(f);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddSymptomViewModel$queryWrist$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
