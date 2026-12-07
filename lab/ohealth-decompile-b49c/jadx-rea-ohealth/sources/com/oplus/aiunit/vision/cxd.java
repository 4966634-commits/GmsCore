package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bxd;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import io.grpc.Status;
import java.util.Map;

/* loaded from: classes12.dex */
public final class cxd extends pxa {
    @Override // com.oplus.aiunit.vision.oxa.c
    public oxa a(oxa.e eVar) {
        return new bxd(eVar, len.a);
    }

    @Override // com.oplus.aiunit.vision.pxa
    public String b() {
        return "outlier_detection_experimental";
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
            return f(map);
        } catch (RuntimeException e) {
            return kpc.c.b(Status.t.q(e).r("Failed parsing configuration for " + this.b()));
        }
    }

    public final kpc.c f(Map<String, ?> map) {
        Long l = via.l(map, "interval");
        Long l2 = via.l(map, "baseEjectionTime");
        Long l3 = via.l(map, "maxEjectionTime");
        Integer numI = via.i(map, "maxEjectionPercentage");
        bxd.g.a aVar = new bxd.g.a();
        if (l != null) {
            aVar.e(l);
        }
        if (l2 != null) {
            aVar.b(l2);
        }
        if (l3 != null) {
            aVar.g(l3);
        }
        if (numI != null) {
            aVar.f(numI);
        }
        Map<String, ?> mapJ = via.j(map, "successRateEjection");
        if (mapJ != null) {
            bxd.g.c.a aVar2 = new bxd.g.c.a();
            Integer numI2 = via.i(mapJ, "stdevFactor");
            Integer numI3 = via.i(mapJ, "enforcementPercentage");
            Integer numI4 = via.i(mapJ, "minimumHosts");
            Integer numI5 = via.i(mapJ, "requestVolume");
            if (numI2 != null) {
                aVar2.e(numI2);
            }
            if (numI3 != null) {
                aVar2.b(numI3);
            }
            if (numI4 != null) {
                aVar2.c(numI4);
            }
            if (numI5 != null) {
                aVar2.d(numI5);
            }
            aVar.h(aVar2.a());
        }
        Map<String, ?> mapJ2 = via.j(map, "failurePercentageEjection");
        if (mapJ2 != null) {
            bxd.g.b.a aVar3 = new bxd.g.b.a();
            Integer numI6 = via.i(mapJ2, "threshold");
            Integer numI7 = via.i(mapJ2, "enforcementPercentage");
            Integer numI8 = via.i(mapJ2, "minimumHosts");
            Integer numI9 = via.i(mapJ2, "requestVolume");
            if (numI6 != null) {
                aVar3.e(numI6);
            }
            if (numI7 != null) {
                aVar3.b(numI7);
            }
            if (numI8 != null) {
                aVar3.c(numI8);
            }
            if (numI9 != null) {
                aVar3.d(numI9);
            }
            aVar.d(aVar3.a());
        }
        kpc.c cVarR = si8.r(via.f(map, "childPolicy"));
        if (cVarR.d() == null) {
            aVar.c(cVarR.c());
            return kpc.c.a(aVar.a());
        }
        return kpc.c.b(Status.s.r("Failed to parse child in outlier_detection_experimental: " + map).q(cVarR.d().d()));
    }
}
