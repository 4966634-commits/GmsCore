package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.storage.StorageManager;
import com.heytap.health.devicemanagerimpl.util.DevicePBParseHelper;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.Node;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.business.ReportDeviceInfoBusiness$reportDeviceInfo$1", f = "ReportDeviceInfoBusiness.kt", i = {0, 0, 0, 1, 2, 2}, l = {57, 60, 62}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u242", "$i$a$-run-ReportDeviceInfoBusiness$reportDeviceInfo$1$deviceInfoRsp$3", "$this$launch", "$this$launch", "deviceInfoRsp"}, s = {"L$0", "L$1", "I$0", "L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ReportDeviceInfoBusiness$reportDeviceInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Node $node;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportDeviceInfoBusiness$reportDeviceInfo$1(Node node, Continuation<? super ReportDeviceInfoBusiness$reportDeviceInfo$1> continuation) {
        super(2, continuation);
        this.$node = node;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReportDeviceInfoBusiness$reportDeviceInfo$1 reportDeviceInfoBusiness$reportDeviceInfo$1 = new ReportDeviceInfoBusiness$reportDeviceInfo$1(this.$node, continuation);
        reportDeviceInfoBusiness$reportDeviceInfo$1.L$0 = obj;
        return reportDeviceInfoBusiness$reportDeviceInfo$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f9, code lost:
    
        if (r14 == r1) goto L34;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ReportDeviceInfoBusiness$reportDeviceInfo$1 reportDeviceInfoBusiness$reportDeviceInfo$1;
        DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfoB;
        DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            gp4.b(ReportDeviceInfoBusiness.m.getTAG(), "reportDeviceInfo error " + e.getMessage());
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) ur5.d(this.$node.getNodeId()).a(new Function1() { // from class: com.heytap.health.devicemanagerimpl.host.business.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((uv5) obj2).i8());
                }
            })).booleanValue()) {
                StorageManager storageManager = StorageManager.a;
                String nodeId = this.$node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                dMProto$ConnectDeviceInfoB = storageManager.b(nodeId);
                ReportDeviceInfoBusiness reportDeviceInfoBusiness = ReportDeviceInfoBusiness.m;
                gp4.d(reportDeviceInfoBusiness.getTAG(), "flyer 0107 by cache");
                if (dMProto$ConnectDeviceInfoB == null) {
                    Node node = this.$node;
                    gp4.b(reportDeviceInfoBusiness.getTAG(), "reportDeviceInfo flyer connect info missing " + d7b.a(node.getNodeId()));
                    DevicePBParseHelper devicePBParseHelper = DevicePBParseHelper.a;
                    String nodeId2 = node.getNodeId();
                    Intrinsics.checkNotNullExpressionValue(nodeId2, "getNodeId(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    reportDeviceInfoBusiness$reportDeviceInfo$1 = this;
                    obj = DevicePBParseHelper.b(devicePBParseHelper, nodeId2, null, reportDeviceInfoBusiness$reportDeviceInfo$1, 2, null);
                    if (obj == coroutine_suspended) {
                    }
                    dMProto$ConnectDeviceInfoB = (DMProto$ConnectDeviceInfo) obj;
                } else {
                    reportDeviceInfoBusiness$reportDeviceInfo$1 = this;
                }
            } else {
                reportDeviceInfoBusiness$reportDeviceInfo$1 = this;
                DevicePBParseHelper devicePBParseHelper2 = DevicePBParseHelper.a;
                String nodeId3 = reportDeviceInfoBusiness$reportDeviceInfo$1.$node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId3, "getNodeId(...)");
                reportDeviceInfoBusiness$reportDeviceInfo$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                reportDeviceInfoBusiness$reportDeviceInfo$1.label = 2;
                obj = DevicePBParseHelper.b(devicePBParseHelper2, nodeId3, null, reportDeviceInfoBusiness$reportDeviceInfo$1, 2, null);
                if (obj == coroutine_suspended) {
                }
                dMProto$ConnectDeviceInfoB = (DMProto$ConnectDeviceInfo) obj;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            reportDeviceInfoBusiness$reportDeviceInfo$1 = this;
            dMProto$ConnectDeviceInfoB = (DMProto$ConnectDeviceInfo) obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dMProto$ConnectDeviceInfo = (DMProto$ConnectDeviceInfo) this.L$1;
                ResultKt.throwOnFailure(obj);
                ReportDeviceInfoBusiness.m.D(dMProto$ConnectDeviceInfo, (UserDeviceInfo) obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            reportDeviceInfoBusiness$reportDeviceInfo$1 = this;
            dMProto$ConnectDeviceInfoB = (DMProto$ConnectDeviceInfo) obj;
        }
        dMProto$ConnectDeviceInfo = dMProto$ConnectDeviceInfoB;
        ReportDeviceInfoBusiness reportDeviceInfoBusiness2 = ReportDeviceInfoBusiness.m;
        String nodeId4 = reportDeviceInfoBusiness$reportDeviceInfo$1.$node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId4, "getNodeId(...)");
        reportDeviceInfoBusiness$reportDeviceInfo$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        reportDeviceInfoBusiness$reportDeviceInfo$1.L$1 = dMProto$ConnectDeviceInfo;
        reportDeviceInfoBusiness$reportDeviceInfo$1.label = 3;
        obj = reportDeviceInfoBusiness2.C(nodeId4, reportDeviceInfoBusiness$reportDeviceInfo$1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReportDeviceInfoBusiness$reportDeviceInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
