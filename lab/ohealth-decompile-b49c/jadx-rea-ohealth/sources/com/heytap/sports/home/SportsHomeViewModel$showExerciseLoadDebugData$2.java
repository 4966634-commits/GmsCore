package com.heytap.sports.home;

import com.heytap.sports.home.compose.SportsHomeExerciseLoad;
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
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$showExerciseLoadDebugData$2", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$showExerciseLoadDebugData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SportsHomeExerciseLoad $debugState;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$showExerciseLoadDebugData$2(SportsHomeViewModel sportsHomeViewModel, SportsHomeExerciseLoad sportsHomeExerciseLoad, Continuation<? super SportsHomeViewModel$showExerciseLoadDebugData$2> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
        this.$debugState = sportsHomeExerciseLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$showExerciseLoadDebugData$2(this.this$0, this.$debugState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.F().setValue(this.$debugState);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$showExerciseLoadDebugData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
