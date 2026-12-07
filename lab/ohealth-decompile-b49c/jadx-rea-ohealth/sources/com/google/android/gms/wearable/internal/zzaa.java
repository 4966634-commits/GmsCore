package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaa> CREATOR = new zzab();
    public final String zza;
    public final String zzb;
    public final zzqm zzc;
    public final String zzd;

    @Nullable
    public final String zze;

    @Nullable
    public final Float zzf;

    @Nullable
    public final zzae zzg;

    public zzaa(String str, String str2, zzqm zzqmVar, String str3, @Nullable String str4, @Nullable Float f, @Nullable zzae zzaeVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzqmVar;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = f;
        this.zzg = zzaeVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaa.class == obj.getClass()) {
            zzaa zzaaVar = (zzaa) obj;
            if (Objects.equals(this.zza, zzaaVar.zza) && Objects.equals(this.zzb, zzaaVar.zzb) && Objects.equals(this.zzc, zzaaVar.zzc) && Objects.equals(this.zzd, zzaaVar.zzd) && Objects.equals(this.zze, zzaaVar.zze) && Objects.equals(this.zzf, zzaaVar.zzf) && Objects.equals(this.zzg, zzaaVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
    }

    public final String toString() {
        zzqm zzqmVar = this.zzc;
        String strValueOf = String.valueOf(this.zzg);
        String strValueOf2 = String.valueOf(zzqmVar);
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzd;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zze;
        int length3 = String.valueOf(str3).length();
        Float f = this.zzf;
        int length4 = String.valueOf(f).length();
        int length5 = strValueOf.length();
        String str4 = this.zza;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 19 + length3 + 14 + length4 + 14 + length5 + 15 + String.valueOf(str4).length() + 8 + strValueOf2.length() + 1);
        sb.append("AppParcelable{title='");
        sb.append(str);
        sb.append("', developerName='");
        sb.append(str2);
        sb.append("', formattedPrice='");
        sb.append(str3);
        sb.append("', starRating=");
        sb.append(f);
        sb.append(", wearDetails=");
        sb.append(strValueOf);
        sb.append(", deepLinkUri='");
        sb.append(str4);
        sb.append("', icon=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.s(parcel, 6, this.zzf, false);
        xoh.F(parcel, 7, this.zzg, i, false);
        xoh.b(parcel, iA);
    }
}
