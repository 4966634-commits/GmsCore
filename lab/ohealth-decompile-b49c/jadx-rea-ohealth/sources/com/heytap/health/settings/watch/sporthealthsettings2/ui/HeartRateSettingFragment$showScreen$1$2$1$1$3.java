package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.HeartRateSettingBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", TypedValues.TransitionType.S_TO, ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.HeartRateSettingFragment$showScreen$1$2$1$1$3", f = "HeartRateSettingUI.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {TypedValues.TransitionType.S_TO}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class HeartRateSettingFragment$showScreen$1$2$1$1$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    final /* synthetic */ HeartRateSettingBean $it;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ HeartRateSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSettingFragment$showScreen$1$2$1$1$3(HeartRateSettingFragment heartRateSettingFragment, HeartRateSettingBean heartRateSettingBean, Continuation<? super HeartRateSettingFragment$showScreen$1$2$1$1$3> continuation) {
        super(2, continuation);
        this.this$0 = heartRateSettingFragment;
        this.$it = heartRateSettingBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartRateSettingFragment$showScreen$1$2$1$1$3 heartRateSettingFragment$showScreen$1$2$1$1$3 = new HeartRateSettingFragment$showScreen$1$2$1$1$3(this.this$0, this.$it, continuation);
        heartRateSettingFragment$showScreen$1$2$1$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return heartRateSettingFragment$showScreen$1$2$1$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                HeartRateSettingViewModel heartRateSettingViewModelQ0 = this.this$0.q0();
                int type = this.$it.getType();
                this.Z$0 = z;
                this.label = 1;
                obj = heartRateSettingViewModelQ0.H0(type, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((Boolean) obj).getClass();
        return Unit.INSTANCE;
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((HeartRateSettingFragment$showScreen$1$2$1$1$3) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
