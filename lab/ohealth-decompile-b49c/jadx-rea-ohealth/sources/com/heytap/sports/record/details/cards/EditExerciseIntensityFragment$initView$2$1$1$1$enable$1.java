package com.heytap.sports.record.details.cards;

import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.EditExerciseIntensityFragment$initView$2$1$1$1$enable$1", f = "ExerciseIntensityCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EditExerciseIntensityFragment$initView$2$1$1$1$enable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ EditExerciseIntensityFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditExerciseIntensityFragment$initView$2$1$1$1$enable$1(EditExerciseIntensityFragment editExerciseIntensityFragment, Continuation<? super EditExerciseIntensityFragment$initView$2$1$1$1$enable$1> continuation) {
        super(2, continuation);
        this.this$0 = editExerciseIntensityFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditExerciseIntensityFragment$initView$2$1$1$1$enable$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ExerciseIntensity value = this.this$0.getViewModel().N().getValue();
        return Boxing.boxBoolean(ExerciseIntensityCardKt.Z(value != null ? value.getDataClient() : null));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((EditExerciseIntensityFragment$initView$2$1$1$1$enable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
