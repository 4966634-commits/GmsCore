package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.zzbv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class hlr {
    public static double a(double d) {
        if (Double.isNaN(d)) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (Double.isInfinite(d) || d == AudioStats.AUDIO_AMPLITUDE_NONE || d == -0.0d) {
            return d;
        }
        return (d > AudioStats.AUDIO_AMPLITUDE_NONE ? 1 : -1) * Math.floor(Math.abs(d));
    }

    public static int b(krr krrVar) {
        int i = i(krrVar.c("runtime.counter").zze().doubleValue() + 1.0d);
        if (i > 1000000) {
            throw new IllegalStateException("Instructions allowed exceeded");
        }
        krrVar.h("runtime.counter", new dmq(Double.valueOf(i)));
        return i;
    }

    public static zzbv c(String str) {
        zzbv zzbvVarZza = (str == null || str.isEmpty()) ? null : zzbv.zza(Integer.parseInt(str));
        if (zzbvVarZza != null) {
            return zzbvVarZza;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    public static Object d(ioq ioqVar) {
        if (ioq.S.equals(ioqVar)) {
            return null;
        }
        if (ioq.P.equals(ioqVar)) {
            return "";
        }
        if (ioqVar instanceof coq) {
            return e((coq) ioqVar);
        }
        if (!(ioqVar instanceof tkq)) {
            return !ioqVar.zze().isNaN() ? ioqVar.zze() : ioqVar.zzf();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ioq> it = ((tkq) ioqVar).iterator();
        while (it.hasNext()) {
            Object objD = d(it.next());
            if (objD != null) {
                arrayList.add(objD);
            }
        }
        return arrayList;
    }

    public static Map<String, Object> e(coq coqVar) {
        HashMap map = new HashMap();
        for (String str : coqVar.c()) {
            Object objD = d(coqVar.zza(str));
            if (objD != null) {
                map.put(str, objD);
            }
        }
        return map;
    }

    public static void f(zzbv zzbvVar, int i, List<ioq> list) {
        g(zzbvVar.name(), i, list);
    }

    public static void g(String str, int i, List<ioq> list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean h(ioq ioqVar, ioq ioqVar2) {
        if (!ioqVar.getClass().equals(ioqVar2.getClass())) {
            return false;
        }
        if ((ioqVar instanceof jqq) || (ioqVar instanceof vnq)) {
            return true;
        }
        if (!(ioqVar instanceof dmq)) {
            return ioqVar instanceof woq ? ioqVar.zzf().equals(ioqVar2.zzf()) : ioqVar instanceof llq ? ioqVar.zzd().equals(ioqVar2.zzd()) : ioqVar == ioqVar2;
        }
        if (Double.isNaN(ioqVar.zze().doubleValue()) || Double.isNaN(ioqVar2.zze().doubleValue())) {
            return false;
        }
        return ioqVar.zze().equals(ioqVar2.zze());
    }

    public static int i(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 0;
        }
        return (int) (((d > AudioStats.AUDIO_AMPLITUDE_NONE ? 1 : -1) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static void j(zzbv zzbvVar, int i, List<ioq> list) {
        k(zzbvVar.name(), i, list);
    }

    public static void k(String str, int i, List<ioq> list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    public static boolean l(ioq ioqVar) {
        if (ioqVar == null) {
            return false;
        }
        Double dZze = ioqVar.zze();
        return !dZze.isNaN() && dZze.doubleValue() >= AudioStats.AUDIO_AMPLITUDE_NONE && dZze.equals(Double.valueOf(Math.floor(dZze.doubleValue())));
    }

    public static long m(double d) {
        return i(d) & 4294967295L;
    }

    public static void n(String str, int i, List<ioq> list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }
}
