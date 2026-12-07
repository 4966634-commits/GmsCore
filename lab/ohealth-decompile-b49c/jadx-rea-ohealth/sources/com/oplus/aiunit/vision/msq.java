package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.zzbv;
import java.util.List;

/* loaded from: classes3.dex */
public final class msq extends oqq {
    public msq() {
        this.a.add(zzbv.EQUALS);
        this.a.add(zzbv.GREATER_THAN);
        this.a.add(zzbv.GREATER_THAN_EQUALS);
        this.a.add(zzbv.IDENTITY_EQUALS);
        this.a.add(zzbv.IDENTITY_NOT_EQUALS);
        this.a.add(zzbv.LESS_THAN);
        this.a.add(zzbv.LESS_THAN_EQUALS);
        this.a.add(zzbv.NOT_EQUALS);
    }

    public static boolean c(ioq ioqVar, ioq ioqVar2) {
        ioq dmqVar;
        ioq dmqVar2;
        while (!ioqVar.getClass().equals(ioqVar2.getClass())) {
            if (((ioqVar instanceof jqq) || (ioqVar instanceof vnq)) && ((ioqVar2 instanceof jqq) || (ioqVar2 instanceof vnq))) {
                return true;
            }
            boolean z = ioqVar instanceof dmq;
            if (z && (ioqVar2 instanceof woq)) {
                dmqVar2 = new dmq(ioqVar2.zze());
            } else {
                boolean z2 = ioqVar instanceof woq;
                if (z2 && (ioqVar2 instanceof dmq)) {
                    dmqVar = new dmq(ioqVar.zze());
                } else if (ioqVar instanceof llq) {
                    dmqVar = new dmq(ioqVar.zze());
                } else if (ioqVar2 instanceof llq) {
                    dmqVar2 = new dmq(ioqVar2.zze());
                } else if ((z2 || z) && (ioqVar2 instanceof ymq)) {
                    dmqVar2 = new woq(ioqVar2.zzf());
                } else {
                    if (!(ioqVar instanceof ymq) || (!(ioqVar2 instanceof woq) && !(ioqVar2 instanceof dmq))) {
                        return false;
                    }
                    dmqVar = new woq(ioqVar.zzf());
                }
                ioqVar = dmqVar;
            }
            ioqVar2 = dmqVar2;
        }
        if ((ioqVar instanceof jqq) || (ioqVar instanceof vnq)) {
            return true;
        }
        return ioqVar instanceof dmq ? (Double.isNaN(ioqVar.zze().doubleValue()) || Double.isNaN(ioqVar2.zze().doubleValue()) || ioqVar.zze().doubleValue() != ioqVar2.zze().doubleValue()) ? false : true : ioqVar instanceof woq ? ioqVar.zzf().equals(ioqVar2.zzf()) : ioqVar instanceof llq ? ioqVar.zzd().equals(ioqVar2.zzd()) : ioqVar == ioqVar2;
    }

    public static boolean d(ioq ioqVar, ioq ioqVar2) {
        if (ioqVar instanceof ymq) {
            ioqVar = new woq(ioqVar.zzf());
        }
        if (ioqVar2 instanceof ymq) {
            ioqVar2 = new woq(ioqVar2.zzf());
        }
        if ((ioqVar instanceof woq) && (ioqVar2 instanceof woq)) {
            return ioqVar.zzf().compareTo(ioqVar2.zzf()) < 0;
        }
        double dDoubleValue = ioqVar.zze().doubleValue();
        double dDoubleValue2 = ioqVar2.zze().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == AudioStats.AUDIO_AMPLITUDE_NONE && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == AudioStats.AUDIO_AMPLITUDE_NONE) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean e(ioq ioqVar, ioq ioqVar2) {
        if (ioqVar instanceof ymq) {
            ioqVar = new woq(ioqVar.zzf());
        }
        if (ioqVar2 instanceof ymq) {
            ioqVar2 = new woq(ioqVar2.zzf());
        }
        return (((ioqVar instanceof woq) && (ioqVar2 instanceof woq)) || !(Double.isNaN(ioqVar.zze().doubleValue()) || Double.isNaN(ioqVar2.zze().doubleValue()))) && !d(ioqVar2, ioqVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    @Override // com.oplus.aiunit.vision.oqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ioq b(String str, krr krrVar, List<ioq> list) {
        boolean zC;
        boolean zH;
        hlr.f(hlr.c(str), 2, list);
        ioq ioqVarB = krrVar.b(list.get(0));
        ioq ioqVarB2 = krrVar.b(list.get(1));
        switch (ctq.a[hlr.c(str).ordinal()]) {
            case 1:
                zC = c(ioqVarB, ioqVarB2);
                return !zC ? ioq.a0 : ioq.b0;
            case 2:
                zC = d(ioqVarB2, ioqVarB);
                if (!zC) {
                }
                break;
            case 3:
                zC = e(ioqVarB2, ioqVarB);
                if (!zC) {
                }
                break;
            case 4:
                zC = hlr.h(ioqVarB, ioqVarB2);
                if (!zC) {
                }
                break;
            case 5:
                zH = hlr.h(ioqVarB, ioqVarB2);
                zC = !zH;
                if (!zC) {
                }
                break;
            case 6:
                zC = d(ioqVarB, ioqVarB2);
                if (!zC) {
                }
                break;
            case 7:
                zC = e(ioqVarB, ioqVarB2);
                if (!zC) {
                }
                break;
            case 8:
                zH = c(ioqVarB, ioqVarB2);
                zC = !zH;
                if (!zC) {
                }
                break;
            default:
                return super.a(str);
        }
    }
}
