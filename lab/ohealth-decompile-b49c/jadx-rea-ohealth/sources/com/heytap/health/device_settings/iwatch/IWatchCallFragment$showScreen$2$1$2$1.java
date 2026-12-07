package com.heytap.health.device_settings.iwatch;

import com.heytap.health.device_settings.setting.IWatchCallExtKt;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_settings.iwatch.IWatchCallFragment$showScreen$2$1$2$1", f = "IWatchCallActivity.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class IWatchCallFragment$showScreen$2$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HCOUISwitchLoadingPreference $this_switchLoading;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IWatchCallFragment$showScreen$2$1$2$1(HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Continuation<? super IWatchCallFragment$showScreen$2$1$2$1> continuation) {
        super(2, continuation);
        this.$this_switchLoading = hCOUISwitchLoadingPreference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IWatchCallFragment$showScreen$2$1$2$1(this.$this_switchLoading, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = !this.$this_switchLoading.isChecked();
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1 iWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1 = IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1.INSTANCE;
            this.label = 1;
            obj = IWatchCallExtKt.b(z, currActiveMac, iWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.$this_switchLoading.j();
        if (!zBooleanValue) {
            this.$this_switchLoading.setChecked(!r4.isChecked());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IWatchCallFragment$showScreen$2$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
