package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes3.dex */
public final class zzjry {
    private final zzjrg zza;
    private zzjrg zzb;
    private List zzc;
    private List zzd;
    private Map zze;

    public zzjry(zzjrg zzjrgVar) {
        this.zza = zzjrgVar;
    }

    private final zzjrg zze() {
        return (zzjrg) zzg().get(0);
    }

    private final List zzf() {
        List list = this.zzd;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            zzjrg zzjrgVar = this.zza;
            arrayList.add(zzjrg.zza(d, zzjrgVar.zzd(), zzjrgVar.zze()));
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.zzd = listUnmodifiableList;
        return listUnmodifiableList;
    }

    private final List zzg() {
        List list = this.zzc;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(zzf());
        arrayList.add(this.zza);
        Collections.sort(arrayList, Comparator.comparing(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjrx
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzd((zzjrg) obj);
            }
        }, zzjrw.zza));
        this.zzc = arrayList;
        return arrayList;
    }

    private final Map zzh() {
        Map map = this.zze;
        if (map != null) {
            return map;
        }
        ArrayList arrayList = new ArrayList(zzf());
        arrayList.add(this.zza);
        HashMap map2 = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zzjrg zzjrgVar = (zzjrg) arrayList.get(i);
            double[] dArrZzf = zzjrz.zzf(zzjrgVar.zzf());
            map2.put(zzjrgVar, Double.valueOf(((Math.pow(Math.hypot(dArrZzf[1], dArrZzf[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(zzjsa.zze(zzjsa.zze(Math.toDegrees(Math.atan2(dArrZzf[2], dArrZzf[1]))) - 50.0d)))) - 0.5d));
        }
        this.zze = map2;
        return map2;
    }

    private final zzjrg zzi() {
        return (zzjrg) zzg().get(zzg().size() - 1);
    }

    private static boolean zzj(double d, double d2, double d3) {
        return d2 < d3 ? d2 <= d && d <= d3 : d2 <= d || d <= d3;
    }

    public final zzjrg zza() {
        zzjrg zzjrgVar = this.zzb;
        if (zzjrgVar != null) {
            return zzjrgVar;
        }
        double dZzc = zze().zzc();
        double dDoubleValue = ((Double) zzh().get(zze())).doubleValue();
        double dZzc2 = zzi().zzc();
        double dDoubleValue2 = ((Double) zzh().get(zzi())).doubleValue() - dDoubleValue;
        zzjrg zzjrgVar2 = this.zza;
        boolean zZzj = zzj(zzjrgVar2.zzc(), dZzc, dZzc2);
        double d = true != zZzj ? dZzc : dZzc2;
        double d2 = true != zZzj ? dZzc2 : dZzc;
        zzjrg zzjrgVar3 = (zzjrg) zzf().get((int) Math.round(zzjrgVar2.zzc()));
        double dZzc3 = 1.0d - zzc(zzjrgVar2);
        double d3 = 1000.0d;
        for (double d4 = 0.0d; d4 <= 360.0d; d4 += 1.0d) {
            double dZze = zzjsa.zze(d + d4);
            if (zzj(dZze, d, d2)) {
                zzjrg zzjrgVar4 = (zzjrg) zzf().get((int) Math.round(dZze));
                double dAbs = Math.abs(dZzc3 - ((((Double) zzh().get(zzjrgVar4)).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d3) {
                    zzjrgVar3 = zzjrgVar4;
                    d3 = dAbs;
                }
            }
        }
        this.zzb = zzjrgVar3;
        return zzjrgVar3;
    }

    public final List zzb(int i, int i2) {
        zzjrg zzjrgVar = this.zza;
        int iRound = (int) Math.round(zzjrgVar.zzc());
        zzjrg zzjrgVar2 = (zzjrg) zzf().get(iRound);
        double dZzc = zzc(zzjrgVar2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzjrgVar2);
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dAbs = 0.0d;
        int i3 = 0;
        while (i3 < 360) {
            double dZzc2 = zzc((zzjrg) zzf().get(zzjsa.zzd(iRound + i3)));
            dAbs += Math.abs(dZzc2 - dZzc);
            i3++;
            dZzc = dZzc2;
        }
        double d2 = dAbs / 6.0d;
        double dZzc3 = zzc(zzjrgVar2);
        int i4 = 1;
        while (true) {
            if (arrayList.size() >= 6) {
                break;
            }
            zzjrg zzjrgVar3 = (zzjrg) zzf().get(zzjsa.zzd(iRound + i4));
            double dZzc4 = zzc(zzjrgVar3);
            double dAbs2 = d + Math.abs(dZzc4 - dZzc3);
            boolean z = dAbs2 >= ((double) arrayList.size()) * d2;
            int i5 = 1;
            while (z && arrayList.size() < 6) {
                arrayList.add(zzjrgVar3);
                double d3 = dAbs2;
                z = d3 >= ((double) (arrayList.size() + i5)) * d2;
                i5++;
                dAbs2 = d3;
            }
            double d4 = dAbs2;
            i4++;
            if (i4 > 360) {
                while (arrayList.size() < 6) {
                    arrayList.add(zzjrgVar3);
                }
            } else {
                dZzc3 = dZzc4;
                d = d4;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zzjrgVar);
        int iFloor = (int) Math.floor(1.0d);
        for (int i6 = 1; i6 < iFloor + 1; i6++) {
            int size = -i6;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (zzjrg) arrayList.get(size));
        }
        int i7 = 3 - iFloor;
        for (int i8 = 1; i8 < i7; i8++) {
            int size2 = i8;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((zzjrg) arrayList.get(size2));
        }
        return arrayList2;
    }

    public final double zzc(zzjrg zzjrgVar) {
        double dDoubleValue = ((Double) zzh().get(zzi())).doubleValue() - ((Double) zzh().get(zze())).doubleValue();
        double dDoubleValue2 = ((Double) zzh().get(zzjrgVar)).doubleValue() - ((Double) zzh().get(zze())).doubleValue();
        if (dDoubleValue == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public final /* synthetic */ Double zzd(zzjrg zzjrgVar) {
        return (Double) zzh().get(zzjrgVar);
    }

    private zzjry() {
        throw new UnsupportedOperationException();
    }
}
