package com.google.android.gms.wearable;

import com.google.android.gms.common.data.DataHolder;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzab implements Runnable {
    final /* synthetic */ DataHolder zza;
    final /* synthetic */ zzan zzb;

    public zzab(zzan zzanVar, DataHolder dataHolder) {
        this.zza = dataHolder;
        Objects.requireNonNull(zzanVar);
        this.zzb = zzanVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DataEventBuffer dataEventBuffer = new DataEventBuffer(this.zza);
        try {
            this.zzb.zza.onDataChanged(dataEventBuffer);
        } finally {
            dataEventBuffer.release();
        }
    }
}
