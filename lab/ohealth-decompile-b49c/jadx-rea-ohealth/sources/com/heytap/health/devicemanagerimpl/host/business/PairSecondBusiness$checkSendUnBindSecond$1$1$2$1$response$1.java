package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.health.protocol.dm.DMProto$ResetResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1 extends FunctionReferenceImpl implements Function1<byte[], DMProto$ResetResult> {
    public static final PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1 INSTANCE = new PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1();

    public PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1() {
        super(1, DMProto$ResetResult.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/dm/DMProto$ResetResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DMProto$ResetResult invoke(byte[] bArr) {
        return DMProto$ResetResult.parseFrom(bArr);
    }
}
