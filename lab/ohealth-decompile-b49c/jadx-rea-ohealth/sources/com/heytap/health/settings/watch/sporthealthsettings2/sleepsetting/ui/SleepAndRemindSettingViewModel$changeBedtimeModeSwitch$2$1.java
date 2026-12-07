package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1", f = "SleepAndRemindViewModel.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ CancellableContinuation<Boolean> $it;
    Object L$0;
    int label;
    final /* synthetic */ SleepAndRemindSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1(CancellableContinuation<? super Boolean> cancellableContinuation, SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, boolean z, Continuation<? super SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1> continuation) {
        super(2, continuation);
        this.$it = cancellableContinuation;
        this.this$0 = sleepAndRemindSettingViewModel;
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1(this.$it, this.this$0, this.$enable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Continuation continuation;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CancellableContinuation<Boolean> cancellableContinuation = this.$it;
            Result.Companion companion = Result.INSTANCE;
            BedtimeModeHelper bedtimeModeHelper = this.this$0.bedtimeModeHelper;
            boolean z = this.$enable;
            this.L$0 = cancellableContinuation;
            this.label = 1;
            Object objB = bedtimeModeHelper.b(212, z, this);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objB;
            continuation = cancellableContinuation;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            continuation = (Continuation) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        continuation.resumeWith(Result.m4889constructorimpl(obj));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepAndRemindSettingViewModel$changeBedtimeModeSwitch$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
