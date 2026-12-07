package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeAllowedAppList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1 extends FunctionReferenceImpl implements Function1<byte[], SchoolModeProto$SchoolModeAllowedAppList> {
    public static final ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1 INSTANCE = new ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1();

    public ParentalControlViewModel$getParentalControlAppList$2$allowedAppList$1() {
        super(1, SchoolModeProto$SchoolModeAllowedAppList.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/settings/watch/schoolmode/proto/SchoolModeProto$SchoolModeAllowedAppList;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SchoolModeProto$SchoolModeAllowedAppList invoke(byte[] bArr) {
        return SchoolModeProto$SchoolModeAllowedAppList.parseFrom(bArr);
    }
}
