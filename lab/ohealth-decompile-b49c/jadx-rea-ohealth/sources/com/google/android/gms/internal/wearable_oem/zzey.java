package com.google.android.gms.internal.wearable_oem;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzey extends zzez {
    public zzey(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final void zza(Object obj, long j, byte b) {
        if (zzfa.zzb) {
            zzfa.zzD(obj, j, b);
        } else {
            zzfa.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final boolean zzb(Object obj, long j) {
        return zzfa.zzb ? zzfa.zzu(obj, j) : zzfa.zzv(obj, j);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.wearable_oem.zzfa.zzw(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.wearable_oem.zzfa.zzx(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 boolean)' in method call: com.google.android.gms.internal.wearable_oem.zzfa.zzw(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 boolean)' in method call: com.google.android.gms.internal.wearable_oem.zzfa.zzx(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final void zzc(Object obj, long j, boolean z) {
        if (zzfa.zzb) {
            zzfa.zzw(obj, j, z);
        } else {
            zzfa.zzx(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final void zze(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzez
    public final void zzg(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
