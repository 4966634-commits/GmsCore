package com.heytap.health.watch.notification.impl.ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingFragment$showScreen$1$1$2", f = "NTFSwitchSettingUI.kt", i = {0}, l = {49}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes2.dex */
public final class NTFSwitchSettingFragment$showScreen$1$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NTFSwitchSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NTFSwitchSettingFragment$showScreen$1$1$2(NTFSwitchSettingFragment nTFSwitchSettingFragment, Continuation<? super NTFSwitchSettingFragment$showScreen$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = nTFSwitchSettingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NTFSwitchSettingFragment$showScreen$1$1$2 nTFSwitchSettingFragment$showScreen$1$1$2 = new NTFSwitchSettingFragment$showScreen$1$1$2(this.this$0, continuation);
        nTFSwitchSettingFragment$showScreen$1$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return nTFSwitchSettingFragment$showScreen$1$1$2;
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
        NTFSwitchSettingViewModel nTFSwitchSettingViewModelQ0 = this.this$0.q0();
        this.Z$0 = z;
        this.label = 1;
        Object objD0 = nTFSwitchSettingViewModelQ0.d0(z, this);
        return objD0 == coroutine_suspended ? coroutine_suspended : objD0;
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((NTFSwitchSettingFragment$showScreen$1$1$2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
