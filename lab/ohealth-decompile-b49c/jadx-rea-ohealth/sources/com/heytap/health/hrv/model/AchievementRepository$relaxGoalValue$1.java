package com.heytap.health.hrv.model;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository", f = "AchievementRepository.kt", i = {0, 0, 0}, l = {377}, m = "relaxGoalValue", n = {"ssoid", "key", "value"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class AchievementRepository$relaxGoalValue$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$relaxGoalValue$1(AchievementRepository achievementRepository, Continuation<? super AchievementRepository$relaxGoalValue$1> continuation) {
        super(continuation);
        this.this$0 = achievementRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s(null, null, this);
    }
}
