package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.WebIcon;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzy implements WebIcon {
    private final String zza;
    private final int zzb;
    private final int zzc;

    public zzy(String str, int i, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
    }

    public static zzy zza(zzqm zzqmVar) {
        return new zzy(zzqmVar.zza, zzqmVar.zzb, zzqmVar.zzc);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebIcon)) {
            return false;
        }
        WebIcon webIcon = (WebIcon) obj;
        return this.zzb == webIcon.getWidth() && this.zzc == webIcon.getHeight() && this.zza.equals(webIcon.getUri());
    }

    @Override // com.google.android.gms.wearable.WebIcon
    public final int getHeight() {
        return this.zzc;
    }

    @Override // com.google.android.gms.wearable.WebIcon
    public final String getUri() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.WebIcon
    public final int getWidth() {
        return this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 22 + length2 + 9 + String.valueOf(i2).length() + 1);
        sb.append("WebIcon{uri='");
        sb.append(str);
        sb.append("', width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }
}
