package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* loaded from: classes3.dex */
final class zzjyw implements Callback {
    final /* synthetic */ zzjxu zza;
    final /* synthetic */ zzjza zzb;

    public zzjyw(zzjza zzjzaVar, zzjxu zzjxuVar) {
        this.zza = zzjxuVar;
        Objects.requireNonNull(zzjzaVar);
        this.zzb = zzjzaVar;
    }

    private final void zza(Throwable th) {
        try {
            this.zza.zzb(this.zzb, th);
        } catch (Throwable th2) {
            zzkam.zzo(th2);
        }
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        zza(iOException);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        try {
            try {
                this.zza.zza(this.zzb, this.zzb.zzg(response));
            } catch (Throwable th) {
                zzkam.zzo(th);
            }
        } catch (Throwable th2) {
            zzkam.zzo(th2);
            zza(th2);
        }
    }
}
