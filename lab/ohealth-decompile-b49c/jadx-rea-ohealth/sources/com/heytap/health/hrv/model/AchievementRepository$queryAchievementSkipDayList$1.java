package com.heytap.health.hrv.model;

import com.heytap.accessory.constant.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.AchievementRepository", f = "AchievementRepository.kt", i = {0, 0, 0}, l = {454}, m = "queryAchievementSkipDayList", n = {Constants.EXTRA_PARAMS, "startDate", "endDate"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class AchievementRepository$queryAchievementSkipDayList$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AchievementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementRepository$queryAchievementSkipDayList$1(AchievementRepository achievementRepository, Continuation<? super AchievementRepository$queryAchievementSkipDayList$1> continuation) {
        super(continuation);
        this.this$0 = achievementRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(0, 0, this);
    }
}
