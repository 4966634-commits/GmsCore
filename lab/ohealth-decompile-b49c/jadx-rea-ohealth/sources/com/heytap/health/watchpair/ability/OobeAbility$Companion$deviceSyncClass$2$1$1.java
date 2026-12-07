package com.heytap.health.watchpair.ability;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class OobeAbility$Companion$deviceSyncClass$2$1$1 extends FunctionReferenceImpl implements Function1<DeviceModel, Boolean> {
    public static final OobeAbility$Companion$deviceSyncClass$2$1$1 INSTANCE = new OobeAbility$Companion$deviceSyncClass$2$1$1();

    public OobeAbility$Companion$deviceSyncClass$2$1$1() {
        super(1, DeviceModel.class, "isWearOs4", "isWearOs4()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(DeviceModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.S5());
    }
}
