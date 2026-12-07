package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zaab extends zag {
    private final twa zaa;

    public zaab(twa twaVar) {
        this.zaa = twaVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zah
    public final void zab(ModuleInstallStatusUpdate moduleInstallStatusUpdate) {
        this.zaa.c(new a(this, moduleInstallStatusUpdate));
    }
}
