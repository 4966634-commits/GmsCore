package com.heytap.health.cardiovascular.ui;

import androidx.compose.runtime.MutableState;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1", f = "CardiovascularPrepareActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $snoringEnable$delegate;
    final /* synthetic */ Boolean $success;
    final /* synthetic */ COUISwitch $this_apply;
    int label;
    final /* synthetic */ CardiovascularPrepareActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1(Boolean bool, COUISwitch cOUISwitch, CardiovascularPrepareActivity cardiovascularPrepareActivity, MutableState<Boolean> mutableState, Continuation<? super CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1> continuation) {
        super(2, continuation);
        this.$success = bool;
        this.$this_apply = cOUISwitch;
        this.this$0 = cardiovascularPrepareActivity;
        this.$snoringEnable$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1(this.$success, this.$this_apply, this.this$0, this.$snoringEnable$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$success.booleanValue()) {
            CardiovascularPrepareActivity.Na(this.$snoringEnable$delegate, false);
        }
        this.$this_apply.H();
        this.$this_apply.setChecked(CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate));
        f2b.o(this.this$0.getTAG(), "startLoading() result=" + CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate) + ";");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
