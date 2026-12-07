package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import java.util.Map;

/* loaded from: classes12.dex */
public final class tuh extends pxa {
    public static final /* synthetic */ int b = 0;

    @Override // com.oplus.aiunit.vision.oxa.c
    public oxa a(oxa.e eVar) {
        return new k6h(eVar);
    }

    @Override // com.oplus.aiunit.vision.pxa
    public String b() {
        return "round_robin";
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
        return kpc.c.a("no service config");
    }
}
