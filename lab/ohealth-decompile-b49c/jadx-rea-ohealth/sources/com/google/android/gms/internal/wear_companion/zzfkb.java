package com.google.android.gms.internal.wear_companion;

import java.math.BigInteger;

/* loaded from: classes3.dex */
final class zzfkb implements zzfkc {
    private final BigInteger zzc;
    private static final BigInteger zzb = new BigInteger("0");
    public static final zzfkb zza = new zzfkb();

    private zzfkb() {
        this.zzc = zzb;
    }

    public final String toString() {
        return this.zzc.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final boolean zzb() {
        return zzb.equals(this.zzc);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfkc
    public final int zzc(zzfkc zzfkcVar) {
        if (zzfkcVar == null) {
            return zzb.equals(this.zzc) ? 0 : 1;
        }
        if (zzfkcVar.zza() != 0) {
            return 1;
        }
        return this.zzc.compareTo(((zzfkb) zzfkcVar).zzc);
    }

    public zzfkb(String str) {
        this.zzc = new BigInteger(str);
    }
}
