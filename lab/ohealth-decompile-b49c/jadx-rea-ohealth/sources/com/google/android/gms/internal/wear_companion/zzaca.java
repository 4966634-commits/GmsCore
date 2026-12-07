package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzaca {
    private final DataMap zza = new DataMap();

    private zzaca() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzacb zza() {
        return new zzacb(this.zza);
    }

    public final zzaca zzb(String str) {
        this.zza.putString("com.google.android.clockwork.actions.RpcWithCallback.invocation_id", str);
        return this;
    }

    public final zzaca zzc(zzacd zzacdVar) {
        this.zza.putDataMap("com.google.android.clockwork.actions.RpcWithCallback.result", zzacdVar.zza);
        return this;
    }

    public /* synthetic */ zzaca(byte[] bArr) {
    }
}
