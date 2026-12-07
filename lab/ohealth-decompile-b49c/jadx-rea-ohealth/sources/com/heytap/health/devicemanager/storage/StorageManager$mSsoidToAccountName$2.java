package com.heytap.health.devicemanager.storage;

import com.heytap.wearable.oaf.proto.LocalStrore$AccountInfos;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class StorageManager$mSsoidToAccountName$2 extends FunctionReferenceImpl implements Function1<byte[], LocalStrore$AccountInfos> {
    public static final StorageManager$mSsoidToAccountName$2 INSTANCE = new StorageManager$mSsoidToAccountName$2();

    public StorageManager$mSsoidToAccountName$2() {
        super(1, LocalStrore$AccountInfos.class, "parseFrom", "parseFrom([B)Lcom/heytap/wearable/oaf/proto/LocalStrore$AccountInfos;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final LocalStrore$AccountInfos invoke(byte[] bArr) {
        return LocalStrore$AccountInfos.parseFrom(bArr);
    }
}
