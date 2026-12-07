package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjyg implements zzjxu {
    final /* synthetic */ zzjxu zza;
    final /* synthetic */ zzjyh zzb;

    public zzjyg(zzjyh zzjyhVar, zzjxu zzjxuVar) {
        this.zza = zzjxuVar;
        Objects.requireNonNull(zzjyhVar);
        this.zzb = zzjyhVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zza(zzjxr zzjxrVar, final zzkac zzkacVar) {
        final zzjxu zzjxuVar = this.zza;
        this.zzb.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzjyf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzjxu zzjxuVar2 = zzjxuVar;
                zzjyh zzjyhVar = this.zza.zzb;
                if (zzjyhVar.zzb.zzc()) {
                    zzjxuVar2.zzb(zzjyhVar, new IOException("Canceled"));
                } else {
                    zzjxuVar2.zza(zzjyhVar, zzkacVar);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxu
    public final void zzb(zzjxr zzjxrVar, final Throwable th) {
        final zzjxu zzjxuVar = this.zza;
        this.zzb.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzjye
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzjxuVar.zzb(this.zza.zzb, th);
            }
        });
    }
}
