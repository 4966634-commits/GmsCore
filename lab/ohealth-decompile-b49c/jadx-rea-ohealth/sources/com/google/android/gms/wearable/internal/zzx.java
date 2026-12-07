package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.App;
import com.google.android.gms.wearable.AppRecommendations;
import com.google.android.gms.wearable.WebIcon;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzx implements AppRecommendations {
    private final com.google.android.gms.internal.wearable_oem.zzax zza;
    private final zzy zzb;

    public zzx(com.google.android.gms.internal.wearable_oem.zzax zzaxVar, zzy zzyVar) {
        this.zza = zzaxVar;
        this.zzb = zzyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppRecommendations)) {
            return false;
        }
        AppRecommendations appRecommendations = (AppRecommendations) obj;
        return Objects.equals(this.zza, appRecommendations.getApps()) && Objects.equals(this.zzb, appRecommendations.getSourceLogo());
    }

    @Override // com.google.android.gms.wearable.AppRecommendations
    public final List<App> getApps() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.AppRecommendations
    public final /* synthetic */ WebIcon getSourceLogo() {
        return this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        zzy zzyVar = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(zzyVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 37 + strValueOf2.length() + 1);
        sb.append("AppRecommendations{apps=");
        sb.append(strValueOf);
        sb.append(", sourceLogo=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
