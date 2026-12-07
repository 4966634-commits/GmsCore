package com.google.android.gms.wearable;

import com.google.android.gms.wearable.ConnectionDelayConfig;

/* loaded from: classes3.dex */
final class zze extends ConnectionDelayConfig.Builder {
    private long zza;
    private long zzb;
    private byte zzc;

    @Override // com.google.android.gms.wearable.ConnectionDelayConfig.Builder
    public final ConnectionDelayConfig build() {
        if (this.zzc == 3) {
            return new ConnectionDelayConfig(this.zza, this.zzb);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb.append(" messageDelay");
        }
        if ((this.zzc & 2) == 0) {
            sb.append(" dataItemsDelay");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.wearable.ConnectionDelayConfig.Builder
    public final ConnectionDelayConfig.Builder setDataItemsDelay(long j) {
        this.zzb = j;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    @Override // com.google.android.gms.wearable.ConnectionDelayConfig.Builder
    public final ConnectionDelayConfig.Builder setMessageDelay(long j) {
        this.zza = j;
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }
}
