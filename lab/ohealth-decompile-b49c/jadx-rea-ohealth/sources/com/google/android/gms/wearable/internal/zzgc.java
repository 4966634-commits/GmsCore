package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.time.Instant;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzgc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgc> CREATOR = new zzgd();
    public final int zza;
    public final boolean zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final boolean zze;

    @Nullable
    public final List zzf;

    @Nullable
    public final String zzg;

    @Nullable
    public final Long zzh;

    public zzgc(int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable List list, @Nullable String str, @Nullable Long l) {
        this.zza = i;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = z3;
        this.zze = z4;
        this.zzf = list;
        this.zzg = str;
        this.zzh = l;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgc)) {
            return false;
        }
        zzgc zzgcVar = (zzgc) obj;
        if (this.zza == zzgcVar.zza && this.zzb == zzgcVar.zzb && this.zzc == zzgcVar.zzc && this.zzd == zzgcVar.zzd && this.zze == zzgcVar.zze) {
            List list = zzgcVar.zzf;
            List list2 = this.zzf;
            if (list2 == null || list == null ? list2 == list : !(!list2.containsAll(list) || list2.size() != list.size())) {
                if (icd.a(this.zzg, zzgcVar.zzg) && icd.a(this.zzh, zzgcVar.zzh)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), Boolean.valueOf(this.zzb), Boolean.valueOf(this.zzc), Boolean.valueOf(this.zzd), Boolean.valueOf(this.zze), this.zzf, this.zzg, this.zzh);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(zza());
        int i = this.zza;
        int length = String.valueOf(i).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.zzc;
        int length3 = String.valueOf(z2).length();
        boolean z3 = this.zzd;
        int length4 = String.valueOf(z3).length();
        boolean z4 = this.zze;
        int length5 = String.valueOf(z4).length();
        int length6 = strValueOf.length();
        String str = this.zzg;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 21 + length3 + 23 + length4 + 22 + length5 + 25 + length6 + 10 + String.valueOf(str).length() + 27 + strValueOf2.length() + 1);
        sb.append("ConsentResponse {statusCode =");
        sb.append(i);
        sb.append(", hasTosConsent =");
        sb.append(z);
        sb.append(", hasLoggingConsent =");
        sb.append(z2);
        sb.append(", hasCloudSyncConsent =");
        sb.append(z3);
        sb.append(", hasLocationConsent =");
        sb.append(z4);
        sb.append(", accountConsentRecords =");
        sb.append(strValueOf);
        sb.append(", nodeId =");
        sb.append(str);
        sb.append(", lastUpdateRequestedTime =");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.g(parcel, 2, this.zzb);
        xoh.g(parcel, 3, this.zzc);
        xoh.g(parcel, 4, this.zzd);
        xoh.g(parcel, 5, this.zze);
        xoh.L(parcel, 6, this.zzf, false);
        xoh.H(parcel, 7, this.zzg, false);
        xoh.C(parcel, 8, this.zzh, false);
        xoh.b(parcel, iA);
    }

    @Nullable
    public final Instant zza() {
        Long l = this.zzh;
        if (l != null) {
            return Instant.ofEpochMilli(l.longValue());
        }
        return null;
    }
}
