package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzacc {
    private final DataMap zza = new DataMap();

    private zzacc() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacd zza() {
        return new zzacd(this.zza);
    }

    public final zzacc zzb(boolean z) {
        this.zza.putBoolean("com.google.android.clockwork.actions.RpcWithCallback.successful", z);
        return this;
    }

    public final zzacc zzc(int i) {
        this.zza.putInt("com.google.android.clockwork.actions.RpcWithCallback.message_id", 1);
        return this;
    }

    public /* synthetic */ zzacc(byte[] bArr) {
    }
}
