package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bzq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;

    @NonNull
    public static final ComplianceOptions zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;

    public static final class a {
        public int a = -1;
        public int b = -1;
        public int c = 0;
        public boolean d = true;

        @NonNull
        public ComplianceOptions a() {
            return new ComplianceOptions(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public a b(int i) {
            this.a = i;
            return this;
        }

        @NonNull
        public a c(int i) {
            this.b = i;
            return this;
        }

        @NonNull
        public a d(boolean z) {
            this.d = z;
            return this;
        }

        @NonNull
        public a e(int i) {
            this.c = i;
            return this;
        }
    }

    static {
        a aVarNewBuilder = newBuilder();
        aVarNewBuilder.b(-1);
        aVarNewBuilder.c(-1);
        aVarNewBuilder.e(0);
        aVarNewBuilder.d(true);
        zza = aVarNewBuilder.a();
        CREATOR = new bzq();
    }

    public ComplianceOptions(int i, int i2, int i3, boolean z) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = z;
    }

    @NonNull
    public static a newBuilder() {
        return new a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.zzb == complianceOptions.zzb && this.zzc == complianceOptions.zzc && this.zzd == complianceOptions.zzd && this.zze == complianceOptions.zze;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Boolean.valueOf(this.zze));
    }

    @NonNull
    public a toBuilder() {
        a aVar = new a();
        aVar.b(this.zzb);
        aVar.c(this.zzc);
        aVar.e(this.zzd);
        aVar.d(this.zze);
        return aVar;
    }

    @NonNull
    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        int i2 = this.zzc;
        int length2 = String.valueOf(i2).length();
        int i3 = this.zzd;
        int length3 = String.valueOf(i3).length();
        boolean z = this.zze;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        sb.append("ComplianceOptions{callerProductId=");
        sb.append(i);
        sb.append(", dataOwnerProductId=");
        sb.append(i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zzb;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.u(parcel, 2, this.zzc);
        xoh.u(parcel, 3, this.zzd);
        xoh.g(parcel, 4, this.zze);
        xoh.b(parcel, iA);
    }

    @NonNull
    public static final a newBuilder(@NonNull Context context) {
        return newBuilder();
    }
}
