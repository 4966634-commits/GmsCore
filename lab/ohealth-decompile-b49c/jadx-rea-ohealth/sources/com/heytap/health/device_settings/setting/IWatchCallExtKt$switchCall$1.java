package com.heytap.health.device_settings.setting;

import android.content.res.Resources;
import com.coui.appcompat.couiswitch.COUISwitch;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_settings.setting.IWatchCallExtKt$switchCall$1", f = "IWatchCallExt.kt", i = {0}, l = {24}, m = "invokeSuspend", n = {"currStatus"}, s = {"Z$0"})
/* loaded from: classes10.dex */
final class IWatchCallExtKt$switchCall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUISwitch $couiSwitch;
    final /* synthetic */ String $mac;
    final /* synthetic */ Function1<byte[], Object> $parse;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IWatchCallExtKt$switchCall$1(COUISwitch cOUISwitch, String str, Function1<? super byte[], Object> function1, Continuation<? super IWatchCallExtKt$switchCall$1> continuation) {
        super(2, continuation);
        this.$couiSwitch = cOUISwitch;
        this.$mac = str;
        this.$parse = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IWatchCallExtKt$switchCall$1(this.$couiSwitch, this.$mac, this.$parse, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zIsChecked = this.$couiSwitch.isChecked();
            String str = this.$mac;
            Function1<byte[], Object> function1 = this.$parse;
            this.Z$0 = zIsChecked;
            this.label = 1;
            obj = IWatchCallExtKt.b(!zIsChecked, str, function1, this);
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
            this.$couiSwitch.toggle();
        }
        this.$couiSwitch.H();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IWatchCallExtKt$switchCall$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
