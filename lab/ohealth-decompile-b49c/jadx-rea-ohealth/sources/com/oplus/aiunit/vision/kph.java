package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpc;
import io.grpc.Status;
import io.grpc.internal.AutoConfiguredLoadBalancerFactory;
import java.util.Map;

/* loaded from: classes12.dex */
public final class kph extends kpc.h {
    public final boolean a;
    public final int b;
    public final int c;
    public final AutoConfiguredLoadBalancerFactory d;

    public kph(boolean z, int i, int i2, AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = (AutoConfiguredLoadBalancerFactory) jse.t(autoConfiguredLoadBalancerFactory, "autoLoadBalancerFactory");
    }

    @Override // com.oplus.aiunit.vision.kpc.h
    public kpc.c a(Map<String, ?> map) {
        Object objC;
        try {
            kpc.c cVarF = this.d.f(map);
            if (cVarF == null) {
                objC = null;
            } else {
                if (cVarF.d() != null) {
                    return kpc.c.b(cVarF.d());
                }
                objC = cVarF.c();
            }
            return kpc.c.a(io.grpc.internal.r.b(map, this.a, this.b, this.c, objC));
        } catch (RuntimeException e) {
            return kpc.c.b(Status.g.r("failed to parse service config").q(e));
        }
    }
}
