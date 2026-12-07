package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.List;

/* loaded from: classes3.dex */
final class zzca implements zzfg {
    private final zzbz zza;

    private zzca(zzbz zzbzVar) {
        byte[] bArr = zzdb.zzb;
        this.zza = zzbzVar;
        zzbzVar.zza = this;
    }

    public static zzca zza(zzbz zzbzVar) {
        Object obj = zzbzVar.zza;
        return obj != null ? (zzca) obj : new zzca(zzbzVar);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdm)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzq(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdm zzdmVar = (zzdm) list;
        if (!z) {
            while (i2 < zzdmVar.size()) {
                this.zza.zzf(i, zzdmVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdmVar.size(); i6++) {
            zzdmVar.zze(i6);
            i5 += 8;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzdmVar.size()) {
            zzbzVar2.zzq(zzdmVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcl)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzo(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzcl zzclVar = (zzcl) list;
        if (!z) {
            while (i2 < zzclVar.size()) {
                this.zza.zzd(i, Float.floatToRawIntBits(zzclVar.zzf(i2)));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzclVar.size(); i6++) {
            zzclVar.zzf(i6);
            i5 += 4;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzclVar.size()) {
            zzbzVar2.zzo(Float.floatToRawIntBits(zzclVar.zzf(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcb)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzq(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzcb zzcbVar = (zzcb) list;
        if (!z) {
            while (i2 < zzcbVar.size()) {
                this.zza.zzf(i, Double.doubleToRawLongBits(zzcbVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcbVar.size(); i6++) {
            zzcbVar.zze(i6);
            i5 += 8;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzcbVar.size()) {
            zzbzVar2.zzq(Double.doubleToRawLongBits(zzcbVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzw += zzbz.zzw(((Integer) list.get(i3)).intValue());
            }
            zzbzVar.zzn(iZzw);
            while (i2 < list.size()) {
                zzbzVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                this.zza.zzb(i, zzcsVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int iZzw2 = 0;
        for (int i4 = 0; i4 < zzcsVar.size(); i4++) {
            iZzw2 += zzbz.zzw(zzcsVar.zze(i4));
        }
        zzbzVar2.zzn(iZzw2);
        while (i2 < zzcsVar.size()) {
            zzbzVar2.zzm(zzcsVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzbm)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzg(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzl(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzbm zzbmVar = (zzbm) list;
        if (!z) {
            while (i2 < zzbmVar.size()) {
                this.zza.zzg(i, zzbmVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzbmVar.size(); i6++) {
            zzbmVar.zze(i6);
            i5++;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzbmVar.size()) {
            zzbzVar2.zzl(zzbmVar.zze(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzF(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdj)) {
            while (i2 < list.size()) {
                this.zza.zzh(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzdj zzdjVar = (zzdj) list;
        while (i2 < list.size()) {
            Object objZzc = zzdjVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzh(i, (String) objZzc);
            } else {
                this.zza.zzi(i, (zzbu) objZzc);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzG(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzi(i, (zzbu) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzH(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzc(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int iZzv = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzv += zzbz.zzv(((Integer) list.get(i3)).intValue());
            }
            zzbzVar.zzn(iZzv);
            while (i2 < list.size()) {
                zzbzVar.zzn(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                this.zza.zzc(i, zzcsVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int iZzv2 = 0;
        for (int i4 = 0; i4 < zzcsVar.size(); i4++) {
            iZzv2 += zzbz.zzv(zzcsVar.zze(i4));
        }
        zzbzVar2.zzn(iZzv2);
        while (i2 < zzcsVar.size()) {
            zzbzVar2.zzn(zzcsVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzI(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzo(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                this.zza.zzd(i, zzcsVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcsVar.size(); i6++) {
            zzcsVar.zze(i6);
            i5 += 4;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzcsVar.size()) {
            zzbzVar2.zzo(zzcsVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdm)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzq(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdm zzdmVar = (zzdm) list;
        if (!z) {
            while (i2 < zzdmVar.size()) {
                this.zza.zzf(i, zzdmVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdmVar.size(); i6++) {
            zzdmVar.zze(i6);
            i5 += 8;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzdmVar.size()) {
            zzbzVar2.zzq(zzdmVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzK(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzbz zzbzVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzbzVar.zzc(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzbz zzbzVar2 = this.zza;
            zzbzVar2.zza(i, 2);
            int iZzv = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iZzv += zzbz.zzv((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            zzbzVar2.zzn(iZzv);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzbzVar2.zzn((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                zzbz zzbzVar3 = this.zza;
                int iZze = zzcsVar.zze(i2);
                zzbzVar3.zzc(i, (iZze >> 31) ^ (iZze + iZze));
                i2++;
            }
            return;
        }
        zzbz zzbzVar4 = this.zza;
        zzbzVar4.zza(i, 2);
        int iZzv2 = 0;
        for (int i4 = 0; i4 < zzcsVar.size(); i4++) {
            int iZze2 = zzcsVar.zze(i4);
            iZzv2 += zzbz.zzv((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        zzbzVar4.zzn(iZzv2);
        while (i2 < zzcsVar.size()) {
            int iZze3 = zzcsVar.zze(i2);
            zzbzVar4.zzn((iZze3 >> 31) ^ (iZze3 + iZze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdm)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzbz zzbzVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzbzVar.zze(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzbz zzbzVar2 = this.zza;
            zzbzVar2.zza(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZzw += zzbz.zzw((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            zzbzVar2.zzn(iZzw);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzbzVar2.zzp((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzdm zzdmVar = (zzdm) list;
        if (!z) {
            while (i2 < zzdmVar.size()) {
                zzbz zzbzVar3 = this.zza;
                long jZze = zzdmVar.zze(i2);
                zzbzVar3.zze(i, (jZze >> 63) ^ (jZze + jZze));
                i2++;
            }
            return;
        }
        zzbz zzbzVar4 = this.zza;
        zzbzVar4.zza(i, 2);
        int iZzw2 = 0;
        for (int i4 = 0; i4 < zzdmVar.size(); i4++) {
            long jZze2 = zzdmVar.zze(i4);
            iZzw2 += zzbz.zzw((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        zzbzVar4.zzn(iZzw2);
        while (i2 < zzdmVar.size()) {
            long jZze3 = zzdmVar.zze(i2);
            zzbzVar4.zzp((jZze3 >> 63) ^ (jZze3 + jZze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzb(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzc(int i, long j) throws IOException {
        this.zza.zze(i, j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzd(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zze(int i, float f) throws IOException {
        this.zza.zzd(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzf(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzg(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzh(int i, long j) throws IOException {
        this.zza.zze(i, j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzj(int i, long j) throws IOException {
        this.zza.zzf(i, j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzl(int i, boolean z) throws IOException {
        this.zza.zzg(i, z);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzm(int i, String str) throws IOException {
        this.zza.zzh(i, str);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzn(int i, zzbu zzbuVar) throws IOException {
        this.zza.zzi(i, zzbuVar);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzo(int i, int i2) throws IOException {
        this.zza.zzc(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzp(int i, int i2) throws IOException {
        zzbz zzbzVar = this.zza;
        zzbzVar.zzc(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzq(int i, long j) throws IOException {
        zzbz zzbzVar = this.zza;
        zzbzVar.zze(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzr(int i, Object obj, zzei zzeiVar) throws IOException {
        zzbz zzbzVar = this.zza;
        zzbh zzbhVar = (zzbh) obj;
        zzbzVar.zza(i, 2);
        zzbzVar.zzn(zzbhVar.zzJ(zzeiVar));
        zzeiVar.zzf(zzbhVar, this);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzs(int i, Object obj, zzei zzeiVar) throws IOException {
        zzbz zzbzVar = this.zza;
        zzbzVar.zza(i, 3);
        zzeiVar.zzf((zzbh) obj, this);
        zzbzVar.zza(i, 4);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    @Deprecated
    public final void zzt(int i) throws IOException {
        this.zza.zza(i, 3);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    @Deprecated
    public final void zzu(int i) throws IOException {
        this.zza.zza(i, 4);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzv(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzbu;
        zzbz zzbzVar = this.zza;
        if (z) {
            zzbzVar.zzk(i, (zzbu) obj);
        } else {
            zzbzVar.zzj(i, (zzdx) obj);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzw(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzw += zzbz.zzw(((Integer) list.get(i3)).intValue());
            }
            zzbzVar.zzn(iZzw);
            while (i2 < list.size()) {
                zzbzVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                this.zza.zzb(i, zzcsVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int iZzw2 = 0;
        for (int i4 = 0; i4 < zzcsVar.size(); i4++) {
            iZzw2 += zzbz.zzw(zzcsVar.zze(i4));
        }
        zzbzVar2.zzn(iZzw2);
        while (i2 < zzcsVar.size()) {
            zzbzVar2.zzm(zzcsVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzx(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcs)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            zzbzVar.zzn(i3);
            while (i2 < list.size()) {
                zzbzVar.zzo(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcs zzcsVar = (zzcs) list;
        if (!z) {
            while (i2 < zzcsVar.size()) {
                this.zza.zzd(i, zzcsVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcsVar.size(); i6++) {
            zzcsVar.zze(i6);
            i5 += 4;
        }
        zzbzVar2.zzn(i5);
        while (i2 < zzcsVar.size()) {
            zzbzVar2.zzo(zzcsVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdm)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzw += zzbz.zzw(((Long) list.get(i3)).longValue());
            }
            zzbzVar.zzn(iZzw);
            while (i2 < list.size()) {
                zzbzVar.zzp(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdm zzdmVar = (zzdm) list;
        if (!z) {
            while (i2 < zzdmVar.size()) {
                this.zza.zze(i, zzdmVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int iZzw2 = 0;
        for (int i4 = 0; i4 < zzdmVar.size(); i4++) {
            iZzw2 += zzbz.zzw(zzdmVar.zze(i4));
        }
        zzbzVar2.zzn(iZzw2);
        while (i2 < zzdmVar.size()) {
            zzbzVar2.zzp(zzdmVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzfg
    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdm)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zze(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzbz zzbzVar = this.zza;
            zzbzVar.zza(i, 2);
            int iZzw = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzw += zzbz.zzw(((Long) list.get(i3)).longValue());
            }
            zzbzVar.zzn(iZzw);
            while (i2 < list.size()) {
                zzbzVar.zzp(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdm zzdmVar = (zzdm) list;
        if (!z) {
            while (i2 < zzdmVar.size()) {
                this.zza.zze(i, zzdmVar.zze(i2));
                i2++;
            }
            return;
        }
        zzbz zzbzVar2 = this.zza;
        zzbzVar2.zza(i, 2);
        int iZzw2 = 0;
        for (int i4 = 0; i4 < zzdmVar.size(); i4++) {
            iZzw2 += zzbz.zzw(zzdmVar.zze(i4));
        }
        zzbzVar2.zzn(iZzw2);
        while (i2 < zzdmVar.size()) {
            zzbzVar2.zzp(zzdmVar.zze(i2));
            i2++;
        }
    }
}
