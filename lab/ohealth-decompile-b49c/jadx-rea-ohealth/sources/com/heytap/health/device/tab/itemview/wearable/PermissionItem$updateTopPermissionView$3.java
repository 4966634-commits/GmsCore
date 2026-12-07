package com.heytap.health.device.tab.itemview.wearable;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.itemview.wearable.PermissionItem$updateTopPermissionView$3", f = "PermissionItem.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PermissionItem$updateTopPermissionView$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $permissinCardSettings;
    int label;
    final /* synthetic */ PermissionItem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionItem$updateTopPermissionView$3(PermissionItem permissionItem, Ref.IntRef intRef, Continuation<? super PermissionItem$updateTopPermissionView$3> continuation) {
        super(2, continuation);
        this.this$0 = permissionItem;
        this.$permissinCardSettings = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PermissionItem$updateTopPermissionView$3(this.this$0, this.$permissinCardSettings, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.T0(this.$permissinCardSettings.element);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PermissionItem$updateTopPermissionView$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
