package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzire extends zzirf {
    static final zzire zza = new zzire();

    private zzire() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final zzipz zzb(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final Object zzc(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirf
    public final Object zzd(zzipz zzipzVar) {
        return null;
    }
}
