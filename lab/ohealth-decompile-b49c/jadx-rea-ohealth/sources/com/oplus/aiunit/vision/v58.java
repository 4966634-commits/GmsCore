package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.oxa;
import io.grpc.ChannelLogger;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class v58 extends oxa.j {
    @Override // com.oplus.aiunit.vision.oxa.j
    public List<dz6> b() {
        return j().b();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public fr0 c() {
        return j().c();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public ChannelLogger d() {
        return j().d();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public Object e() {
        return j().e();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public void f() {
        j().f();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public void g() {
        j().g();
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public void h(oxa.l lVar) {
        j().h(lVar);
    }

    @Override // com.oplus.aiunit.vision.oxa.j
    public void i(List<dz6> list) {
        j().i(list);
    }

    public abstract oxa.j j();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", j()).toString();
    }
}
