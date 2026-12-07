package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class juq extends oqq {
    public juq() {
        this.a.add(zzbv.FOR_IN);
        this.a.add(zzbv.FOR_IN_CONST);
        this.a.add(zzbv.FOR_IN_LET);
        this.a.add(zzbv.FOR_LET);
        this.a.add(zzbv.FOR_OF);
        this.a.add(zzbv.FOR_OF_CONST);
        this.a.add(zzbv.FOR_OF_LET);
        this.a.add(zzbv.WHILE);
    }

    public static ioq c(avq avqVar, ioq ioqVar, ioq ioqVar2) {
        return d(avqVar, ioqVar.zzh(), ioqVar2);
    }

    public static ioq d(avq avqVar, Iterator<ioq> it, ioq ioqVar) {
        if (it != null) {
            while (it.hasNext()) {
                ioq ioqVarA = avqVar.a(it.next()).a((tkq) ioqVar);
                if (ioqVarA instanceof nmq) {
                    nmq nmqVar = (nmq) ioqVarA;
                    if ("break".equals(nmqVar.c())) {
                        return ioq.P;
                    }
                    if ("return".equals(nmqVar.c())) {
                        return nmqVar;
                    }
                }
            }
        }
        return ioq.P;
    }

    public static ioq e(avq avqVar, ioq ioqVar, ioq ioqVar2) {
        if (ioqVar instanceof Iterable) {
            return d(avqVar, ((Iterable) ioqVar).iterator(), ioqVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.oqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        switch (vuq.a[hlr.c(str).ordinal()]) {
            case 1:
                hlr.f(zzbv.FOR_IN, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return c(new qvq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 2:
                hlr.f(zzbv.FOR_IN_CONST, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return c(new puq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 3:
                hlr.f(zzbv.FOR_IN_LET, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return c(new gvq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 4:
                hlr.f(zzbv.FOR_LET, 4, list);
                ioq ioqVarB = krrVar.b(list.get(0));
                if (!(ioqVarB instanceof tkq)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                tkq tkqVar = (tkq) ioqVarB;
                ioq ioqVar = list.get(1);
                ioq ioqVar2 = list.get(2);
                ioq ioqVarB2 = krrVar.b(list.get(3));
                krr krrVarD = krrVar.d();
                for (int i = 0; i < tkqVar.g(); i++) {
                    String strZzf = tkqVar.d(i).zzf();
                    krrVarD.h(strZzf, krrVar.c(strZzf));
                }
                while (krrVar.b(ioqVar).zzd().booleanValue()) {
                    ioq ioqVarA = krrVar.a((tkq) ioqVarB2);
                    if (ioqVarA instanceof nmq) {
                        nmq nmqVar = (nmq) ioqVarA;
                        if ("break".equals(nmqVar.c())) {
                            return ioq.P;
                        }
                        if ("return".equals(nmqVar.c())) {
                            return nmqVar;
                        }
                    }
                    krr krrVarD2 = krrVar.d();
                    for (int i2 = 0; i2 < tkqVar.g(); i2++) {
                        String strZzf2 = tkqVar.d(i2).zzf();
                        krrVarD2.h(strZzf2, krrVarD.c(strZzf2));
                    }
                    krrVarD2.b(ioqVar2);
                    krrVarD = krrVarD2;
                }
                return ioq.P;
            case 5:
                hlr.f(zzbv.FOR_OF, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return e(new qvq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 6:
                hlr.f(zzbv.FOR_OF_CONST, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return e(new puq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 7:
                hlr.f(zzbv.FOR_OF_LET, 3, list);
                if (!(list.get(0) instanceof woq)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return e(new gvq(krrVar, list.get(0).zzf()), krrVar.b(list.get(1)), krrVar.b(list.get(2)));
            case 8:
                hlr.f(zzbv.WHILE, 4, list);
                ioq ioqVar3 = list.get(0);
                ioq ioqVar4 = list.get(1);
                ioq ioqVar5 = list.get(2);
                ioq ioqVarB3 = krrVar.b(list.get(3));
                if (krrVar.b(ioqVar5).zzd().booleanValue()) {
                    ioq ioqVarA2 = krrVar.a((tkq) ioqVarB3);
                    if (ioqVarA2 instanceof nmq) {
                        nmq nmqVar2 = (nmq) ioqVarA2;
                        if (!"break".equals(nmqVar2.c())) {
                            if ("return".equals(nmqVar2.c())) {
                                return nmqVar2;
                            }
                            while (krrVar.b(ioqVar3).zzd().booleanValue()) {
                                ioq ioqVarA3 = krrVar.a((tkq) ioqVarB3);
                                if (ioqVarA3 instanceof nmq) {
                                    nmq nmqVar3 = (nmq) ioqVarA3;
                                    if (!"break".equals(nmqVar3.c())) {
                                        if ("return".equals(nmqVar3.c())) {
                                            return nmqVar3;
                                        }
                                    }
                                }
                                krrVar.b(ioqVar4);
                            }
                        }
                    } else {
                        while (krrVar.b(ioqVar3).zzd().booleanValue()) {
                        }
                    }
                }
                return ioq.P;
            default:
                return super.a(str);
        }
    }
}
