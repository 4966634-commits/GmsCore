package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjij implements zzjni {
    private final zzjii zza;

    private zzjij(zzjii zzjiiVar) {
        byte[] bArr = zzjkh.zzd;
        this.zza = zzjiiVar;
        zzjiiVar.zze = this;
    }

    public static zzjij zza(zzjii zzjiiVar) {
        Object obj = zzjiiVar.zze;
        return obj != null ? (zzjij) obj : new zzjij(zzjiiVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkt)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzjkt zzjktVar = (zzjkt) list;
        if (!z) {
            while (i2 < zzjktVar.size()) {
                this.zza.zzh(i, zzjktVar.zze(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjktVar.size(); i6++) {
            zzjktVar.zze(i6);
            i5 += 8;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjktVar.size()) {
            zzjiiVar2.zzv(zzjktVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjd)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzM(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzt(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzjjd zzjjdVar = (zzjjd) list;
        if (!z) {
            while (i2 < zzjjdVar.size()) {
                this.zza.zzM(i, Float.floatToRawIntBits(zzjjdVar.zzf(i2)));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjjdVar.size(); i6++) {
            zzjjdVar.zzf(i6);
            i5 += 4;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjjdVar.size()) {
            zzjiiVar2.zzt(Float.floatToRawIntBits(zzjjdVar.zzf(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjik)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzv(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzjik zzjikVar = (zzjik) list;
        if (!z) {
            while (i2 < zzjikVar.size()) {
                this.zza.zzh(i, Double.doubleToRawLongBits(zzjikVar.zzf(i2)));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjikVar.size(); i6++) {
            zzjikVar.zzf(i6);
            i5 += 8;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjikVar.size()) {
            zzjiiVar2.zzv(Double.doubleToRawLongBits(zzjikVar.zzf(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzK(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzjii.zzB(((Integer) list.get(i3)).intValue());
            }
            zzjiiVar.zzs(iZzB);
            while (i2 < list.size()) {
                zzjiiVar.zzr(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                this.zza.zzK(i, zzjjvVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzjjvVar.size(); i4++) {
            iZzB2 += zzjii.zzB(zzjjvVar.zzf(i4));
        }
        zzjiiVar2.zzs(iZzB2);
        while (i2 < zzjjvVar.size()) {
            zzjiiVar2.zzr(zzjjvVar.zzf(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjhl)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzi(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzq(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzjhl zzjhlVar = (zzjhl) list;
        if (!z) {
            while (i2 < zzjhlVar.size()) {
                this.zza.zzi(i, zzjhlVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjhlVar.size(); i6++) {
            zzjhlVar.zzf(i6);
            i5++;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjhlVar.size()) {
            zzjiiVar2.zzq(zzjhlVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzF(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkq)) {
            while (i2 < list.size()) {
                this.zza.zzj(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzjkq zzjkqVar = (zzjkq) list;
        while (i2 < list.size()) {
            Object objZza = zzjkqVar.zza(i2);
            if (objZza instanceof String) {
                this.zza.zzj(i, (String) objZza);
            } else {
                this.zza.zzk(i, (zzjhx) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzG(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzk(i, (zzjhx) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzH(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzL(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzjii.zzA(((Integer) list.get(i3)).intValue());
            }
            zzjiiVar.zzs(iZzA);
            while (i2 < list.size()) {
                zzjiiVar.zzs(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                this.zza.zzL(i, zzjjvVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzjjvVar.size(); i4++) {
            iZzA2 += zzjii.zzA(zzjjvVar.zzf(i4));
        }
        zzjiiVar2.zzs(iZzA2);
        while (i2 < zzjjvVar.size()) {
            zzjiiVar2.zzs(zzjjvVar.zzf(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzI(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzM(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                this.zza.zzM(i, zzjjvVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjjvVar.size(); i6++) {
            zzjjvVar.zzf(i6);
            i5 += 4;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjjvVar.size()) {
            zzjiiVar2.zzt(zzjjvVar.zzf(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkt)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzjkt zzjktVar = (zzjkt) list;
        if (!z) {
            while (i2 < zzjktVar.size()) {
                this.zza.zzh(i, zzjktVar.zze(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjktVar.size(); i6++) {
            zzjktVar.zze(i6);
            i5 += 8;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjktVar.size()) {
            zzjiiVar2.zzv(zzjktVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzK(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzjii zzjiiVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzjiiVar.zzL(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar2 = this.zza;
            zzjiiVar2.zzJ(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iZzA += zzjii.zzA((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzjiiVar2.zzs(iZzA);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzjiiVar2.zzs((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                zzjii zzjiiVar3 = this.zza;
                int iZzf = zzjjvVar.zzf(i2);
                zzjiiVar3.zzL(i, (iZzf >> 31) ^ (iZzf + iZzf));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar4 = this.zza;
        zzjiiVar4.zzJ(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzjjvVar.size(); i4++) {
            int iZzf2 = zzjjvVar.zzf(i4);
            iZzA2 += zzjii.zzA((iZzf2 >> 31) ^ (iZzf2 + iZzf2));
        }
        zzjiiVar4.zzs(iZzA2);
        while (i2 < zzjjvVar.size()) {
            int iZzf3 = zzjjvVar.zzf(i2);
            zzjiiVar4.zzs((iZzf3 >> 31) ^ (iZzf3 + iZzf3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkt)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzjii zzjiiVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzjiiVar.zzN(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar2 = this.zza;
            zzjiiVar2.zzJ(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZzB += zzjii.zzB((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzjiiVar2.zzs(iZzB);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzjiiVar2.zzu((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzjkt zzjktVar = (zzjkt) list;
        if (!z) {
            while (i2 < zzjktVar.size()) {
                zzjii zzjiiVar3 = this.zza;
                long jZze = zzjktVar.zze(i2);
                zzjiiVar3.zzN(i, (jZze >> 63) ^ (jZze + jZze));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar4 = this.zza;
        zzjiiVar4.zzJ(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzjktVar.size(); i4++) {
            long jZze2 = zzjktVar.zze(i4);
            iZzB2 += zzjii.zzB((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzjiiVar4.zzs(iZzB2);
        while (i2 < zzjktVar.size()) {
            long jZze3 = zzjktVar.zze(i2);
            zzjiiVar4.zzu((jZze3 >> 63) ^ (jZze3 + jZze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzM(int i, zzjky zzjkyVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            zzjiiVar.zzs(zzjkz.zzc(zzjkyVar, entry.getKey(), entry.getValue()));
            zzjkz.zzb(zzjiiVar, zzjkyVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzb(int i, int i2) throws IOException {
        this.zza.zzM(i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzc(int i, long j) throws IOException {
        this.zza.zzN(i, j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzd(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zze(int i, float f) throws IOException {
        this.zza.zzM(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzh(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzg(int i, int i2) throws IOException {
        this.zza.zzK(i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzh(int i, long j) throws IOException {
        this.zza.zzN(i, j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzK(i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzj(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzM(i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzl(int i, boolean z) throws IOException {
        this.zza.zzi(i, z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzm(int i, String str) throws IOException {
        this.zza.zzj(i, str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzn(int i, zzjhx zzjhxVar) throws IOException {
        this.zza.zzk(i, zzjhxVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzo(int i, int i2) throws IOException {
        this.zza.zzL(i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzp(int i, int i2) throws IOException {
        zzjii zzjiiVar = this.zza;
        zzjiiVar.zzL(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzq(int i, long j) throws IOException {
        zzjii zzjiiVar = this.zza;
        zzjiiVar.zzN(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzr(int i, Object obj, zzjlz zzjlzVar) throws IOException {
        zzjii zzjiiVar = this.zza;
        zzjhb zzjhbVar = (zzjhb) obj;
        zzjiiVar.zzJ(i, 2);
        zzjiiVar.zzs(zzjhbVar.zzaj(zzjlzVar));
        zzjlzVar.zzf(zzjhbVar, this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzs(int i, Object obj, zzjlz zzjlzVar) throws IOException {
        zzjii zzjiiVar = this.zza;
        zzjiiVar.zzJ(i, 3);
        zzjlzVar.zzf((zzjhb) obj, this);
        zzjiiVar.zzJ(i, 4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    @Deprecated
    public final void zzt(int i) throws IOException {
        this.zza.zzJ(i, 3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    @Deprecated
    public final void zzu(int i) throws IOException {
        this.zza.zzJ(i, 4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzv(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzjhx;
        zzjii zzjiiVar = this.zza;
        if (z) {
            zzjiiVar.zzo(i, (zzjhx) obj);
        } else {
            zzjiiVar.zzn(i, (zzjlg) obj);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzw(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzK(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzjii.zzB(((Integer) list.get(i3)).intValue());
            }
            zzjiiVar.zzs(iZzB);
            while (i2 < list.size()) {
                zzjiiVar.zzr(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                this.zza.zzK(i, zzjjvVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzjjvVar.size(); i4++) {
            iZzB2 += zzjii.zzB(zzjjvVar.zzf(i4));
        }
        zzjiiVar2.zzs(iZzB2);
        while (i2 < zzjjvVar.size()) {
            zzjiiVar2.zzr(zzjjvVar.zzf(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzx(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjjv)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzM(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzjiiVar.zzs(i3);
            while (i2 < list.size()) {
                zzjiiVar.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjjv zzjjvVar = (zzjjv) list;
        if (!z) {
            while (i2 < zzjjvVar.size()) {
                this.zza.zzM(i, zzjjvVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzjjvVar.size(); i6++) {
            zzjjvVar.zzf(i6);
            i5 += 4;
        }
        zzjiiVar2.zzs(i5);
        while (i2 < zzjjvVar.size()) {
            zzjiiVar2.zzt(zzjjvVar.zzf(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkt)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzN(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzjii.zzB(((Long) list.get(i3)).longValue());
            }
            zzjiiVar.zzs(iZzB);
            while (i2 < list.size()) {
                zzjiiVar.zzu(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzjkt zzjktVar = (zzjkt) list;
        if (!z) {
            while (i2 < zzjktVar.size()) {
                this.zza.zzN(i, zzjktVar.zze(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzjktVar.size(); i4++) {
            iZzB2 += zzjii.zzB(zzjktVar.zze(i4));
        }
        zzjiiVar2.zzs(iZzB2);
        while (i2 < zzjktVar.size()) {
            zzjiiVar2.zzu(zzjktVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjni
    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzjkt)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzN(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzjii zzjiiVar = this.zza;
            zzjiiVar.zzJ(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzjii.zzB(((Long) list.get(i3)).longValue());
            }
            zzjiiVar.zzs(iZzB);
            while (i2 < list.size()) {
                zzjiiVar.zzu(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzjkt zzjktVar = (zzjkt) list;
        if (!z) {
            while (i2 < zzjktVar.size()) {
                this.zza.zzN(i, zzjktVar.zze(i2));
                i2++;
            }
            return;
        }
        zzjii zzjiiVar2 = this.zza;
        zzjiiVar2.zzJ(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzjktVar.size(); i4++) {
            iZzB2 += zzjii.zzB(zzjktVar.zze(i4));
        }
        zzjiiVar2.zzs(iZzB2);
        while (i2 < zzjktVar.size()) {
            zzjiiVar2.zzu(zzjktVar.zze(i2));
            i2++;
        }
    }
}
