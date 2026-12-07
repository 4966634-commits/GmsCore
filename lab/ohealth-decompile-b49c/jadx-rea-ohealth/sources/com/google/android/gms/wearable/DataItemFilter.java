package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.Objects;

@zzv
/* loaded from: classes3.dex */
public class DataItemFilter extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DataItemFilter> CREATOR = new zzp();
    private final Uri zza;
    private final int zzb;

    @zzv
    public static abstract class Builder {
        @NonNull
        @zzv
        public abstract DataItemFilter build();

        @NonNull
        @zzv
        public abstract Builder setFilterType(int i);

        @NonNull
        @zzv
        public abstract Builder setUri(@NonNull Uri uri);
    }

    public DataItemFilter(@NonNull Uri uri, int i) {
        this.zza = uri;
        this.zzb = i;
    }

    @NonNull
    @zzv
    public static Builder builder() {
        return new zzh();
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof DataItemFilter)) {
            return false;
        }
        DataItemFilter dataItemFilter = (DataItemFilter) obj;
        return Objects.equals(this.zza, dataItemFilter.zza) && this.zzb == dataItemFilter.zzb;
    }

    @zzv
    public int getFilterType() {
        return this.zzb;
    }

    @NonNull
    @zzv
    public Uri getUri() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb));
    }

    @NonNull
    @zzv
    public String toString() {
        com.google.android.gms.internal.wearable_oem.zzag zzagVarZza = com.google.android.gms.internal.wearable_oem.zzah.zza(this);
        zzagVarZza.zza("uri", this.zza);
        zzagVarZza.zzb("filterType", this.zzb);
        return zzagVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getUri(), i, false);
        xoh.u(parcel, 2, getFilterType());
        xoh.b(parcel, iA);
    }

    @NonNull
    @zzv
    public static Builder builder(@NonNull DataItemFilter dataItemFilter) {
        return new zzh(dataItemFilter);
    }
}
