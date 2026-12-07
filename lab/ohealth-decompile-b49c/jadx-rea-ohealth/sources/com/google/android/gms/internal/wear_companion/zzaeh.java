package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaeh {
    private final DataMap zza = new DataMap();

    private zzaeh() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzaei zza() {
        return new zzaei(this.zza);
    }

    public final zzaeh zzb(String str) {
        this.zza.putString("com.google.android.clockwork.actions.RpcWithCallback.invocation_id", str);
        return this;
    }

    public final zzaeh zzc(zzaeg zzaegVar) {
        this.zza.putDataMap("com.google.android.clockwork.actions.RpcWithCallback.result", zzaegVar.zza);
        return this;
    }

    public /* synthetic */ zzaeh(byte[] bArr) {
    }
}
