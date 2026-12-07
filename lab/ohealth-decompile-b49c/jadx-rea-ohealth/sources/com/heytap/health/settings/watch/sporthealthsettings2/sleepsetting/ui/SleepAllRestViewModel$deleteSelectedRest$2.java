package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.SleepHabit;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/t3j;", "<anonymous>", "()Lcom/oplus/aiunit/vision/t3j;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAllRestViewModel$deleteSelectedRest$2", f = "SleepAllRestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SleepAllRestViewModel$deleteSelectedRest$2 extends SuspendLambda implements Function1<Continuation<? super SleepHabit>, Object> {
    int label;
    final /* synthetic */ SleepAllRestViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAllRestViewModel$deleteSelectedRest$2(SleepAllRestViewModel sleepAllRestViewModel, Continuation<? super SleepAllRestViewModel$deleteSelectedRest$2> continuation) {
        super(1, continuation);
        this.this$0 = sleepAllRestViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SleepAllRestViewModel$deleteSelectedRest$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o(this.this$0.getTAG(), "deleteSelectedRest -> success ");
        try {
            return SleepHabit.b(this.this$0.T0(), this.this$0.X().getEditMode(), null, 2, null);
        } catch (Exception e) {
            this.this$0.M(R$drawable.settings_empty_rest_icon, R$string.device_settings_empty_rest_tips);
            throw e;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super SleepHabit> continuation) {
        return ((SleepAllRestViewModel$deleteSelectedRest$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
