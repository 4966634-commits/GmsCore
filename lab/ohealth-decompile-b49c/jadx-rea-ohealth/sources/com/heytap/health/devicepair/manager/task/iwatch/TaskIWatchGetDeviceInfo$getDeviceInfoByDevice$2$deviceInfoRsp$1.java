package com.heytap.health.devicepair.manager.task.iwatch;

import com.heytap.health.protocol.iwatch.IWatch$IWatchDeviceInfoResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1 extends FunctionReferenceImpl implements Function1<byte[], IWatch$IWatchDeviceInfoResponse> {
    public static final TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1 INSTANCE = new TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1();

    public TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1() {
        super(1, IWatch$IWatchDeviceInfoResponse.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/iwatch/IWatch$IWatchDeviceInfoResponse;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IWatch$IWatchDeviceInfoResponse invoke(byte[] bArr) {
        return IWatch$IWatchDeviceInfoResponse.parseFrom(bArr);
    }
}
