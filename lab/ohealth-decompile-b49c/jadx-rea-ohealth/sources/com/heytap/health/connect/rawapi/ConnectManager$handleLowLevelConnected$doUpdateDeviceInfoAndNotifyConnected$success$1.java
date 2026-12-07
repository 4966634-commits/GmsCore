package com.heytap.health.connect.rawapi;

import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.qx5;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.connect.rawapi.ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1", f = "ConnectManager.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ DMProto$ConnectDeviceInfo $connectDeviceInfo;
    final /* synthetic */ String $nodeId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1(String str, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, Continuation<? super ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
        this.$connectDeviceInfo = dMProto$ConnectDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1(this.$nodeId, this.$connectDeviceInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
        String str = this.$nodeId;
        Intrinsics.checkNotNull(str);
        DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo = this.$connectDeviceInfo;
        this.label = 1;
        Object objI = qx5.i(str, dMProto$ConnectDeviceInfo, this);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ConnectManager$handleLowLevelConnected$doUpdateDeviceInfoAndNotifyConnected$success$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
