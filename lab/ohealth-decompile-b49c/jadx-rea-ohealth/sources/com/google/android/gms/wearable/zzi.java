package com.google.android.gms.wearable;

/* loaded from: classes3.dex */
final class zzi extends zzn {
    private int zza;
    private String zzb;
    private byte zzc;

    @Override // com.google.android.gms.wearable.zzn
    public final zzn zza(int i) {
        this.zza = i;
        this.zzc = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.wearable.zzn
    public final zzn zzb(String str) {
        if (str == null) {
            throw new NullPointerException("Null nodeId");
        }
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.wearable.zzn
    public final ConnectionInfo zzc() {
        String str;
        if (this.zzc == 1 && (str = this.zzb) != null) {
            return new zzj(this.zza, str, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zzc == 0) {
            sb.append(" connectionType");
        }
        if (this.zzb == null) {
            sb.append(" nodeId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
