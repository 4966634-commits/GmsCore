package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.App;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzv implements App.WearDetails {
    private final boolean zza;
    private final List zzb;

    public zzv(boolean z, List list) {
        this.zza = z;
        this.zzb = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof App.WearDetails)) {
            return false;
        }
        App.WearDetails wearDetails = (App.WearDetails) obj;
        return this.zza == wearDetails.isWatchface() && Objects.equals(this.zzb, wearDetails.getWatchfaceCategories());
    }

    @Override // com.google.android.gms.wearable.App.WearDetails
    public final List<String> getWatchfaceCategories() {
        return this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.zza), this.zzb);
    }

    @Override // com.google.android.gms.wearable.App.WearDetails
    public final boolean isWatchface() {
        return this.zza;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        boolean z = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 46 + strValueOf.length() + 1);
        sb.append("WearDetails{isWatchface=");
        sb.append(z);
        sb.append(", watchfaceCategories=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
