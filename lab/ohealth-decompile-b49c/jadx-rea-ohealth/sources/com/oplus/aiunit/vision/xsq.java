package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class xsq extends oqq {
    public xsq() {
        this.a.add(zzbv.APPLY);
        this.a.add(zzbv.BLOCK);
        this.a.add(zzbv.BREAK);
        this.a.add(zzbv.CASE);
        this.a.add(zzbv.DEFAULT);
        this.a.add(zzbv.CONTINUE);
        this.a.add(zzbv.DEFINE_FUNCTION);
        this.a.add(zzbv.FN);
        this.a.add(zzbv.IF);
        this.a.add(zzbv.QUOTE);
        this.a.add(zzbv.RETURN);
        this.a.add(zzbv.SWITCH);
        this.a.add(zzbv.TERNARY);
    }

    public static ioq c(krr krrVar, List<ioq> list) {
        hlr.j(zzbv.FN, 2, list);
        ioq ioqVarB = krrVar.b(list.get(0));
        ioq ioqVarB2 = krrVar.b(list.get(1));
        if (!(ioqVarB2 instanceof tkq)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", ioqVarB2.getClass().getCanonicalName()));
        }
        List<ioq> listM = ((tkq) ioqVarB2).m();
        List<ioq> arrayList = new ArrayList<>();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new poq(ioqVarB.zzf(), listM, arrayList, krrVar);
    }

    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        int i = 0;
        switch (otq.a[hlr.c(str).ordinal()]) {
            case 1:
                hlr.f(zzbv.APPLY, 3, list);
                ioq ioqVarB = krrVar.b(list.get(0));
                String strZzf = krrVar.b(list.get(1)).zzf();
                ioq ioqVarB2 = krrVar.b(list.get(2));
                if (!(ioqVarB2 instanceof tkq)) {
                    throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", ioqVarB2.getClass().getCanonicalName()));
                }
                if (strZzf.isEmpty()) {
                    throw new IllegalArgumentException("Function name for apply is undefined");
                }
                return ioqVarB.a(strZzf, krrVar, ((tkq) ioqVarB2).m());
            case 2:
                return krrVar.d().a(new tkq(list));
            case 3:
                hlr.f(zzbv.BREAK, 0, list);
                return ioq.U;
            case 4:
            case 5:
                if (!list.isEmpty()) {
                    ioq ioqVarB3 = krrVar.b(list.get(0));
                    if (ioqVarB3 instanceof tkq) {
                        return krrVar.a((tkq) ioqVarB3);
                    }
                }
                return ioq.P;
            case 6:
                hlr.f(zzbv.BREAK, 0, list);
                return ioq.T;
            case 7:
                hlr.j(zzbv.DEFINE_FUNCTION, 2, list);
                poq poqVar = (poq) c(krrVar, list);
                if (poqVar.d() == null) {
                    krrVar.h("", poqVar);
                    return poqVar;
                }
                krrVar.h(poqVar.d(), poqVar);
                return poqVar;
            case 8:
                return c(krrVar, list);
            case 9:
                hlr.j(zzbv.IF, 2, list);
                ioq ioqVarB4 = krrVar.b(list.get(0));
                ioq ioqVarB5 = krrVar.b(list.get(1));
                ioq ioqVarB6 = list.size() > 2 ? krrVar.b(list.get(2)) : null;
                ioq ioqVar = ioq.P;
                ioq ioqVarA = ioqVarB4.zzd().booleanValue() ? krrVar.a((tkq) ioqVarB5) : ioqVarB6 != null ? krrVar.a((tkq) ioqVarB6) : ioqVar;
                return ioqVarA instanceof nmq ? ioqVarA : ioqVar;
            case 10:
                return new tkq(list);
            case 11:
                if (list.isEmpty()) {
                    return ioq.V;
                }
                hlr.f(zzbv.RETURN, 1, list);
                return new nmq("return", krrVar.b(list.get(0)));
            case 12:
                hlr.f(zzbv.SWITCH, 3, list);
                ioq ioqVarB7 = krrVar.b(list.get(0));
                ioq ioqVarB8 = krrVar.b(list.get(1));
                ioq ioqVarB9 = krrVar.b(list.get(2));
                if (!(ioqVarB8 instanceof tkq)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(ioqVarB9 instanceof tkq)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                tkq tkqVar = (tkq) ioqVarB8;
                tkq tkqVar2 = (tkq) ioqVarB9;
                boolean z = false;
                while (true) {
                    if (i < tkqVar.g()) {
                        if (z || ioqVarB7.equals(krrVar.b(tkqVar.d(i)))) {
                            ioq ioqVarB10 = krrVar.b(tkqVar2.d(i));
                            if (!(ioqVarB10 instanceof nmq)) {
                                z = true;
                            } else if (!((nmq) ioqVarB10).c().equals("break")) {
                                return ioqVarB10;
                            }
                        }
                        i++;
                    } else if (tkqVar.g() + 1 == tkqVar2.g()) {
                        ioq ioqVarB11 = krrVar.b(tkqVar2.d(tkqVar.g()));
                        if (ioqVarB11 instanceof nmq) {
                            String strC = ((nmq) ioqVarB11).c();
                            if (strC.equals("return") || strC.equals("continue")) {
                                return ioqVarB11;
                            }
                        }
                    }
                }
                return ioq.P;
            case 13:
                hlr.f(zzbv.TERNARY, 3, list);
                return krrVar.b(list.get(0)).zzd().booleanValue() ? krrVar.b(list.get(1)) : krrVar.b(list.get(2));
            default:
                return super.a(str);
        }
    }
}
