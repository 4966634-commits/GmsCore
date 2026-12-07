package com.heytap.health.devicemanager.storage;

import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class StorageManager$mConnectionInfoStore$1 extends FunctionReferenceImpl implements Function1<DMProto$ConnectDeviceInfo, byte[]> {
    public static final StorageManager$mConnectionInfoStore$1 INSTANCE = new StorageManager$mConnectionInfoStore$1();

    public StorageManager$mConnectionInfoStore$1() {
        super(1, DMProto$ConnectDeviceInfo.class, "toByteArray", "toByteArray()[B", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final byte[] invoke(DMProto$ConnectDeviceInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.toByteArray();
    }
}
