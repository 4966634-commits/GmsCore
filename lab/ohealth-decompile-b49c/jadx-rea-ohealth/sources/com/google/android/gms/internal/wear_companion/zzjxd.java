package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zzjxd extends AtomicReference implements zzjtj {
    final zzjth zza;

    public zzjxd(zzjth zzjthVar, zzjxe zzjxeVar) {
        this.zza = zzjthVar;
        lazySet(zzjxeVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        zzjxe zzjxeVar = (zzjxe) getAndSet(null);
        if (zzjxeVar != null) {
            zzjxeVar.zzg(this);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return get() == null;
    }
}
