package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzagd {
    private final DataMap zza = new DataMap();

    private zzagd() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzage zza() {
        return new zzage(this.zza);
    }

    public final zzagd zzb(boolean z) {
        this.zza.putBoolean("com.google.android.clockwork.actions.RpcWithCallback.successful", z);
        return this;
    }

    public final zzagd zzc(int i) {
        this.zza.putInt("com.google.android.clockwork.actions.RpcWithCallback.message_id", 1);
        return this;
    }

    public /* synthetic */ zzagd(byte[] bArr) {
    }
}
