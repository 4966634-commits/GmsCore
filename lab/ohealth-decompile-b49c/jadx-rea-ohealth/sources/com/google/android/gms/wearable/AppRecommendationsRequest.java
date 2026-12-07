package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

@zzv
/* loaded from: classes3.dex */
public class AppRecommendationsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AppRecommendationsRequest> CREATOR = new zza();

    @NonNull
    private final String zza;
    private final int zzb;
    private final int zzc;

    @zzv
    public static class Builder {
        private String zza;
        private int zzb = 0;

        @Nullable
        private Boolean zzc = null;
        private Boolean zzd = Boolean.FALSE;

        @zzv
        public Builder() {
        }

        @NonNull
        @zzv
        public AppRecommendationsRequest build() {
            ise.m(this.zza, "Android id is required");
            ise.m(this.zzc, "Choose paid or free apps");
            int i = true == this.zzc.booleanValue() ? 2 : 1;
            if (this.zzd.booleanValue()) {
                i |= 4;
            }
            return new AppRecommendationsRequest(this.zza, i, this.zzb);
        }

        @NonNull
        @zzv
        public Builder filterWatchFacesOnly(boolean z) {
            this.zzd = Boolean.valueOf(z);
            return this;
        }

        @NonNull
        @zzv
        public Builder setAndroidId(@NonNull String str) {
            this.zza = str;
            return this;
        }

        @NonNull
        @zzv
        public Builder setLimit(int i) {
            this.zzb = i;
            return this;
        }

        @NonNull
        @zzv
        public Builder setPaid(boolean z) {
            this.zzc = Boolean.valueOf(z);
            return this;
        }
    }

    public AppRecommendationsRequest(String str, int i, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
    }

    @NonNull
    @zzv
    public String getAndroidId() {
        return this.zza;
    }

    @zzv
    public int getLimit() {
        return this.zzc;
    }

    @zzv
    public int getSearchFlags() {
        return this.zzb;
    }

    @NonNull
    @zzv
    public String toString() {
        String binaryString = Integer.toBinaryString(this.zzb);
        binaryString.getClass();
        if (binaryString.length() < 8) {
            StringBuilder sb = new StringBuilder(8);
            for (int length = binaryString.length(); length < 8; length++) {
                sb.append('0');
            }
            sb.append(binaryString);
            binaryString = sb.toString();
        }
        String str = this.zza;
        int i = this.zzc;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 52 + binaryString.length() + 8 + String.valueOf(i).length() + 1);
        sb2.append("AppRecommendationsRequest{androidId='");
        sb2.append(str);
        sb2.append("', searchFlags=");
        sb2.append(binaryString);
        sb2.append(", limit=");
        sb2.append(i);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    @zzv
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        ise.m(this.zza, "Android id is required");
        ise.o(this.zzb & 3, "Recommendation type is required");
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getAndroidId(), false);
        xoh.u(parcel, 2, getSearchFlags());
        xoh.u(parcel, 3, getLimit());
        xoh.b(parcel, iA);
    }
}
