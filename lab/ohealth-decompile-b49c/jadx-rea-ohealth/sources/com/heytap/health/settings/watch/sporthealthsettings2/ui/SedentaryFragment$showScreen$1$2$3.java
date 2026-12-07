package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SedentaryFragment$showScreen$1$2$3", f = "SedentaryUI.kt", i = {0}, l = {41}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class SedentaryFragment$showScreen$1$2$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SedentaryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SedentaryFragment$showScreen$1$2$3(SedentaryFragment sedentaryFragment, Continuation<? super SedentaryFragment$showScreen$1$2$3> continuation) {
        super(2, continuation);
        this.this$0 = sedentaryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SedentaryFragment$showScreen$1$2$3 sedentaryFragment$showScreen$1$2$3 = new SedentaryFragment$showScreen$1$2$3(this.this$0, continuation);
        sedentaryFragment$showScreen$1$2$3.Z$0 = ((Boolean) obj).booleanValue();
        return sedentaryFragment$showScreen$1$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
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
        SedentaryViewModel sedentaryViewModelQ0 = this.this$0.q0();
        boolean sedentaryRemindEnable = this.this$0.q0().X().getSedentary().getSedentaryRemindEnable();
        this.Z$0 = z;
        this.label = 1;
        Object objE0 = sedentaryViewModelQ0.E0(sedentaryRemindEnable, z, this);
        return objE0 == coroutine_suspended ? coroutine_suspended : objE0;
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((SedentaryFragment$showScreen$1$2$3) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
