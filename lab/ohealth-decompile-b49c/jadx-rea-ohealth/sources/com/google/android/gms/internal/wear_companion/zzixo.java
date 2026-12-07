package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzixo implements zzjka {
    static final zzjka zza = new zzixo();

    private zzixo() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzixp zzixpVar = zzixp.NETWORK_FAILURE_UNKNOWN;
        return (i != 0 ? i != 1 ? i != 2 ? null : zzixp.NETWORK_UNREACHABLE : zzixp.NETWORK_FAILURE_OTHER : zzixp.NETWORK_FAILURE_UNKNOWN) != null;
    }
}
