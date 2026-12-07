package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class dls extends coq {
    public final jjq j;

    public dls(jjq jjqVar) {
        this.j = jjqVar;
    }

    @Override // com.oplus.aiunit.vision.coq, com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        str.getClass();
        switch (str) {
            case "getEventName":
                hlr.g("getEventName", 0, list);
                return new woq(this.j.d().e());
            case "getTimestamp":
                hlr.g("getTimestamp", 0, list);
                return new dmq(Double.valueOf(this.j.d().a()));
            case "getParamValue":
                hlr.g("getParamValue", 1, list);
                return com.google.android.gms.internal.measurement.t1.b(this.j.d().b(krrVar.b(list.get(0)).zzf()));
            case "getParams":
                hlr.g("getParams", 0, list);
                Map<String, Object> mapG = this.j.d().g();
                coq coqVar = new coq();
                for (String str2 : mapG.keySet()) {
                    coqVar.b(str2, com.google.android.gms.internal.measurement.t1.b(mapG.get(str2)));
                }
                return coqVar;
            case "setParamValue":
                hlr.g("setParamValue", 2, list);
                String strZzf = krrVar.b(list.get(0)).zzf();
                ioq ioqVarB = krrVar.b(list.get(1));
                this.j.d().d(strZzf, hlr.d(ioqVarB));
                return ioqVarB;
            case "setEventName":
                hlr.g("setEventName", 1, list);
                ioq ioqVarB2 = krrVar.b(list.get(0));
                if (ioq.P.equals(ioqVarB2) || ioq.S.equals(ioqVarB2)) {
                    throw new IllegalArgumentException("Illegal event name");
                }
                this.j.d().f(ioqVarB2.zzf());
                return new woq(ioqVarB2.zzf());
            default:
                return super.a(str, krrVar, list);
        }
    }
}
