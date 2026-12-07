package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import com.oplus.aiunit.vision.nca;
import com.oplus.aiunit.vision.twa;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class a implements twa.b {
    public final /* synthetic */ ModuleInstallStatusUpdate a;

    public a(zaab zaabVar, ModuleInstallStatusUpdate moduleInstallStatusUpdate) {
        this.a = moduleInstallStatusUpdate;
        Objects.requireNonNull(zaabVar);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((nca) obj).a(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
