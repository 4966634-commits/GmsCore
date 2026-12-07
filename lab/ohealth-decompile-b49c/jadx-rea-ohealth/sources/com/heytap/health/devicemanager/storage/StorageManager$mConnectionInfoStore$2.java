package com.heytap.health.devicemanager.storage;

import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class StorageManager$mConnectionInfoStore$2 extends FunctionReferenceImpl implements Function1<byte[], DMProto$ConnectDeviceInfo> {
    public static final StorageManager$mConnectionInfoStore$2 INSTANCE = new StorageManager$mConnectionInfoStore$2();

    public StorageManager$mConnectionInfoStore$2() {
        super(1, DMProto$ConnectDeviceInfo.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DMProto$ConnectDeviceInfo invoke(byte[] bArr) {
        return DMProto$ConnectDeviceInfo.parseFrom(bArr);
    }
}
