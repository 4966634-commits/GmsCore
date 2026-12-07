package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$EmptyRsp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class ParentalControlViewModel$updateParentalControlEnableStatus$2$1 extends FunctionReferenceImpl implements Function1<byte[], SchoolModeProto$EmptyRsp> {
    public static final ParentalControlViewModel$updateParentalControlEnableStatus$2$1 INSTANCE = new ParentalControlViewModel$updateParentalControlEnableStatus$2$1();

    public ParentalControlViewModel$updateParentalControlEnableStatus$2$1() {
        super(1, SchoolModeProto$EmptyRsp.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/settings/watch/schoolmode/proto/SchoolModeProto$EmptyRsp;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SchoolModeProto$EmptyRsp invoke(byte[] bArr) {
        return SchoolModeProto$EmptyRsp.parseFrom(bArr);
    }
}
