package com.heytap.sports.record.load;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.ExerciseLoadRepository", f = "ExerciseLoadRepository.kt", i = {0, 0, 0, 0}, l = {59}, m = "queryExerciseLoads", n = {"optionV2", "startTime", "endTime", DataCollection.COUNT}, s = {"L$0", "J$0", "J$1", "I$0"})
/* loaded from: classes7.dex */
public final class ExerciseLoadRepository$queryExerciseLoads$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExerciseLoadRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadRepository$queryExerciseLoads$1(ExerciseLoadRepository exerciseLoadRepository, Continuation<? super ExerciseLoadRepository$queryExerciseLoads$1> continuation) {
        super(continuation);
        this.this$0 = exerciseLoadRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(0L, 0L, 0, this);
    }
}
