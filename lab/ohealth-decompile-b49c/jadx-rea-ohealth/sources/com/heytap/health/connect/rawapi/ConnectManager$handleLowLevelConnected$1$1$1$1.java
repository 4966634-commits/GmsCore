package com.heytap.health.connect.rawapi;

import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.ovc;
import com.oplus.wearable.linkservice.sdk.Node;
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
@DebugMetadata(c = "com.heytap.health.connect.rawapi.ConnectManager$handleLowLevelConnected$1$1$1$1", f = "ConnectManager.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ConnectManager$handleLowLevelConnected$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DMProto$ConnectDeviceInfo $connectDeviceInfo;
    final /* synthetic */ Node $node;
    final /* synthetic */ String $nodeId;
    final /* synthetic */ ovc $nodeWrapper;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectManager$handleLowLevelConnected$1$1$1$1(ovc ovcVar, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, Node node, String str, Continuation<? super ConnectManager$handleLowLevelConnected$1$1$1$1> continuation) {
        super(2, continuation);
        this.$nodeWrapper = ovcVar;
        this.$connectDeviceInfo = dMProto$ConnectDeviceInfo;
        this.$node = node;
        this.$nodeId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectManager$handleLowLevelConnected$1$1$1$1(this.$nodeWrapper, this.$connectDeviceInfo, this.$node, this.$nodeId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Node node = this.$node;
            String str = this.$nodeId;
            ovc ovcVar = this.$nodeWrapper;
            DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.$connectDeviceInfo;
            this.label = 1;
            if (ConnectManager.t(node, str, ovcVar, dMProto$ConnectDeviceInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConnectManager$handleLowLevelConnected$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
