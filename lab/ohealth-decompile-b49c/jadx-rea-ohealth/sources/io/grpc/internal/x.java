package io.grpc.internal;

import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.via;
import io.grpc.Status;
import io.grpc.internal.v;
import io.grpc.internal.w;
import java.util.Map;

/* loaded from: classes12.dex */
public final class x extends pxa {
    public static boolean b = GrpcUtil.e("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);

    public static Object f(Map<String, ?> map) {
        Boolean boolD = via.d(map, "shuffleAddressList");
        return b ? new v.f(boolD) : new w.c(boolD);
    }

    public static boolean g() {
        return GrpcUtil.e("GRPC_PF_USE_HAPPY_EYEBALLS", false);
    }

    @Override // com.oplus.aiunit.vision.oxa.c
    public oxa a(oxa.e eVar) {
        return b ? new v(eVar) : new w(eVar);
    }

    @Override // com.oplus.aiunit.vision.pxa
    public String b() {
        return "pick_first";
    }

    @Override // com.oplus.aiunit.vision.pxa
    public int c() {
        return 5;
    }

    @Override // com.oplus.aiunit.vision.pxa
    public boolean d() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.pxa
    public kpc.c e(Map<String, ?> map) {
        try {
            return kpc.c.a(f(map));
        } catch (RuntimeException e) {
            return kpc.c.b(Status.t.q(e).r("Failed parsing configuration for " + this.b()));
        }
    }
}
