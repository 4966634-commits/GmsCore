package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public abstract class zzjib {
    public static final /* synthetic */ int zzf = 0;
    private static volatile int zzg = 100;
    int zza;
    int zzb;
    final int zzc = zzg;
    int zzd = Integer.MAX_VALUE;
    Object zze;

    private zzjib() {
    }

    public static zzjib zzF(InputStream inputStream, int i) {
        if (inputStream != null) {
            return new zzjia(inputStream, 4096, null);
        }
        byte[] bArr = zzjkh.zzd;
        int length = bArr.length;
        return zzH(bArr, 0, 0, false);
    }

    public static zzjib zzG(byte[] bArr, int i, int i2) {
        return zzH(bArr, 0, i2, false);
    }

    public static zzjib zzH(byte[] bArr, int i, int i2, boolean z) {
        zzjhy zzjhyVar = new zzjhy(bArr, i, i2, z, null);
        try {
            zzjhyVar.zzz(i2);
            return zzjhyVar;
        } catch (zzjkj e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int zzM(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long zzN(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public abstract void zzA(int i);

    public abstract boolean zzB() throws IOException;

    public abstract int zzC();

    public final void zzI() throws zzjkj {
        if (this.zza + this.zzb >= this.zzc) {
            throw new zzjkj("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public final void zzJ() throws zzjkj {
        if (this.zzb == 0) {
            zzb(0);
        }
    }

    public final void zzK() throws IOException {
        int iZza;
        do {
            iZza = zza();
            if (iZza == 0) {
                return;
            }
            zzI();
            this.zzb++;
            this.zzb--;
        } while (zzc(iZza));
    }

    public final int zzL(int i) {
        int i2 = this.zzd;
        this.zzd = Integer.MAX_VALUE;
        return i2;
    }

    public abstract int zza() throws IOException;

    public abstract void zzb(int i) throws zzjkj;

    public abstract boolean zzc(int i) throws IOException;

    public abstract double zzd() throws IOException;

    public abstract float zze() throws IOException;

    public abstract long zzf() throws IOException;

    public abstract long zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract long zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract boolean zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract String zzm() throws IOException;

    public abstract zzjhx zzn() throws IOException;

    public abstract int zzo() throws IOException;

    public abstract int zzp() throws IOException;

    public abstract int zzq() throws IOException;

    public abstract long zzr() throws IOException;

    public abstract int zzs() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract int zzz(int i) throws zzjkj;

    public /* synthetic */ zzjib(byte[] bArr) {
    }
}
