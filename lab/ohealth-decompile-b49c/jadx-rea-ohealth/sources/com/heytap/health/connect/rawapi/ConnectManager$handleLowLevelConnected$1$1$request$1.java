package com.heytap.health.connect.rawapi;

import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.qx5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.connect.rawapi.ConnectManager$handleLowLevelConnected$1$1$request$1", f = "ConnectManager.kt", i = {}, l = {UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ConnectManager$handleLowLevelConnected$1$1$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MessageEvent>, Object> {
    final /* synthetic */ String $nodeId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectManager$handleLowLevelConnected$1$1$request$1(String str, Continuation<? super ConnectManager$handleLowLevelConnected$1$1$request$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectManager$handleLowLevelConnected$1$1$request$1(this.$nodeId, continuation);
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
        pp0<MessageEvent> pp0VarD = qx5.d(this.$nodeId);
        this.label = 1;
        Object objA = pp0VarD.a(this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MessageEvent> continuation) {
        return ((ConnectManager$handleLowLevelConnected$1$1$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
