package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.GoalSettingViewModel$saveMeditationBreathGoal$2", f = "GoalSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class GoalSettingViewModel$saveMeditationBreathGoal$2 extends SuspendLambda implements Function1<Continuation<? super DeviceSettings>, Object> {
    int label;
    final /* synthetic */ GoalSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoalSettingViewModel$saveMeditationBreathGoal$2(GoalSettingViewModel goalSettingViewModel, Continuation<? super GoalSettingViewModel$saveMeditationBreathGoal$2> continuation) {
        super(1, continuation);
        this.this$0 = goalSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new GoalSettingViewModel$saveMeditationBreathGoal$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.p0().v();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super DeviceSettings> continuation) {
        return ((GoalSettingViewModel$saveMeditationBreathGoal$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
