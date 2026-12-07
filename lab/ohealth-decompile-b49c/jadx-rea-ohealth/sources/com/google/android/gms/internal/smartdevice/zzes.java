package com.google.android.gms.internal.smartdevice;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzes extends zzeu {
    public zzes(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final byte zza(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final double zzb(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final float zzc(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final void zzd(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray((int) j, bArr, 0, (int) j3);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final void zze(Object obj, long j, boolean z) {
        if (zzev.zza) {
            zzev.zzk(obj, j, z);
        } else {
            zzev.zzl(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final void zzf(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final void zzg(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.smartdevice.zzeu
    public final boolean zzh(Object obj, long j) {
        return zzev.zza ? zzev.zzt(obj, j) : zzev.zzu(obj, j);
    }
}
