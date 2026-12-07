package com.heytap.sports.home;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel", f = "SportsHomeViewModel.kt", i = {0}, l = {617}, m = "showExerciseLoadDebugData", n = {"debugState"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$showExerciseLoadDebugData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$showExerciseLoadDebugData$1(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$showExerciseLoadDebugData$1> continuation) {
        super(continuation);
        this.this$0 = sportsHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Q0(this);
    }
}
