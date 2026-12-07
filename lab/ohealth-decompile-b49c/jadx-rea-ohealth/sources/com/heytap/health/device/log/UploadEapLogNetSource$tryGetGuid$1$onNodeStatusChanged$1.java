package com.heytap.health.device.log;

import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.qx5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.log.UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1", f = "UploadEapLog.kt", i = {1}, l = {106, 107}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_EVENT}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Node $node;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1(Node node, Continuation<? super UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1> continuation) {
        super(2, continuation);
        this.$node = node;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1(this.$node, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r0 == r10) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objB;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            gp4.b("DLF.DUMP", "<top>.onNodeStatusChanged() req guid error:" + e.getMessage());
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            gp4.a("DLF.DUMP", "<top>.onNodeStatusChanged() start req deviceInfo");
            String nodeId = this.$node.getNodeId();
            Intrinsics.checkNotNull(nodeId);
            pp0<MessageEvent> pp0VarD = qx5.d(nodeId);
            this.label = 1;
            objA = pp0VarD.a(this);
            if (objA == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
            Intrinsics.checkNotNull(objB);
            DMProto$ConnectDeviceInfo from = DMProto$ConnectDeviceInfo.parseFrom(((MessageEvent) objB).getData());
            gp4.a("DLF.DUMP", "<top>.onNodeStatusChanged() req deviceInfo:" + from);
            UploadEapLogNetSource uploadEapLogNetSource = UploadEapLogNetSource.a;
            String guid = from.getGuid();
            Intrinsics.checkNotNullExpressionValue(guid, "getGuid(...)");
            UploadEapLogNetSource.com.heytap.databaseengineservice.db.table.DBTableConstants.UserBoundDeviceTable.guid java.lang.String = guid;
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objA = obj;
        MessageEvent messageEvent = (MessageEvent) objA;
        nn4 nn4Var = lo4.devicePrimary.callApi;
        String nodeId2 = this.$node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(messageEvent);
        this.label = 2;
        objB = nn4.b(nn4Var, nodeId2, messageEvent, null, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 2, this, 4, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
