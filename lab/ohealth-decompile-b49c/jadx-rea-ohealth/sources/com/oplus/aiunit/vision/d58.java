package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.oxa;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes12.dex */
public abstract class d58 extends oxa.e {
    @Override // com.oplus.aiunit.vision.oxa.e
    public oxa.j a(oxa.b bVar) {
        return g().a(bVar);
    }

    @Override // com.oplus.aiunit.vision.oxa.e
    public ChannelLogger b() {
        return g().b();
    }

    @Override // com.oplus.aiunit.vision.oxa.e
    public ScheduledExecutorService c() {
        return g().c();
    }

    @Override // com.oplus.aiunit.vision.oxa.e
    public yhm d() {
        return g().d();
    }

    @Override // com.oplus.aiunit.vision.oxa.e
    public void e() {
        g().e();
    }

    @Override // com.oplus.aiunit.vision.oxa.e
    public void f(ConnectivityState connectivityState, oxa.k kVar) {
        g().f(connectivityState, kVar);
    }

    public abstract oxa.e g();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", g()).toString();
    }
}
