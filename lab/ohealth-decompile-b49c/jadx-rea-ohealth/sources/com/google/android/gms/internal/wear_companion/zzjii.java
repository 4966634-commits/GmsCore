package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public abstract class zzjii extends zzjhm {
    private static final Logger zza = Logger.getLogger(zzjii.class.getName());
    private static final boolean zzb = zzjmz.zza();
    public static final /* synthetic */ int zzf = 0;
    Object zze;

    private zzjii() {
        throw null;
    }

    public static int zzA(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int zzB(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zzC(String str) {
        int length;
        try {
            length = zzjne.zzb(str);
        } catch (zzjnd unused) {
            length = str.getBytes(zzjkh.zzb).length;
        }
        return zzA(length) + length;
    }

    public static int zzD(zzjlg zzjlgVar) {
        int iZzau = zzjlgVar.zzau();
        return zzA(iZzau) + iZzau;
    }

    public static zzjii zzz(byte[] bArr, int i, int i2) {
        return new zzjif(bArr, i, i2);
    }

    public final void zzE() {
        if (zzb() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzF(String str, zzjnd zzjndVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzjndVar);
        byte[] bytes = str.getBytes(zzjkh.zzb);
        try {
            int length = bytes.length;
            zzs(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzjig(e);
        }
    }

    public abstract void zzJ(int i, int i2) throws IOException;

    public abstract void zzK(int i, int i2) throws IOException;

    public abstract void zzL(int i, int i2) throws IOException;

    public abstract void zzM(int i, int i2) throws IOException;

    public abstract void zzN(int i, long j) throws IOException;

    @Override // com.google.android.gms.internal.wear_companion.zzjhm
    public abstract void zza(byte[] bArr, int i, int i2) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzi(int i, boolean z) throws IOException;

    public abstract void zzj(int i, String str) throws IOException;

    public abstract void zzk(int i, zzjhx zzjhxVar) throws IOException;

    public abstract void zzl(zzjhx zzjhxVar) throws IOException;

    public abstract void zzm(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzn(int i, zzjlg zzjlgVar) throws IOException;

    public abstract void zzo(int i, zzjhx zzjhxVar) throws IOException;

    public abstract void zzp(zzjlg zzjlgVar) throws IOException;

    public abstract void zzq(byte b) throws IOException;

    public abstract void zzr(int i) throws IOException;

    public abstract void zzs(int i) throws IOException;

    public abstract void zzt(int i) throws IOException;

    public abstract void zzu(long j) throws IOException;

    public abstract void zzv(long j) throws IOException;

    public abstract void zzx(String str) throws IOException;

    public abstract void zzy() throws IOException;

    public /* synthetic */ zzjii(byte[] bArr) {
    }
}
