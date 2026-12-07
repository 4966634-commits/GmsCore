package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public abstract class zzbz extends zzbn {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = Logger.getLogger(zzbz.class.getName());
    private static final boolean zzd = zzfa.zza();
    Object zza;

    private zzbz() {
        throw null;
    }

    public static int zzv(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int zzw(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zzx(String str) {
        int length;
        try {
            length = zzfd.zzb(str);
        } catch (zzfc unused) {
            length = str.getBytes(zzdb.zza).length;
        }
        return zzv(length) + length;
    }

    public abstract void zza(int i, int i2) throws IOException;

    public abstract void zzb(int i, int i2) throws IOException;

    public abstract void zzc(int i, int i2) throws IOException;

    public abstract void zzd(int i, int i2) throws IOException;

    public abstract void zze(int i, long j) throws IOException;

    public abstract void zzf(int i, long j) throws IOException;

    public abstract void zzg(int i, boolean z) throws IOException;

    public abstract void zzh(int i, String str) throws IOException;

    public abstract void zzi(int i, zzbu zzbuVar) throws IOException;

    public abstract void zzj(int i, zzdx zzdxVar) throws IOException;

    public abstract void zzk(int i, zzbu zzbuVar) throws IOException;

    public abstract void zzl(byte b) throws IOException;

    public abstract void zzm(int i) throws IOException;

    public abstract void zzn(int i) throws IOException;

    public abstract void zzo(int i) throws IOException;

    public abstract void zzp(long j) throws IOException;

    public abstract void zzq(long j) throws IOException;

    public abstract void zzs(byte[] bArr, int i, int i2) throws IOException;

    public abstract int zzu();

    public final void zzy() {
        if (zzu() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzz(String str, zzfc zzfcVar) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzfcVar);
        byte[] bytes = str.getBytes(zzdb.zza);
        try {
            int length = bytes.length;
            zzn(length);
            zzs(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzby(e);
        }
    }

    public /* synthetic */ zzbz(byte[] bArr) {
    }
}
