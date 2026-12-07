package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzjrm {
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c0 A[EDGE_INSN: B:193:0x02c0->B:81:0x02c0 BREAK  A[LOOP:6: B:29:0x0156->B:78:0x02ae], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ae A[LOOP:6: B:29:0x0156->B:78:0x02ae, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map zza(int[] iArr, int i) throws Throwable {
        Throwable th;
        char c;
        zzjro[] zzjroVarArr;
        int i2;
        char c2;
        double[] dArr;
        Boolean bool;
        int i3;
        double d;
        int i4;
        double dZzc;
        int i5 = 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i6 : iArr) {
            Integer numValueOf = Integer.valueOf(i6);
            Integer num = (Integer) linkedHashMap.get(numValueOf);
            linkedHashMap.put(numValueOf, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
        }
        int[] iArr2 = new int[35937];
        int[] iArr3 = new int[35937];
        int[] iArr4 = new int[35937];
        int[] iArr5 = new int[35937];
        double[] dArr2 = new double[35937];
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int iZzc = zzjrz.zzc(iIntValue);
            int iZzd = zzjrz.zzd(iIntValue);
            int i7 = iIntValue & 255;
            int iZza = zzjrr.zza((iZzc >> 3) + 1, (iZzd >> 3) + 1, (i7 >> 3) + 1);
            iArr2[iZza] = iArr2[iZza] + iIntValue2;
            iArr3[iZza] = iArr3[iZza] + (iZzc * iIntValue2);
            iArr4[iZza] = iArr4[iZza] + (iZzd * iIntValue2);
            iArr5[iZza] = iArr5[iZza] + (i7 * iIntValue2);
            dArr2[iZza] = dArr2[iZza] + (iIntValue2 * ((iZzc * iZzc) + (iZzd * iZzd) + (i7 * i7)));
        }
        int i8 = 1;
        while (true) {
            int i9 = 33;
            if (i8 >= 33) {
                break;
            }
            int[] iArr6 = new int[33];
            int[] iArr7 = new int[33];
            int[] iArr8 = new int[33];
            int[] iArr9 = new int[33];
            double[] dArr3 = new double[33];
            int i10 = 1;
            while (i10 < i9) {
                int i11 = 1;
                double d2 = 0.0d;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i11 < i9) {
                    int iZza2 = zzjrr.zza(i8, i10, i11);
                    i12 += iArr2[iZza2];
                    i13 += iArr3[iZza2];
                    i14 += iArr4[iZza2];
                    i15 += iArr5[iZza2];
                    d2 += dArr2[iZza2];
                    int i16 = iArr6[i11] + i12;
                    iArr6[i11] = i16;
                    int i17 = iArr7[i11] + i13;
                    iArr7[i11] = i17;
                    int i18 = iArr8[i11] + i14;
                    iArr8[i11] = i18;
                    int i19 = iArr9[i11] + i15;
                    iArr9[i11] = i19;
                    double d3 = dArr3[i11] + d2;
                    dArr3[i11] = d3;
                    int iZza3 = zzjrr.zza(i8 - 1, i10, i11);
                    iArr2[iZza2] = iArr2[iZza3] + i16;
                    iArr3[iZza2] = iArr3[iZza3] + i17;
                    iArr4[iZza2] = iArr4[iZza3] + i18;
                    iArr5[iZza2] = iArr5[iZza3] + i19;
                    dArr2[iZza2] = dArr2[iZza3] + d3;
                    i11++;
                    i9 = 33;
                }
                i10++;
                i9 = 33;
            }
            i8++;
        }
        int i20 = 0;
        int i21 = -1;
        int i22 = 64;
        zzjro[] zzjroVarArr2 = new zzjro[64];
        int i23 = 0;
        while (true) {
            th = null;
            if (i23 >= 64) {
                break;
            }
            zzjroVarArr2[i23] = new zzjro(null);
            i23++;
        }
        double[] dArr4 = new double[64];
        zzjro zzjroVar = zzjroVarArr2[0];
        zzjroVar.zzb = 32;
        zzjroVar.zzd = 32;
        zzjroVar.zzf = 32;
        int i24 = 1;
        int i25 = 0;
        while (true) {
            c = 2;
            if (i24 >= i22) {
                zzjroVarArr = zzjroVarArr2;
                i2 = 64;
                break;
            }
            zzjro zzjroVar2 = zzjroVarArr2[i25];
            zzjro zzjroVar3 = zzjroVarArr2[i24];
            int iZzb = zzjrr.zzb(zzjroVar2, iArr3);
            double[] dArr5 = dArr2;
            int iZzb2 = zzjrr.zzb(zzjroVar2, iArr4);
            zzjroVarArr = zzjroVarArr2;
            int iZzb3 = zzjrr.zzb(zzjroVar2, iArr5);
            int[] iArr10 = iArr5;
            int iZzb4 = zzjrr.zzb(zzjroVar2, iArr2);
            int[] iArr11 = iArr2;
            int i26 = zzjrp.zza;
            Throwable th2 = th;
            int[] iArr12 = iArr4;
            int[] iArr13 = iArr3;
            zzjrq zzjrqVarZzf = zzjrr.zzf(zzjroVar2, i26, zzjroVar2.zza + i5, zzjroVar2.zzb, iZzb, iZzb2, iZzb3, iZzb4, iArr11, iArr13, iArr12, iArr10, dArr5, zzjroVarArr);
            int i27 = zzjrp.zzb;
            zzjrq zzjrqVarZzf2 = zzjrr.zzf(zzjroVar2, i27, zzjroVar2.zzc + i5, zzjroVar2.zzd, iZzb, iZzb2, iZzb3, iZzb4, iArr11, iArr13, iArr12, iArr10, dArr5, zzjroVarArr);
            int i28 = zzjrp.zzc;
            zzjrq zzjrqVarZzf3 = zzjrr.zzf(zzjroVar2, i28, zzjroVar2.zze + i5, zzjroVar2.zzf, iZzb, iZzb2, iZzb3, iZzb4, iArr11, iArr13, iArr12, iArr10, dArr5, zzjroVarArr);
            double d4 = zzjrqVarZzf.zzb;
            double d5 = zzjrqVarZzf2.zzb;
            int i29 = i5;
            int i30 = i24;
            double d6 = zzjrqVarZzf3.zzb;
            if (d4 < d5 || d4 < d6) {
                if (d5 >= d4 && d5 >= d6) {
                    i28 = i27;
                }
            } else if (zzjrqVarZzf.zza < 0) {
                bool = Boolean.FALSE;
                if (bool.booleanValue()) {
                    iArr2 = iArr11;
                    iArr3 = iArr13;
                    iArr4 = iArr12;
                    iArr5 = iArr10;
                    dArr4[i25] = 0.0d;
                    i3 = i30 - 1;
                } else {
                    zzjro zzjroVar4 = zzjroVarArr[i25];
                    dArr4[i25] = zzjroVar4.zzg > 1 ? zzjrr.zzc(zzjroVar4, iArr11, iArr13, iArr12, iArr10, dArr5, zzjroVarArr) : 0.0d;
                    zzjro zzjroVar5 = zzjroVarArr[i30];
                    if (zzjroVar5.zzg > 1) {
                        iArr2 = iArr11;
                        iArr3 = iArr13;
                        iArr4 = iArr12;
                        iArr5 = iArr10;
                        dZzc = zzjrr.zzc(zzjroVar5, iArr2, iArr3, iArr4, iArr5, dArr5, zzjroVarArr);
                    } else {
                        iArr2 = iArr11;
                        iArr3 = iArr13;
                        iArr4 = iArr12;
                        iArr5 = iArr10;
                        dZzc = 0.0d;
                    }
                    dArr4[i30] = dZzc;
                    i3 = i30;
                }
                i2 = i3 + 1;
                d = dArr4[0];
                int i31 = 0;
                for (i4 = 1; i4 <= i3; i4++) {
                    double d7 = dArr4[i4];
                    if (d7 > d) {
                        d = d7;
                    }
                    if (d7 > d) {
                        i31 = i4;
                    }
                }
                if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    break;
                }
                i25 = i31;
                dArr2 = dArr5;
                zzjroVarArr2 = zzjroVarArr;
                i22 = 64;
                i5 = 1;
                i24 = i2;
                th = th2;
            } else {
                i28 = i26;
            }
            zzjroVar3.zzb = zzjroVar2.zzb;
            zzjroVar3.zzd = zzjroVar2.zzd;
            zzjroVar3.zzf = zzjroVar2.zzf;
            int i32 = i28 - 1;
            if (i28 == 0) {
                throw th2;
            }
            if (i32 == 0) {
                int i33 = zzjrqVarZzf.zza;
                zzjroVar2.zzb = i33;
                zzjroVar3.zza = i33;
                zzjroVar3.zzc = zzjroVar2.zzc;
                zzjroVar3.zze = zzjroVar2.zze;
            } else if (i32 == i29) {
                int i34 = zzjrqVarZzf2.zza;
                zzjroVar2.zzd = i34;
                zzjroVar3.zza = zzjroVar2.zza;
                zzjroVar3.zzc = i34;
                zzjroVar3.zze = zzjroVar2.zze;
            } else if (i32 == 2) {
                int i35 = zzjrqVarZzf3.zza;
                zzjroVar2.zzf = i35;
                zzjroVar3.zza = zzjroVar2.zza;
                zzjroVar3.zzc = zzjroVar2.zzc;
                zzjroVar3.zze = i35;
            }
            zzjroVar2.zzg = (zzjroVar2.zzb - zzjroVar2.zza) * (zzjroVar2.zzd - zzjroVar2.zzc) * (zzjroVar2.zzf - zzjroVar2.zze);
            zzjroVar3.zzg = (zzjroVar3.zzb - zzjroVar3.zza) * (zzjroVar3.zzd - zzjroVar3.zzc) * (zzjroVar3.zzf - zzjroVar3.zze);
            bool = Boolean.TRUE;
            if (bool.booleanValue()) {
            }
            i2 = i3 + 1;
            d = dArr4[0];
            int i312 = 0;
            while (i4 <= i3) {
            }
            if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            }
        }
        ArrayList<Integer> arrayList = new ArrayList();
        for (int i36 = 0; i36 < i2; i36++) {
            zzjro zzjroVar6 = zzjroVarArr[i36];
            int iZzb5 = zzjrr.zzb(zzjroVar6, iArr2);
            if (iZzb5 > 0) {
                arrayList.add(Integer.valueOf(((zzjrr.zzb(zzjroVar6, iArr5) / iZzb5) & 255) | (((zzjrr.zzb(zzjroVar6, iArr3) / iZzb5) & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | (((zzjrr.zzb(zzjroVar6, iArr4) / iZzb5) & 255) << 8)));
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Integer num2 : arrayList) {
            num2.intValue();
            linkedHashMap2.put(num2, 0);
        }
        Set setKeySet = linkedHashMap2.keySet();
        int size = setKeySet.size();
        int[] iArr14 = new int[size];
        Iterator it = setKeySet.iterator();
        int i37 = 0;
        while (it.hasNext()) {
            iArr14[i37] = ((Integer) it.next()).intValue();
            i37++;
        }
        Random random = new Random(272008L);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int length = iArr.length;
        double[][] dArr6 = new double[length][];
        int[] iArr15 = new int[length];
        int i38 = 0;
        for (int i39 : iArr) {
            Integer numValueOf2 = Integer.valueOf(i39);
            Integer num3 = (Integer) linkedHashMap3.get(numValueOf2);
            if (num3 == null) {
                dArr6[i38] = zzjrl.zza(i39);
                iArr15[i38] = i39;
                linkedHashMap3.put(numValueOf2, 1);
                i38++;
            } else {
                linkedHashMap3.put(numValueOf2, Integer.valueOf(num3.intValue() + 1));
            }
        }
        int[] iArr16 = new int[i38];
        for (int i40 = 0; i40 < i38; i40++) {
            iArr16[i40] = ((Integer) linkedHashMap3.get(Integer.valueOf(iArr15[i40]))).intValue();
        }
        int iMin = Math.min(64, i38);
        if (size != 0) {
            iMin = Math.min(iMin, size);
        }
        double[][] dArr7 = new double[iMin][];
        int i41 = 0;
        for (int i42 = 0; i42 < size; i42++) {
            dArr7[i42] = zzjrl.zza(iArr14[i42]);
            i41++;
        }
        int i43 = iMin - i41;
        if (i43 > 0) {
            for (int i44 = 0; i44 < i43; i44++) {
            }
        }
        int[] iArr17 = new int[i38];
        for (int i45 = 0; i45 < i38; i45++) {
            iArr17[i45] = random.nextInt(iMin);
        }
        int[][] iArr18 = new int[iMin][];
        for (int i46 = 0; i46 < iMin; i46++) {
            iArr18[i46] = new int[iMin];
        }
        zzjrn[][] zzjrnVarArr = new zzjrn[iMin][];
        for (int i47 = 0; i47 < iMin; i47++) {
            zzjrnVarArr[i47] = new zzjrn[iMin];
            for (int i48 = 0; i48 < iMin; i48++) {
                zzjrnVarArr[i47][i48] = new zzjrn();
            }
        }
        int[] iArr19 = new int[iMin];
        int i49 = 0;
        while (true) {
            if (i49 >= 10) {
                c2 = c;
                break;
            }
            int i50 = i20;
            while (i50 < iMin) {
                int i51 = i50 + 1;
                int i52 = i51;
                while (i52 < iMin) {
                    double dZzb = zzjrl.zzb(dArr7[i50], dArr7[i52]);
                    char c3 = c;
                    zzjrn zzjrnVar = zzjrnVarArr[i52][i50];
                    zzjrnVar.zzb = dZzb;
                    zzjrnVar.zza = i50;
                    zzjrn zzjrnVar2 = zzjrnVarArr[i50][i52];
                    zzjrnVar2.zzb = dZzb;
                    zzjrnVar2.zza = i52;
                    i52++;
                    c = c3;
                }
                char c4 = c;
                Arrays.sort(zzjrnVarArr[i50]);
                for (int i53 = i20; i53 < iMin; i53++) {
                    iArr18[i50][i53] = zzjrnVarArr[i50][i53].zza;
                }
                i50 = i51;
                c = c4;
            }
            c2 = c;
            int i54 = i20;
            int i55 = i54;
            while (i54 < i38) {
                double[] dArr8 = dArr6[i54];
                int i56 = iArr17[i54];
                double dZzb2 = zzjrl.zzb(dArr8, dArr7[i56]);
                int[] iArr20 = iArr16;
                int[][] iArr21 = iArr18;
                double d8 = dZzb2;
                int i57 = i20;
                int i58 = i21;
                while (i57 < iMin) {
                    int i59 = i57;
                    int[] iArr22 = iArr17;
                    zzjrn[][] zzjrnVarArr2 = zzjrnVarArr;
                    if (zzjrnVarArr[i56][i59].zzb < 4.0d * dZzb2) {
                        double dZzb3 = zzjrl.zzb(dArr8, dArr7[i59]);
                        if (dZzb3 < d8) {
                            d8 = dZzb3;
                            i58 = i59;
                        }
                    }
                    i57 = i59 + 1;
                    iArr17 = iArr22;
                    zzjrnVarArr = zzjrnVarArr2;
                }
                int[] iArr23 = iArr17;
                zzjrn[][] zzjrnVarArr3 = zzjrnVarArr;
                int i60 = i21;
                if (i58 != i60 && Math.abs(Math.sqrt(d8) - Math.sqrt(dZzb2)) > 3.0d) {
                    iArr23[i54] = i58;
                    i55++;
                }
                i54++;
                i21 = i60;
                iArr16 = iArr20;
                iArr18 = iArr21;
                iArr17 = iArr23;
                zzjrnVarArr = zzjrnVarArr3;
            }
            int[] iArr24 = iArr16;
            int[][] iArr25 = iArr18;
            int[] iArr26 = iArr17;
            zzjrn[][] zzjrnVarArr4 = zzjrnVarArr;
            if (i55 == 0) {
                if (i49 != 0) {
                    break;
                }
                i49 = i20;
            }
            double[] dArr9 = new double[iMin];
            double[] dArr10 = new double[iMin];
            double[] dArr11 = new double[iMin];
            int i61 = i20;
            Arrays.fill(iArr19, i61);
            int i62 = i61;
            while (i62 < i38) {
                int i63 = iArr26[i62];
                double[] dArr12 = dArr6[i62];
                int i64 = iArr24[i62];
                iArr19[i63] = iArr19[i63] + i64;
                double d9 = i64;
                dArr9[i63] = dArr9[i63] + (dArr12[i61] * d9);
                dArr10[i63] = dArr10[i63] + (dArr12[1] * d9);
                dArr11[i63] = dArr11[i63] + (dArr12[c2] * d9);
                i62++;
                i61 = 0;
            }
            int i65 = 0;
            while (i65 < iMin) {
                int i66 = iArr19[i65];
                if (i66 == 0) {
                    dArr7[i65] = new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE};
                    dArr = dArr9;
                } else {
                    dArr = dArr9;
                    double d10 = i66;
                    double d11 = dArr9[i65] / d10;
                    double d12 = dArr10[i65] / d10;
                    double d13 = dArr11[i65] / d10;
                    double[] dArr13 = dArr7[i65];
                    dArr13[0] = d11;
                    dArr13[1] = d12;
                    dArr13[c2] = d13;
                }
                i65++;
                dArr9 = dArr;
            }
            i49++;
            iArr16 = iArr24;
            c = c2;
            iArr18 = iArr25;
            iArr17 = iArr26;
            zzjrnVarArr = zzjrnVarArr4;
            i20 = 0;
            i21 = -1;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (int i67 = 0; i67 < iMin; i67++) {
            int i68 = iArr19[i67];
            if (i68 != 0) {
                double[] dArr14 = dArr7[i67];
                Integer numValueOf3 = Integer.valueOf(zzjrz.zze(dArr14[0], dArr14[1], dArr14[c2]));
                if (!linkedHashMap4.containsKey(numValueOf3)) {
                    linkedHashMap4.put(numValueOf3, Integer.valueOf(i68));
                }
            }
        }
        return linkedHashMap4;
    }
}
