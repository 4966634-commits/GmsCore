package com.heytap.sports.record.load;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.ExerciseLoadViewModel", f = "ExerciseLoadViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {117, 130, 137}, m = "loadExerciseLoads", n = {"dataInD14D8List", "dataInD7D1List", "list", "startTime", "endTime", "newEndTime", "isThisWeek", "firstDayInThisWeek", "nearestDays", "dayMillis", "startTimeDay7", "firstDayInNearestDay7", "dataInD14D8List", "dataInD7D1List", "list", "startTime", "endTime", "newEndTime", "isThisWeek", "dataInD14D8List", "dataInD7D1List", "list", "startTime", "endTime", "newEndTime", "isThisWeek"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "I$0", "I$1", "I$2", "J$3", "J$4", "I$3", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "I$0", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "I$0"})
/* loaded from: classes7.dex */
public final class ExerciseLoadViewModel$loadExerciseLoads$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExerciseLoadViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadViewModel$loadExerciseLoads$1(ExerciseLoadViewModel exerciseLoadViewModel, Continuation<? super ExerciseLoadViewModel$loadExerciseLoads$1> continuation) {
        super(continuation);
        this.this$0 = exerciseLoadViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.O(0L, 0L, this);
    }
}
