package com.oplus.aiunit.vision;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.oplus.aiunit.vision.oxa;
import io.grpc.MethodDescriptor;

/* loaded from: classes12.dex */
public final class vne extends oxa.h {
    public final ro2 a;
    public final io.grpc.g b;
    public final MethodDescriptor<?, ?> c;
    public final oxa.f d;

    public vne(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, oxa.f fVar) {
        this.c = (MethodDescriptor) jse.t(methodDescriptor, HttpHeaders.METHOD);
        this.b = (io.grpc.g) jse.t(gVar, "headers");
        this.a = (ro2) jse.t(ro2Var, "callOptions");
        this.d = (oxa.f) jse.t(fVar, "pickDetailsConsumer");
    }

    @Override // com.oplus.aiunit.vision.oxa.h
    public ro2 a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.oxa.h
    public io.grpc.g b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.oxa.h
    public MethodDescriptor<?, ?> c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vne.class == obj.getClass()) {
            vne vneVar = (vne) obj;
            if (jcd.a(this.a, vneVar.a) && jcd.a(this.b, vneVar.b) && jcd.a(this.c, vneVar.c) && jcd.a(this.d, vneVar.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return jcd.b(this.a, this.b, this.c, this.d);
    }

    public final String toString() {
        return "[method=" + this.c + " headers=" + this.b + " callOptions=" + this.a + "]";
    }
}
