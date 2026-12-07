package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpc;

/* loaded from: classes12.dex */
public abstract class i58 extends kpc {
    public final kpc a;

    public i58(kpc kpcVar) {
        jse.t(kpcVar, "delegate can not be null");
        this.a = kpcVar;
    }

    @Override // com.oplus.aiunit.vision.kpc
    public String getServiceAuthority() {
        return this.a.getServiceAuthority();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void refresh() {
        this.a.refresh();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void shutdown() {
        this.a.shutdown();
    }

    @Override // com.oplus.aiunit.vision.kpc
    @Deprecated
    public void start(kpc.f fVar) {
        this.a.start(fVar);
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", this.a).toString();
    }

    @Override // com.oplus.aiunit.vision.kpc
    public void start(kpc.e eVar) {
        this.a.start(eVar);
    }
}
