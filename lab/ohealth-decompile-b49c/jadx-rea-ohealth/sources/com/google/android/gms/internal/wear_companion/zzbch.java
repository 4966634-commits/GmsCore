package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbch extends zzbcp {
    private String zza;
    private Class zzb;

    @Override // com.google.android.gms.internal.wear_companion.zzbcp
    public final zzbcp zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzbcp zzb(Class cls) {
        this.zzb = cls;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcp
    public final zzbcr zzc() {
        Class cls;
        String str = this.zza;
        if (str != null && (cls = this.zzb) != null) {
            return new zzbci(str, cls, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" path");
        }
        if (this.zzb == null) {
            sb.append(" payloadType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
