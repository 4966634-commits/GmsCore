package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.App;
import com.google.android.gms.wearable.WebIcon;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzw implements App {
    private final String zza;
    private final String zzb;
    private final zzy zzc;
    private final String zzd;
    private final String zze;
    private final Float zzf;
    private final zzv zzg;

    public zzw(String str, String str2, zzy zzyVar, String str3, String str4, Float f, zzv zzvVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzyVar;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = f;
        this.zzg = zzvVar;
    }

    private static String zza(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("'");
        sb.append(str);
        sb.append("'");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof App)) {
            return false;
        }
        App app = (App) obj;
        return this.zza.equals(app.getDeepLinkUri()) && this.zzb.equals(app.getTitle()) && this.zzc.equals(app.getIcon()) && this.zzd.equals(app.getDeveloperName()) && Objects.equals(this.zzf, app.getStarRating()) && Objects.equals(this.zze, app.getFormattedPrice()) && Objects.equals(this.zzg, app.getWearDetails());
    }

    @Override // com.google.android.gms.wearable.App
    public final String getDeepLinkUri() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.App
    public final String getDeveloperName() {
        return this.zzd;
    }

    @Override // com.google.android.gms.wearable.App
    public final String getFormattedPrice() {
        return this.zze;
    }

    @Override // com.google.android.gms.wearable.App
    public final /* synthetic */ WebIcon getIcon() {
        return this.zzc;
    }

    @Override // com.google.android.gms.wearable.App
    public final Float getStarRating() {
        return this.zzf;
    }

    @Override // com.google.android.gms.wearable.App
    public final String getTitle() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.App
    public final /* synthetic */ App.WearDetails getWearDetails() {
        return this.zzg;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
    }

    public final String toString() {
        zzv zzvVar = this.zzg;
        String str = this.zza;
        String str2 = this.zze;
        String str3 = this.zzd;
        zzy zzyVar = this.zzc;
        String strZza = zza(this.zzb);
        String string = zzyVar.toString();
        String strZza2 = zza(str3);
        String strZza3 = zza(str2);
        String strZza4 = zza(str);
        String strValueOf = String.valueOf(zzvVar);
        int length = String.valueOf(strZza).length();
        int length2 = string.length();
        int length3 = String.valueOf(strZza2).length();
        int length4 = String.valueOf(strZza3).length();
        Float f = this.zzf;
        int length5 = String.valueOf(f).length();
        StringBuilder sb = new StringBuilder(length + 17 + length2 + 16 + length3 + 17 + length4 + 13 + length5 + 14 + String.valueOf(strZza4).length() + 14 + strValueOf.length() + 1);
        sb.append("App{title=");
        sb.append(strZza);
        sb.append(", icon=");
        sb.append(string);
        sb.append(", developerName=");
        sb.append(strZza2);
        sb.append(", formattedPrice=");
        sb.append(strZza3);
        sb.append(", starRating=");
        sb.append(f);
        sb.append(", deepLinkUri=");
        sb.append(strZza4);
        sb.append(", wearDetails=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
