package com.heytap.health.devicemanager.deviceability;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class DeviceModel$modelEquals$1$1 extends FunctionReferenceImpl implements Function2<String, Object, Boolean> {
    public static final DeviceModel$modelEquals$1$1 INSTANCE = new DeviceModel$modelEquals$1$1();

    public DeviceModel$modelEquals$1$1() {
        super(2, String.class, "equals", "equals(Ljava/lang/Object;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(String p0, Object obj) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.equals(obj));
    }
}
