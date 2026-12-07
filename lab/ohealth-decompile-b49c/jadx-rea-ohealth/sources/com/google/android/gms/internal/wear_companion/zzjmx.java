package com.google.android.gms.internal.wear_companion;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzjmx extends zzjmy {
    public zzjmx(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final void zza(Object obj, long j, byte b) {
        if (zzjmz.zzb) {
            zzjmz.zzG(obj, j, b);
        } else {
            zzjmz.zzH(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final boolean zzb(Object obj, long j) {
        return zzjmz.zzb ? zzjmz.zzx(obj, j) : zzjmz.zzy(obj, j);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.wear_companion.zzjmz.zzA(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.wear_companion.zzjmz.zzz(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.wear_companion.zzjmz.zzA(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.wear_companion.zzjmz.zzz(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final void zzc(Object obj, long j, boolean z) {
        if (zzjmz.zzb) {
            zzjmz.zzz(obj, j, z);
        } else {
            zzjmz.zzA(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final void zze(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final void zzg(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final byte zzh(long j) {
        return Memory.peekByte(j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjmy
    public final void zzi(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray(j, bArr, (int) j2, (int) j3);
    }
}
