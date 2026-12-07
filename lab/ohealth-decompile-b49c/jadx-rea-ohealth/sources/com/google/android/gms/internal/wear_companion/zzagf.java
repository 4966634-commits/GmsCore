package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzagf {
    private final DataMap zza = new DataMap();

    private zzagf() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzagg zza() {
        return new zzagg(this.zza);
    }

    public final zzagf zzb(String str) {
        this.zza.putString("com.google.android.clockwork.actions.RpcWithCallback.invocation_id", str);
        return this;
    }

    public final zzagf zzc(zzage zzageVar) {
        this.zza.putDataMap("com.google.android.clockwork.actions.RpcWithCallback.result", zzageVar.zza);
        return this;
    }

    public /* synthetic */ zzagf(byte[] bArr) {
    }
}
