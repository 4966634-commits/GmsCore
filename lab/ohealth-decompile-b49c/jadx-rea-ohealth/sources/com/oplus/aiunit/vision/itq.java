package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class itq {
    public static tkq a(tkq tkqVar, krr krrVar, gnq gnqVar) {
        return b(tkqVar, krrVar, gnqVar, null, null);
    }

    public static tkq b(tkq tkqVar, krr krrVar, gnq gnqVar, Boolean bool, Boolean bool2) {
        tkq tkqVar2 = new tkq();
        Iterator<Integer> itL = tkqVar.l();
        while (itL.hasNext()) {
            int iIntValue = itL.next().intValue();
            if (tkqVar.k(iIntValue)) {
                ioq ioqVarC = gnqVar.c(krrVar, Arrays.asList(tkqVar.d(iIntValue), new dmq(Double.valueOf(iIntValue)), tkqVar));
                if (ioqVarC.zzd().equals(bool)) {
                    break;
                }
                if (bool2 == null || ioqVarC.zzd().equals(bool2)) {
                    tkqVar2.j(iIntValue, ioqVarC);
                }
            }
        }
        return tkqVar2;
    }

    public static ioq c(tkq tkqVar, krr krrVar, List<ioq> list, boolean z) {
        ioq ioqVarC;
        hlr.k("reduce", 1, list);
        hlr.n("reduce", 2, list);
        ioq ioqVarB = krrVar.b(list.get(0));
        if (!(ioqVarB instanceof gnq)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            ioqVarC = krrVar.b(list.get(1));
            if (ioqVarC instanceof nmq) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (tkqVar.g() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            ioqVarC = null;
        }
        gnq gnqVar = (gnq) ioqVarB;
        int iG = tkqVar.g();
        int i = z ? 0 : iG - 1;
        int i2 = z ? iG - 1 : 0;
        int i3 = z ? 1 : -1;
        if (ioqVarC == null) {
            ioqVarC = tkqVar.d(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (tkqVar.k(i)) {
                ioqVarC = gnqVar.c(krrVar, Arrays.asList(ioqVarC, tkqVar.d(i), new dmq(Double.valueOf(i)), tkqVar));
                if (ioqVarC instanceof nmq) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return ioqVarC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ioq d(String str, tkq tkqVar, krr krrVar, List<ioq> list) {
        String str2;
        char c;
        double d;
        String strZzf;
        gnq gnqVar;
        krr krrVar2;
        Double d2;
        double dA;
        str.getClass();
        Double dValueOf = Double.valueOf(-1.0d);
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                if (str.equals(str2)) {
                    c = 0;
                    break;
                } else {
                    c = 65535;
                    break;
                }
            case -1354795244:
                if (str.equals("concat")) {
                    str2 = "toString";
                    c = 1;
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c = 2;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    str2 = "toString";
                    c = 3;
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -895859076:
                if (str.equals("splice")) {
                    c = 4;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    c = 5;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c = 6;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    c = 7;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 107868:
                if (str.equals("map")) {
                    c = '\b';
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 111185:
                if (str.equals("pop")) {
                    c = '\t';
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 3267882:
                if (str.equals("join")) {
                    c = '\n';
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 3452698:
                if (str.equals("push")) {
                    c = 11;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 3536116:
                if (str.equals("some")) {
                    c = '\f';
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 3536286:
                if (str.equals(DBIndicatorStat.SORT)) {
                    c = '\r';
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 96891675:
                if (str.equals("every")) {
                    c = 14;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 109407362:
                if (str.equals("shift")) {
                    c = 15;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c = 16;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    c = 17;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    c = 18;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    c = 19;
                    str2 = "toString";
                    break;
                }
                str2 = "toString";
                c = 65535;
                break;
            default:
                str2 = "toString";
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                hlr.g(str2, 0, list);
                return new woq(tkqVar.toString());
            case 1:
                tkq tkqVar2 = (tkq) tkqVar.zzc();
                if (!list.isEmpty()) {
                    Iterator<ioq> it = list.iterator();
                    while (it.hasNext()) {
                        ioq ioqVarB = krrVar.b(it.next());
                        if (ioqVarB instanceof nmq) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        int iG = tkqVar2.g();
                        if (ioqVarB instanceof tkq) {
                            tkq tkqVar3 = (tkq) ioqVarB;
                            Iterator<Integer> itL = tkqVar3.l();
                            while (itL.hasNext()) {
                                Integer next = itL.next();
                                tkqVar2.j(next.intValue() + iG, tkqVar3.d(next.intValue()));
                            }
                        } else {
                            tkqVar2.j(iG, ioqVarB);
                        }
                    }
                }
                return tkqVar2;
            case 2:
                hlr.g("filter", 1, list);
                ioq ioqVarB2 = krrVar.b(list.get(0));
                if (!(ioqVarB2 instanceof poq)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (tkqVar.c() == 0) {
                    return new tkq();
                }
                tkq tkqVar4 = (tkq) tkqVar.zzc();
                tkq tkqVarB = b(tkqVar, krrVar, (poq) ioqVarB2, null, Boolean.TRUE);
                tkq tkqVar5 = new tkq();
                Iterator<Integer> itL2 = tkqVarB.l();
                while (itL2.hasNext()) {
                    tkqVar5.f(tkqVar4.d(itL2.next().intValue()));
                }
                return tkqVar5;
            case 3:
                return c(tkqVar, krrVar, list, true);
            case 4:
                if (list.isEmpty()) {
                    return new tkq();
                }
                int iA = (int) hlr.a(krrVar.b(list.get(0)).zze().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + tkqVar.g());
                } else if (iA > tkqVar.g()) {
                    iA = tkqVar.g();
                }
                int iG2 = tkqVar.g();
                tkq tkqVar6 = new tkq();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) hlr.a(krrVar.b(list.get(1)).zze().doubleValue()));
                    if (iMax > 0) {
                        for (int i = iA; i < Math.min(iG2, iA + iMax); i++) {
                            tkqVar6.f(tkqVar.d(iA));
                            tkqVar.i(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i2 = 2; i2 < list.size(); i2++) {
                            ioq ioqVarB3 = krrVar.b(list.get(i2));
                            if (ioqVarB3 instanceof nmq) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            tkqVar.e((iA + i2) - 2, ioqVarB3);
                        }
                    }
                } else {
                    while (iA < iG2) {
                        tkqVar6.f(tkqVar.d(iA));
                        tkqVar.j(iA, null);
                        iA++;
                    }
                }
                return tkqVar6;
            case 5:
                hlr.g("forEach", 1, list);
                ioq ioqVarB4 = krrVar.b(list.get(0));
                if (!(ioqVarB4 instanceof poq)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (tkqVar.c() == 0) {
                    return ioq.P;
                }
                a(tkqVar, krrVar, (poq) ioqVarB4);
                return ioq.P;
            case 6:
                hlr.n("lastIndexOf", 2, list);
                ioq ioqVarB5 = ioq.P;
                if (!list.isEmpty()) {
                    ioqVarB5 = krrVar.b(list.get(0));
                }
                double dG = tkqVar.g() - 1;
                if (list.size() > 1) {
                    ioq ioqVarB6 = krrVar.b(list.get(1));
                    dG = Double.isNaN(ioqVarB6.zze().doubleValue()) ? tkqVar.g() - 1 : hlr.a(ioqVarB6.zze().doubleValue());
                    d = AudioStats.AUDIO_AMPLITUDE_NONE;
                    if (dG < AudioStats.AUDIO_AMPLITUDE_NONE) {
                        dG += tkqVar.g();
                    }
                } else {
                    d = AudioStats.AUDIO_AMPLITUDE_NONE;
                }
                if (dG < d) {
                    return new dmq(dValueOf);
                }
                for (int iMin = (int) Math.min(tkqVar.g(), dG); iMin >= 0; iMin--) {
                    if (tkqVar.k(iMin) && hlr.h(tkqVar.d(iMin), ioqVarB5)) {
                        return new dmq(Double.valueOf(iMin));
                    }
                }
                return new dmq(dValueOf);
            case 7:
                if (!list.isEmpty()) {
                    tkq tkqVar7 = new tkq();
                    Iterator<ioq> it2 = list.iterator();
                    while (it2.hasNext()) {
                        ioq ioqVarB7 = krrVar.b(it2.next());
                        if (ioqVarB7 instanceof nmq) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        tkqVar7.f(ioqVarB7);
                    }
                    int iG3 = tkqVar7.g();
                    Iterator<Integer> itL3 = tkqVar.l();
                    while (itL3.hasNext()) {
                        Integer next2 = itL3.next();
                        tkqVar7.j(next2.intValue() + iG3, tkqVar.d(next2.intValue()));
                    }
                    tkqVar.n();
                    Iterator<Integer> itL4 = tkqVar7.l();
                    while (itL4.hasNext()) {
                        Integer next3 = itL4.next();
                        tkqVar.j(next3.intValue(), tkqVar7.d(next3.intValue()));
                    }
                }
                return new dmq(Double.valueOf(tkqVar.g()));
            case '\b':
                hlr.g("map", 1, list);
                ioq ioqVarB8 = krrVar.b(list.get(0));
                if (ioqVarB8 instanceof poq) {
                    return tkqVar.g() == 0 ? new tkq() : a(tkqVar, krrVar, (poq) ioqVarB8);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case '\t':
                hlr.g("pop", 0, list);
                int iG4 = tkqVar.g();
                if (iG4 == 0) {
                    return ioq.P;
                }
                int i3 = iG4 - 1;
                ioq ioqVarD = tkqVar.d(i3);
                tkqVar.i(i3);
                return ioqVarD;
            case '\n':
                hlr.n("join", 1, list);
                if (tkqVar.g() == 0) {
                    return ioq.c0;
                }
                if (list.isEmpty()) {
                    strZzf = Consistents.CONTACT_DOS;
                } else {
                    ioq ioqVarB9 = krrVar.b(list.get(0));
                    strZzf = ((ioqVarB9 instanceof vnq) || (ioqVarB9 instanceof jqq)) ? "" : ioqVarB9.zzf();
                }
                return new woq(tkqVar.h(strZzf));
            case 11:
                if (!list.isEmpty()) {
                    Iterator<ioq> it3 = list.iterator();
                    while (it3.hasNext()) {
                        tkqVar.f(krrVar.b(it3.next()));
                    }
                }
                return new dmq(Double.valueOf(tkqVar.g()));
            case '\f':
                hlr.g("some", 1, list);
                ioq ioqVarB10 = krrVar.b(list.get(0));
                if (!(ioqVarB10 instanceof gnq)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (tkqVar.g() != 0) {
                    gnq gnqVar2 = (gnq) ioqVarB10;
                    Iterator<Integer> itL5 = tkqVar.l();
                    while (itL5.hasNext()) {
                        int iIntValue = itL5.next().intValue();
                        if (tkqVar.k(iIntValue) && gnqVar2.c(krrVar, Arrays.asList(tkqVar.d(iIntValue), new dmq(Double.valueOf(iIntValue)), tkqVar)).zzd().booleanValue()) {
                            return ioq.a0;
                        }
                    }
                }
                return ioq.b0;
            case '\r':
                hlr.n(DBIndicatorStat.SORT, 1, list);
                if (tkqVar.g() >= 2) {
                    List<ioq> listM = tkqVar.m();
                    if (list.isEmpty()) {
                        gnqVar = null;
                    } else {
                        ioq ioqVarB11 = krrVar.b(list.get(0));
                        if (!(ioqVarB11 instanceof gnq)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        gnqVar = (gnq) ioqVarB11;
                    }
                    Collections.sort(listM, new ztq(gnqVar, krrVar));
                    tkqVar.n();
                    Iterator<ioq> it4 = listM.iterator();
                    int i4 = 0;
                    while (it4.hasNext()) {
                        tkqVar.j(i4, it4.next());
                        i4++;
                    }
                }
                return tkqVar;
            case 14:
                hlr.g("every", 1, list);
                ioq ioqVarB12 = krrVar.b(list.get(0));
                if (ioqVarB12 instanceof poq) {
                    return (tkqVar.g() == 0 || b(tkqVar, krrVar, (poq) ioqVarB12, Boolean.FALSE, Boolean.TRUE).g() == tkqVar.g()) ? ioq.a0 : ioq.b0;
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 15:
                hlr.g("shift", 0, list);
                if (tkqVar.g() == 0) {
                    return ioq.P;
                }
                ioq ioqVarD2 = tkqVar.d(0);
                tkqVar.i(0);
                return ioqVarD2;
            case 16:
                hlr.n("slice", 2, list);
                if (list.isEmpty()) {
                    return tkqVar.zzc();
                }
                double dG2 = tkqVar.g();
                double dA2 = hlr.a(krrVar.b(list.get(0)).zze().doubleValue());
                double dMax = dA2 < AudioStats.AUDIO_AMPLITUDE_NONE ? Math.max(dA2 + dG2, AudioStats.AUDIO_AMPLITUDE_NONE) : Math.min(dA2, dG2);
                if (list.size() == 2) {
                    double dA3 = hlr.a(krrVar.b(list.get(1)).zze().doubleValue());
                    dG2 = dA3 < AudioStats.AUDIO_AMPLITUDE_NONE ? Math.max(dG2 + dA3, AudioStats.AUDIO_AMPLITUDE_NONE) : Math.min(dG2, dA3);
                }
                tkq tkqVar8 = new tkq();
                for (int i5 = (int) dMax; i5 < dG2; i5++) {
                    tkqVar8.f(tkqVar.d(i5));
                }
                return tkqVar8;
            case 17:
                return c(tkqVar, krrVar, list, false);
            case 18:
                hlr.g("reverse", 0, list);
                int iG5 = tkqVar.g();
                if (iG5 != 0) {
                    for (int i6 = 0; i6 < iG5 / 2; i6++) {
                        if (tkqVar.k(i6)) {
                            ioq ioqVarD3 = tkqVar.d(i6);
                            tkqVar.j(i6, null);
                            int i7 = (iG5 - 1) - i6;
                            if (tkqVar.k(i7)) {
                                tkqVar.j(i6, tkqVar.d(i7));
                            }
                            tkqVar.j(i7, ioqVarD3);
                        }
                    }
                }
                return tkqVar;
            case 19:
                hlr.n("indexOf", 2, list);
                ioq ioqVarB13 = ioq.P;
                if (list.isEmpty()) {
                    krrVar2 = krrVar;
                } else {
                    krrVar2 = krrVar;
                    ioqVarB13 = krrVar2.b(list.get(0));
                }
                if (list.size() > 1) {
                    dA = hlr.a(krrVar2.b(list.get(1)).zze().doubleValue());
                    if (dA >= tkqVar.g()) {
                        return new dmq(dValueOf);
                    }
                    d2 = dValueOf;
                    if (dA < AudioStats.AUDIO_AMPLITUDE_NONE) {
                        dA += tkqVar.g();
                    }
                } else {
                    d2 = dValueOf;
                    dA = 0.0d;
                }
                Iterator<Integer> itL6 = tkqVar.l();
                while (itL6.hasNext()) {
                    int iIntValue2 = itL6.next().intValue();
                    double d3 = iIntValue2;
                    if (d3 >= dA && hlr.h(tkqVar.d(iIntValue2), ioqVarB13)) {
                        return new dmq(Double.valueOf(d3));
                    }
                }
                return new dmq(d2);
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }
}
