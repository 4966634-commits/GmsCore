package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaef {
    private final DataMap zza = new DataMap();

    private zzaef() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaeg zza() {
        return new zzaeg(this.zza);
    }

    public final zzaef zzb(boolean z) {
        this.zza.putBoolean("com.google.android.clockwork.actions.RpcWithCallback.successful", z);
        return this;
    }

    public final zzaef zzc(int i) {
        this.zza.putInt("com.google.android.clockwork.actions.RpcWithCallback.result", i);
        return this;
    }

    public /* synthetic */ zzaef(byte[] bArr) {
    }
}
