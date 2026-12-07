package com.heytap.health.menstrual_period.viewmodel;

import com.google.gson.JsonSyntaxException;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.MarkSymptomViewModel$queryFollowedSymptom$1", f = "MarkSymptomViewModel.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class MarkSymptomViewModel$queryFollowedSymptom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MarkSymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkSymptomViewModel$queryFollowedSymptom$1(MarkSymptomViewModel markSymptomViewModel, Continuation<? super MarkSymptomViewModel$queryFollowedSymptom$1> continuation) {
        super(2, continuation);
        this.this$0 = markSymptomViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarkSymptomViewModel$queryFollowedSymptom$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JsonSyntaxException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CycleNetRepository cycleNetRepositoryX = this.this$0.x();
            this.label = 1;
            obj = cycleNetRepositoryX.m(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CycleNetRepository.MarkSymptoms markSymptoms = (CycleNetRepository.MarkSymptoms) obj;
        if (markSymptoms == null || markSymptoms.getFollowSymptoms() == null) {
            f2b.g("MarkSymptomViewModel", "queryFollowedSymptom followed symptom null");
            this.this$0.z().postValue(this.this$0.x().i());
            return Unit.INSTANCE;
        }
        f2b.o("MarkSymptomViewModel", "queryFollowedSymptom:" + markSymptoms);
        MarkSymptomViewModel markSymptomViewModel = this.this$0;
        if (!markSymptomViewModel.t(markSymptoms, markSymptomViewModel.z().getValue())) {
            f2b.o("MarkSymptomViewModel", "content not equal:" + this.this$0.z().getValue());
            this.this$0.B(markSymptoms);
            this.this$0.oriSymptom = markSymptoms;
            this.this$0.z().postValue(markSymptoms);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MarkSymptomViewModel$queryFollowedSymptom$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
