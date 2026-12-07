package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.internal.measurement.zzbv;
import java.util.Iterator;
import java.util.List;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes3.dex */
public final class lwq extends oqq {
    public lwq() {
        this.a.add(zzbv.ASSIGN);
        this.a.add(zzbv.CONST);
        this.a.add(zzbv.CREATE_ARRAY);
        this.a.add(zzbv.CREATE_OBJECT);
        this.a.add(zzbv.EXPRESSION_LIST);
        this.a.add(zzbv.GET);
        this.a.add(zzbv.GET_INDEX);
        this.a.add(zzbv.GET_PROPERTY);
        this.a.add(zzbv.NULL);
        this.a.add(zzbv.SET_PROPERTY);
        this.a.add(zzbv.TYPEOF);
        this.a.add(zzbv.UNDEFINED);
        this.a.add(zzbv.VAR);
    }

    @Override // com.oplus.aiunit.vision.oqq
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        String str2;
        int i = 0;
        switch (hwq.a[hlr.c(str).ordinal()]) {
            case 1:
                hlr.f(zzbv.ASSIGN, 2, list);
                ioq ioqVarB = krrVar.b(list.get(0));
                if (!(ioqVarB instanceof woq)) {
                    throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", ioqVarB.getClass().getCanonicalName()));
                }
                if (!krrVar.g(ioqVarB.zzf())) {
                    throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", ioqVarB.zzf()));
                }
                ioq ioqVarB2 = krrVar.b(list.get(1));
                krrVar.h(ioqVarB.zzf(), ioqVarB2);
                return ioqVarB2;
            case 2:
                hlr.j(zzbv.CONST, 2, list);
                if (list.size() % 2 != 0) {
                    throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
                }
                while (i < list.size() - 1) {
                    ioq ioqVarB3 = krrVar.b(list.get(i));
                    if (!(ioqVarB3 instanceof woq)) {
                        throw new IllegalArgumentException(String.format("Expected string for const name. got %s", ioqVarB3.getClass().getCanonicalName()));
                    }
                    krrVar.f(ioqVarB3.zzf(), krrVar.b(list.get(i + 1)));
                    i += 2;
                }
                return ioq.P;
            case 3:
                if (list.isEmpty()) {
                    return new tkq();
                }
                tkq tkqVar = new tkq();
                Iterator<ioq> it = list.iterator();
                while (it.hasNext()) {
                    ioq ioqVarB4 = krrVar.b(it.next());
                    if (ioqVarB4 instanceof nmq) {
                        throw new IllegalStateException("Failed to evaluate array element");
                    }
                    tkqVar.j(i, ioqVarB4);
                    i++;
                }
                return tkqVar;
            case 4:
                if (list.isEmpty()) {
                    return new coq();
                }
                if (list.size() % 2 != 0) {
                    throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
                }
                coq coqVar = new coq();
                while (i < list.size() - 1) {
                    ioq ioqVarB5 = krrVar.b(list.get(i));
                    ioq ioqVarB6 = krrVar.b(list.get(i + 1));
                    if ((ioqVarB5 instanceof nmq) || (ioqVarB6 instanceof nmq)) {
                        throw new IllegalStateException("Failed to evaluate map entry");
                    }
                    coqVar.b(ioqVarB5.zzf(), ioqVarB6);
                    i += 2;
                }
                return coqVar;
            case 5:
                hlr.j(zzbv.EXPRESSION_LIST, 1, list);
                ioq ioqVarB7 = ioq.P;
                while (i < list.size()) {
                    ioqVarB7 = krrVar.b(list.get(i));
                    if (ioqVarB7 instanceof nmq) {
                        throw new IllegalStateException("ControlValue cannot be in an expression list");
                    }
                    i++;
                }
                return ioqVarB7;
            case 6:
                hlr.f(zzbv.GET, 1, list);
                ioq ioqVarB8 = krrVar.b(list.get(0));
                if (ioqVarB8 instanceof woq) {
                    return krrVar.c(ioqVarB8.zzf());
                }
                throw new IllegalArgumentException(String.format("Expected string for get var. got %s", ioqVarB8.getClass().getCanonicalName()));
            case 7:
            case 8:
                hlr.f(zzbv.GET_PROPERTY, 2, list);
                ioq ioqVarB9 = krrVar.b(list.get(0));
                ioq ioqVarB10 = krrVar.b(list.get(1));
                if ((ioqVarB9 instanceof tkq) && hlr.l(ioqVarB10)) {
                    return ((tkq) ioqVarB9).d(ioqVarB10.zze().intValue());
                }
                if (ioqVarB9 instanceof ymq) {
                    return ((ymq) ioqVarB9).zza(ioqVarB10.zzf());
                }
                if (ioqVarB9 instanceof woq) {
                    if (Name.LENGTH.equals(ioqVarB10.zzf())) {
                        return new dmq(Double.valueOf(ioqVarB9.zzf().length()));
                    }
                    if (hlr.l(ioqVarB10) && ioqVarB10.zze().doubleValue() < ioqVarB9.zzf().length()) {
                        return new woq(String.valueOf(ioqVarB9.zzf().charAt(ioqVarB10.zze().intValue())));
                    }
                }
                return ioq.P;
            case 9:
                hlr.f(zzbv.NULL, 0, list);
                return ioq.S;
            case 10:
                hlr.f(zzbv.SET_PROPERTY, 3, list);
                ioq ioqVarB11 = krrVar.b(list.get(0));
                ioq ioqVarB12 = krrVar.b(list.get(1));
                ioq ioqVarB13 = krrVar.b(list.get(2));
                if (ioqVarB11 == ioq.P || ioqVarB11 == ioq.S) {
                    throw new IllegalStateException(String.format("Can't set property %s of %s", ioqVarB12.zzf(), ioqVarB11.zzf()));
                }
                if ((ioqVarB11 instanceof tkq) && (ioqVarB12 instanceof dmq)) {
                    ((tkq) ioqVarB11).j(ioqVarB12.zze().intValue(), ioqVarB13);
                    return ioqVarB13;
                }
                if (ioqVarB11 instanceof ymq) {
                    ((ymq) ioqVarB11).b(ioqVarB12.zzf(), ioqVarB13);
                }
                return ioqVarB13;
            case 11:
                hlr.f(zzbv.TYPEOF, 1, list);
                ioq ioqVarB14 = krrVar.b(list.get(0));
                if (ioqVarB14 instanceof jqq) {
                    str2 = "undefined";
                } else if (ioqVarB14 instanceof llq) {
                    str2 = TypedValues.Custom.S_BOOLEAN;
                } else if (ioqVarB14 instanceof dmq) {
                    str2 = "number";
                } else if (ioqVarB14 instanceof woq) {
                    str2 = TypedValues.Custom.S_STRING;
                } else if (ioqVarB14 instanceof poq) {
                    str2 = "function";
                } else {
                    if ((ioqVarB14 instanceof epq) || (ioqVarB14 instanceof nmq)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", ioqVarB14));
                    }
                    str2 = "object";
                }
                return new woq(str2);
            case 12:
                hlr.f(zzbv.UNDEFINED, 0, list);
                return ioq.P;
            case 13:
                hlr.j(zzbv.VAR, 1, list);
                Iterator<ioq> it2 = list.iterator();
                while (it2.hasNext()) {
                    ioq ioqVarB15 = krrVar.b(it2.next());
                    if (!(ioqVarB15 instanceof woq)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", ioqVarB15.getClass().getCanonicalName()));
                    }
                    krrVar.e(ioqVarB15.zzf(), ioq.P);
                }
                return ioq.P;
            default:
                return super.a(str);
        }
    }
}
