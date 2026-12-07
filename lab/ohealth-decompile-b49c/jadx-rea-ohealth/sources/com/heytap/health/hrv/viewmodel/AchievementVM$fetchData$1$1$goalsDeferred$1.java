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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/hrv/model/AchievementRepository$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/hrv/model/AchievementRepository$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementVM$fetchData$1$1$goalsDeferred$1", f = "AchievementVM.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementVM$fetchData$1$1$goalsDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AchievementRepository.AchievementGoals>, Object> {
    int label;
    final /* synthetic */ AchievementVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementVM$fetchData$1$1$goalsDeferred$1(AchievementVM achievementVM, Continuation<? super AchievementVM$fetchData$1$1$goalsDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementVM$fetchData$1$1$goalsDeferred$1(this.this$0, continuation);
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
        AchievementRepository achievementRepository = this.this$0.mRepo;
        String str = this.this$0.mSsoid;
        Intrinsics.checkNotNullExpressionValue(str, "access$getMSsoid$p(...)");
        this.label = 1;
        Object objQ = achievementRepository.q(str, this);
        return objQ == coroutine_suspended ? coroutine_suspended : objQ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AchievementRepository.AchievementGoals> continuation) {
        return ((AchievementVM$fetchData$1$1$goalsDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
