package com.heytap.health.devicepair.manager.task;

import com.heytap.health.protocol.dm.DMProto$BindKey;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
final /* synthetic */ class TaskBindKey$getSignByDevice$signRsp$1$1 extends FunctionReferenceImpl implements Function1<byte[], DMProto$BindKey> {
    public static final TaskBindKey$getSignByDevice$signRsp$1$1 INSTANCE = new TaskBindKey$getSignByDevice$signRsp$1$1();

    public TaskBindKey$getSignByDevice$signRsp$1$1() {
        super(1, DMProto$BindKey.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/dm/DMProto$BindKey;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DMProto$BindKey invoke(byte[] bArr) {
        return DMProto$BindKey.parseFrom(bArr);
    }
}
