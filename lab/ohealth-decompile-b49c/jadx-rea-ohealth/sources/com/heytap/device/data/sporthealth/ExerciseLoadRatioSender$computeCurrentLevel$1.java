package com.heytap.device.data.sporthealth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.ExerciseLoadRatioSender", f = "ExerciseLoadRatioSender.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {119, 132}, m = "computeCurrentLevel", n = {"ssoid", "todayStart", "todayEnd", "ssoid", "todayLoad", "current", "todayStart", "todayEnd", "acwr"}, s = {"L$0", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "D$0"})
/* loaded from: classes8.dex */
public final class ExerciseLoadRatioSender$computeCurrentLevel$1 extends ContinuationImpl {
    double D$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExerciseLoadRatioSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadRatioSender$computeCurrentLevel$1(ExerciseLoadRatioSender exerciseLoadRatioSender, Continuation<? super ExerciseLoadRatioSender$computeCurrentLevel$1> continuation) {
        super(continuation);
        this.this$0 = exerciseLoadRatioSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(0L, this);
    }
}
