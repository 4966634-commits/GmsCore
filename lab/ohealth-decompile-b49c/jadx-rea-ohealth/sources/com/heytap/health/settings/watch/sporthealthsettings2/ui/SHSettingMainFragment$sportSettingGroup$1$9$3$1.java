package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.content.Context;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainFragment$sportSettingGroup$1$9$3$1", f = "SHSettingMainUI.kt", i = {}, l = {688}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SHSettingMainFragment$sportSettingGroup$1$9$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $it;
    int label;
    final /* synthetic */ SHSettingMainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingMainFragment$sportSettingGroup$1$9$3$1(SHSettingMainFragment sHSettingMainFragment, Object obj, Continuation<? super SHSettingMainFragment$sportSettingGroup$1$9$3$1> continuation) {
        super(2, continuation);
        this.this$0 = sHSettingMainFragment;
        this.$it = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHSettingMainFragment$sportSettingGroup$1$9$3$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SHSettingMainVm sHSettingMainVmQ0 = this.this$0.q0();
            int iN0 = this.this$0.N0(this.$it);
            this.label = 1;
            obj = sHSettingMainVmQ0.L0(iN0, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            SHSettingMainVm sHSettingMainVmQ02 = this.this$0.q0();
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            sHSettingMainVmQ02.U0(contextRequireContext, this.this$0.N0(this.$it));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SHSettingMainFragment$sportSettingGroup$1$9$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
