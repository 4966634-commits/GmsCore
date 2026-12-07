package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjug extends AtomicReference implements zzjtj {
    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        zzjue.zza(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return ((zzjtj) get()) == zzjue.DISPOSED;
    }
}
