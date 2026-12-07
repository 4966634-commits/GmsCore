package com.heytap.health.devicepair.manager.task;

import com.op.proto.BindDeviceResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class TaskConnectDevice$requestBind$rsp$1$1 extends FunctionReferenceImpl implements Function1<byte[], BindDeviceResponse.bind_rsp_t> {
    public static final TaskConnectDevice$requestBind$rsp$1$1 INSTANCE = new TaskConnectDevice$requestBind$rsp$1$1();

    public TaskConnectDevice$requestBind$rsp$1$1() {
        super(1, BindDeviceResponse.bind_rsp_t.class, "parseFrom", "parseFrom([B)Lcom/op/proto/BindDeviceResponse$bind_rsp_t;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BindDeviceResponse.bind_rsp_t invoke(byte[] bArr) {
        return BindDeviceResponse.bind_rsp_t.parseFrom(bArr);
    }
}
