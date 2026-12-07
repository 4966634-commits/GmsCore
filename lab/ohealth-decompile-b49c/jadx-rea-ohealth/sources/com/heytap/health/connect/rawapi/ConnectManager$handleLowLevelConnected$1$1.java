package com.heytap.health.connect.rawapi;

import android.text.TextUtils;
import androidx.media3.common.C;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.storage.StorageManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.eo2;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.nbn;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.yc9;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.connect.rawapi.ConnectManager$handleLowLevelConnected$1$1", f = "ConnectManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {241, 255, 294}, m = "invokeSuspend", n = {"nodeWrapper", "connected", "nodeWrapper", "request", "connected", "nodeWrapper", "request", "response", "connectDeviceInfo", "oafModelId", "connected"}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
/* loaded from: classes8.dex */
public final class ConnectManager$handleLowLevelConnected$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Node $node;
    final /* synthetic */ String $nodeId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectManager$handleLowLevelConnected$1$1(String str, Node node, Continuation<? super ConnectManager$handleLowLevelConnected$1$1> continuation) {
        super(2, continuation);
        this.$nodeId = str;
        this.$node = node;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(String str, Node node, ovc ovcVar, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) throws InterruptedException {
        if (dMProto$ConnectDeviceInfo == null) {
            ConnectManager.v(str, node, "get iwatch device info fail");
        } else {
            BuildersKt__BuildersKt.runBlocking$default(null, new ConnectManager$handleLowLevelConnected$1$1$1$1(ovcVar, dMProto$ConnectDeviceInfo, node, str, null), 1, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConnectManager$handleLowLevelConnected$1$1(this.$nodeId, this.$node, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0291, code lost:
    
        if (com.heytap.health.connect.rawapi.ConnectManager.t(r5, r6, r3, r0, r15) == r10) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ovc ovcVar;
        Object objWithTimeout;
        boolean z2;
        MessageEvent messageEvent;
        boolean z3;
        ovc ovcVar2;
        Object objE;
        DMProto$ConnectDeviceInfo from;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        MessageEvent messageEvent2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectManager connectManager = ConnectManager.a;
            boolean zC = connectManager.C(this.$nodeId);
            if (zC) {
                r6p.k(connectManager.r(), "already connected " + d7b.a(this.$nodeId) + ", ignore");
                return Unit.INSTANCE;
            }
            final ovc ovcVarJ = ConnectManager.j(connectManager, this.$node, false, 2, null);
            r6p.d(connectManager.r(), "low level connected " + d7b.a(this.$nodeId) + " isSub:" + this.$node.isStubModule() + " ");
            if (this.$node.isStubModule()) {
                if (this.$node.getStubModule().getConnectionType() == 9) {
                    final String str = this.$nodeId;
                    final Node node = this.$node;
                    connectManager.p(new Function1() { // from class: com.heytap.health.connect.rawapi.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ConnectManager$handleLowLevelConnected$1$1.invokeSuspend$lambda$0(str, node, ovcVarJ, (DMProto$ConnectDeviceInfo) obj2);
                        }
                    });
                } else {
                    StorageManager storageManager = StorageManager.a;
                    String str2 = this.$nodeId;
                    Intrinsics.checkNotNull(str2);
                    DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfoB = storageManager.b(str2);
                    ConnectManager.w(this.$nodeId, dMProto$ConnectDeviceInfoB);
                    if (dMProto$ConnectDeviceInfoB != null) {
                        this.$node.setModel(dMProto$ConnectDeviceInfoB.getDeviceModel());
                    }
                    ovcVarJ.d(true);
                    r6p.k(connectManager.r(), "load remote device info " + (dMProto$ConnectDeviceInfoB != null ? dMProto$ConnectDeviceInfoB.getDeviceModel() : null));
                    k13.i.r(this.$node);
                }
                return Unit.INSTANCE;
            }
            try {
                ConnectManager$handleLowLevelConnected$1$1$request$1 connectManager$handleLowLevelConnected$1$1$request$1 = new ConnectManager$handleLowLevelConnected$1$1$request$1(this.$nodeId, null);
                this.L$0 = ovcVarJ;
                this.Z$0 = zC;
                this.label = 1;
                objWithTimeout = TimeoutKt.withTimeout(10000L, connectManager$handleLowLevelConnected$1$1$request$1, this);
                if (objWithTimeout != coroutine_suspended) {
                    z = zC;
                    ovcVar = ovcVarJ;
                }
            } catch (Exception e) {
                e = e;
                z = zC;
                ovcVar = ovcVarJ;
                ConnectManager.v(this.$nodeId, this.$node, "make request ex " + e);
                z2 = z;
                messageEvent = null;
                ovc ovcVar3 = ovcVar;
                if (messageEvent == null) {
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            z = this.Z$0;
            ovcVar = (ovc) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objWithTimeout = obj;
            } catch (Exception e2) {
                e = e2;
                ConnectManager.v(this.$nodeId, this.$node, "make request ex " + e);
                z2 = z;
                messageEvent = null;
                ovc ovcVar32 = ovcVar;
                if (messageEvent == null) {
                }
            }
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            z3 = this.Z$0;
            messageEvent = (MessageEvent) this.L$1;
            ovcVar2 = (ovc) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objE = obj;
                messageEvent2 = (MessageEvent) objE;
            } catch (Exception e3) {
                e = e3;
                r6p.b(ConnectManager.a.r(), "request device info error " + e);
                if (messageEvent2 == null) {
                }
                if (from != null) {
                }
                r6p.k(ConnectManager.a.r(), "get device info failed " + from);
                ConnectManager.v(this.$nodeId, this.$node, "get device info failed");
                return Unit.INSTANCE;
            }
            if (messageEvent2 == null) {
                try {
                    from = DMProto$ConnectDeviceInfo.parseFrom(messageEvent2.getData());
                } catch (InvalidProtocolBufferException e4) {
                    ConnectManager.v(this.$nodeId, this.$node, "parse pb error " + e4);
                    return Unit.INSTANCE;
                }
            } else {
                r6p.k(ConnectManager.a.r(), "get device info failed, load db");
                StorageManager storageManager2 = StorageManager.a;
                String str3 = this.$nodeId;
                Intrinsics.checkNotNull(str3);
                from = storageManager2.b(str3);
            }
            if (from != null || TextUtils.isEmpty(from.getDeviceModel())) {
                r6p.k(ConnectManager.a.r(), "get device info failed " + from);
                ConnectManager.v(this.$nodeId, this.$node, "get device info failed");
                return Unit.INSTANCE;
            }
            ConnectManager.w(this.$nodeId, from);
            StorageManager storageManager3 = StorageManager.a;
            String str4 = this.$nodeId;
            Intrinsics.checkNotNull(str4);
            storageManager3.d(str4, from);
            this.$node.setModel(from.getDeviceModel());
            String oafModelId = from.getOafModelId();
            r6p.d(ConnectManager.a.r(), "handConnect: oafModelId=" + oafModelId + ",deviceModel:" + from.getDeviceModel());
            try {
                nbn.b(5000L, "setOafModelId");
                b.INSTANCE.a().getMOaf().k.setOafModelId(this.$nodeId, oafModelId);
                nbn.d();
                Node node2 = this.$node;
                String str5 = this.$nodeId;
                this.L$0 = SpillingKt.nullOutSpilledVariable(ovcVar2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
                this.L$2 = SpillingKt.nullOutSpilledVariable(messageEvent2);
                this.L$3 = SpillingKt.nullOutSpilledVariable(from);
                this.L$4 = SpillingKt.nullOutSpilledVariable(oafModelId);
                this.Z$0 = z3;
                this.label = 3;
            } catch (Throwable th) {
                nbn.d();
                throw th;
            }
        }
        z2 = z;
        messageEvent = (MessageEvent) objWithTimeout;
        ovc ovcVar322 = ovcVar;
        if (messageEvent == null) {
            ConnectManager.v(this.$nodeId, this.$node, "make request failed");
            return Unit.INSTANCE;
        }
        try {
            eo2 eo2Var = yc9.CallApi;
            String str6 = this.$nodeId;
            Intrinsics.checkNotNull(str6);
            this.L$0 = ovcVar322;
            this.L$1 = SpillingKt.nullOutSpilledVariable(messageEvent);
            this.Z$0 = z2;
            this.label = 2;
            objE = eo2.e(eo2Var, str6, messageEvent, null, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, 2, this, 4, null);
        } catch (Exception e5) {
            e = e5;
            z3 = z2;
            ovcVar2 = ovcVar322;
            r6p.b(ConnectManager.a.r(), "request device info error " + e);
            if (messageEvent2 == null) {
            }
            if (from != null) {
            }
            r6p.k(ConnectManager.a.r(), "get device info failed " + from);
            ConnectManager.v(this.$nodeId, this.$node, "get device info failed");
            return Unit.INSTANCE;
        }
        if (objE != coroutine_suspended) {
            z3 = z2;
            ovcVar2 = ovcVar322;
            messageEvent2 = (MessageEvent) objE;
            if (messageEvent2 == null) {
            }
            if (from != null) {
            }
            r6p.k(ConnectManager.a.r(), "get device info failed " + from);
            ConnectManager.v(this.$nodeId, this.$node, "get device info failed");
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConnectManager$handleLowLevelConnected$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
