package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjud extends AtomicReference implements zzjtj {
    public zzjud(zzjty zzjtyVar) {
        super(zzjtyVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final void zzd() {
        zzjty zzjtyVar;
        if (get() == null || (zzjtyVar = (zzjty) getAndSet(null)) == null) {
            return;
        }
        try {
            zzjtyVar.zza();
        } catch (Exception e) {
            zzjtp.zza(e);
            zzjwz.zza(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtj
    public final boolean zze() {
        return get() == null;
    }
}
