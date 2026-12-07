package com.heytap.health.watchpair.ability;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watchpair.ability.OobeAbility;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* synthetic */ class OobeAbility$Companion$deviceSyncClass$2$1$2 extends FunctionReferenceImpl implements Function1<DeviceModel, Boolean> {
    public OobeAbility$Companion$deviceSyncClass$2$1$2(Object obj) {
        super(1, obj, OobeAbility.Companion.class, "isOrther", "isOrther(Lcom/heytap/health/devicemanager/deviceability/DeviceModel;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(DeviceModel p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((OobeAbility.Companion) this.receiver).e(p0));
    }
}
