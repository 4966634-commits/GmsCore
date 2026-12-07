package com.heytap.sports.record.load;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.ExerciseLoadViewModel", f = "ExerciseLoadViewModel.kt", i = {}, l = {225}, m = "queryFirstExerciseLoad", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseLoadViewModel$queryFirstExerciseLoad$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExerciseLoadViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadViewModel$queryFirstExerciseLoad$1(ExerciseLoadViewModel exerciseLoadViewModel, Continuation<? super ExerciseLoadViewModel$queryFirstExerciseLoad$1> continuation) {
        super(continuation);
        this.this$0 = exerciseLoadViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S(this);
    }
}
