package com.heytap.sporthealth.blib.helper;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference$onClickSuspend$1$1", f = "PreferenceDSL.kt", i = {}, l = {1419}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HCOUISwitchLoadingPreference$onClickSuspend$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Boolean, Continuation<? super Boolean>, Object> $action;
    int label;
    final /* synthetic */ HCOUISwitchLoadingPreference this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HCOUISwitchLoadingPreference$onClickSuspend$1$1(Function2<? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> function2, HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference, Continuation<? super HCOUISwitchLoadingPreference$onClickSuspend$1$1> continuation) {
        super(2, continuation);
        this.$action = function2;
        this.this$0 = hCOUISwitchLoadingPreference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HCOUISwitchLoadingPreference$onClickSuspend$1$1(this.$action, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<Boolean, Continuation<? super Boolean>, Object> function2 = this.$action;
            Boolean boolBoxBoolean = Boxing.boxBoolean(!this.this$0.isChecked());
            this.label = 1;
            obj = function2.invoke(boolBoxBoolean, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            this.this$0.j();
            this.this$0.setChecked(!r3.isChecked());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HCOUISwitchLoadingPreference$onClickSuspend$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
