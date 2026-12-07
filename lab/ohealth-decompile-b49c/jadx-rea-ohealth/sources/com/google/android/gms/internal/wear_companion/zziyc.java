package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziyc implements zzjka {
    static final zzjka zza = new zziyc();

    private zziyc() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zziyd zziydVar = zziyd.DEFAULT;
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zziyd.WATCH_TRANSFER : zziyd.RESTRICTED : zziyd.STANDALONE : zziyd.PHONE_SWITCHING : zziyd.DEFAULT) != null;
    }
}
