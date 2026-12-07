package com.heytap.health.devicemanager.storage;

import com.heytap.wearable.oaf.proto.LocalStrore$AccountInfos;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class StorageManager$mSsoidToAccountName$1 extends FunctionReferenceImpl implements Function1<LocalStrore$AccountInfos, byte[]> {
    public static final StorageManager$mSsoidToAccountName$1 INSTANCE = new StorageManager$mSsoidToAccountName$1();

    public StorageManager$mSsoidToAccountName$1() {
        super(1, LocalStrore$AccountInfos.class, "toByteArray", "toByteArray()[B", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final byte[] invoke(LocalStrore$AccountInfos p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.toByteArray();
    }
}
