package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* synthetic */ class SHSettingMainVm$toBloodOxygenMonitorActivity$1 extends FunctionReferenceImpl implements Function1<uv5, Boolean> {
    public static final SHSettingMainVm$toBloodOxygenMonitorActivity$1 INSTANCE = new SHSettingMainVm$toBloodOxygenMonitorActivity$1();

    public SHSettingMainVm$toBloodOxygenMonitorActivity$1() {
        super(1, uv5.class, "isOnePlus", "isOnePlus()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(uv5 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.J7());
    }
}
