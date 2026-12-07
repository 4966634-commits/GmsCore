package com.heytap.sports.record.details.cards;

import androidx.compose.runtime.MutableState;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCardKt$EditorDialogContent$1$1", f = "ExerciseIntensityCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCardKt$EditorDialogContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $data$delegate;
    final /* synthetic */ int $oldData;
    final /* synthetic */ boolean $oldShowAdd;
    final /* synthetic */ MutableState<Boolean> $showAdd$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseIntensityCardKt$EditorDialogContent$1$1(boolean z, int i, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, Continuation<? super ExerciseIntensityCardKt$EditorDialogContent$1$1> continuation) {
        super(2, continuation);
        this.$oldShowAdd = z;
        this.$oldData = i;
        this.$showAdd$delegate = mutableState;
        this.$data$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseIntensityCardKt$EditorDialogContent$1$1(this.$oldShowAdd, this.$oldData, this.$showAdd$delegate, this.$data$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ExerciseIntensityCardKt.G(this.$showAdd$delegate, this.$oldShowAdd);
        ExerciseIntensityCardKt.I(this.$data$delegate, this.$oldData);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseIntensityCardKt$EditorDialogContent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
