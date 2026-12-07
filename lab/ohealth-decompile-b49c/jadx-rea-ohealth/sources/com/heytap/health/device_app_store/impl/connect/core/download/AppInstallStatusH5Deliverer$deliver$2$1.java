package com.heytap.health.device_app_store.impl.connect.core.download;

import com.heytap.health.device_app_store.impl.connect.core.download.a;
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
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppInstallStatusH5Deliverer$deliver$2$1", f = "AppInstallStatusH5Deliverer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer$deliver$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ a.StatusEvent $event;
    final /* synthetic */ Function2<AppInfo, b, Unit> $onDeliver;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppInstallStatusH5Deliverer$deliver$2$1(Function2<? super AppInfo, ? super b, Unit> function2, a.StatusEvent statusEvent, Continuation<? super AppInstallStatusH5Deliverer$deliver$2$1> continuation) {
        super(2, continuation);
        this.$onDeliver = function2;
        this.$event = statusEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppInstallStatusH5Deliverer$deliver$2$1(this.$onDeliver, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$onDeliver.invoke(this.$event.getAppInfo(), this.$event.getStatus());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppInstallStatusH5Deliverer$deliver$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
