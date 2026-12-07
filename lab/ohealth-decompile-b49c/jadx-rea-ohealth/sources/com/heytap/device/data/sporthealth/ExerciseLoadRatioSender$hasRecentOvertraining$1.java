package com.heytap.device.data.sporthealth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.ExerciseLoadRatioSender", f = "ExerciseLoadRatioSender.kt", i = {0, 0, 0, 0}, l = {151}, m = "hasRecentOvertraining", n = {"ssoid", "now", "recentStart", "recentEnd"}, s = {"L$0", "J$0", "J$1", "J$2"})
/* loaded from: classes8.dex */
public final class ExerciseLoadRatioSender$hasRecentOvertraining$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExerciseLoadRatioSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadRatioSender$hasRecentOvertraining$1(ExerciseLoadRatioSender exerciseLoadRatioSender, Continuation<? super ExerciseLoadRatioSender$hasRecentOvertraining$1> continuation) {
        super(continuation);
        this.this$0 = exerciseLoadRatioSender;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, 0L, this);
    }
}
