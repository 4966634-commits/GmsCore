package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzdb implements zzjka {
    static final zzjka zza = new zzdb();

    private zzdb() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzdc zzdcVar = zzdc.CONTEXT_UNSPECIFIED;
        return (i != 0 ? i != 1 ? i != 2 ? null : zzdc.SETTINGS : zzdc.OOBE : zzdc.CONTEXT_UNSPECIFIED) != null;
    }
}
