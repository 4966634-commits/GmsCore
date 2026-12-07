package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1 extends FunctionReferenceImpl implements Function1<byte[], SchoolModeProto$SchoolModeSet> {
    public static final ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1 INSTANCE = new ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1();

    public ParentalControlViewModel$getParentalControlEnableStatus$2$enable$1() {
        super(1, SchoolModeProto$SchoolModeSet.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/settings/watch/schoolmode/proto/SchoolModeProto$SchoolModeSet;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SchoolModeProto$SchoolModeSet invoke(byte[] bArr) {
        return SchoolModeProto$SchoolModeSet.parseFrom(bArr);
    }
}
