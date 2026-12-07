package com.heytap.health.hrv.ui.achievement;

import com.airbnb.lottie.compose.LottieAnimationState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchievementMedalActivityKt$MedalAni$2$1", f = "AchievementMedalActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementMedalActivityKt$MedalAni$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $currentAnimation;
    final /* synthetic */ LottieAnimationState $progress$delegate;
    final /* synthetic */ Function1<Integer, Unit> $setCurrentAnimation;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AchievementMedalActivityKt$MedalAni$2$1(int i, Function1<? super Integer, Unit> function1, LottieAnimationState lottieAnimationState, Continuation<? super AchievementMedalActivityKt$MedalAni$2$1> continuation) {
        super(2, continuation);
        this.$currentAnimation = i;
        this.$setCurrentAnimation = function1;
        this.$progress$delegate = lottieAnimationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementMedalActivityKt$MedalAni$2$1(this.$currentAnimation, this.$setCurrentAnimation, this.$progress$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$currentAnimation == 0 && AchievementMedalActivityKt.k(this.$progress$delegate) == 1.0f) {
            this.$setCurrentAnimation.invoke(Boxing.boxInt(1));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementMedalActivityKt$MedalAni$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
