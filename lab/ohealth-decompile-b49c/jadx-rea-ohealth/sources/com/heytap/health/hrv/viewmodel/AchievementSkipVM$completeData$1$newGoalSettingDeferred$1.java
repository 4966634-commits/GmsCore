package com.heytap.health.hrv.viewmodel;

import com.heytap.health.hrv.model.AchievementRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$completeData$1$newGoalSettingDeferred$1", f = "AchievementSkipVM.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$completeData$1$newGoalSettingDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $ssoId;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$completeData$1$newGoalSettingDeferred$1(AchievementSkipVM achievementSkipVM, String str, Continuation<? super AchievementSkipVM$completeData$1$newGoalSettingDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementSkipVM;
        this.$ssoId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementSkipVM$completeData$1$newGoalSettingDeferred$1(this.this$0, this.$ssoId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        AchievementRepository achievementRepositoryX = this.this$0.x();
        String str = this.$ssoId;
        Intrinsics.checkNotNull(str);
        this.label = 1;
        Object objN = achievementRepositoryX.n(str, "NAP_NEWGOALSETTINGSELECTED", "1,3,4,7,8", this);
        return objN == coroutine_suspended ? coroutine_suspended : objN;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((AchievementSkipVM$completeData$1$newGoalSettingDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
