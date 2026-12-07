package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.List;
import java.util.Objects;

@zzv
/* loaded from: classes3.dex */
public final class ConnectionDelayFilters extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionDelayFilters> CREATOR = new zzm();

    @Nullable
    private final List zza;

    @zzv
    public static abstract class Builder {
        @NonNull
        @zzv
        public abstract ConnectionDelayFilters build();

        @NonNull
        @zzv
        public abstract Builder setDataItemFilters(@Nullable List<DataItemFilter> list);
    }

    public ConnectionDelayFilters(@Nullable List list) {
        this.zza = list;
    }

    @NonNull
    @zzv
    public static Builder builder() {
        return new zzf();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof ConnectionDelayFilters) {
            return Objects.equals(this.zza, ((ConnectionDelayFilters) obj).zza);
        }
        return false;
    }

    @Nullable
    @zzv
    public List<DataItemFilter> getDataItemFilters() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hash(this.zza);
    }

    @NonNull
    @zzv
    public String toString() {
        com.google.android.gms.internal.wearable_oem.zzag zzagVarZza = com.google.android.gms.internal.wearable_oem.zzah.zza(this);
        zzagVarZza.zza("dataItemFilters", this.zza);
        return zzagVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getDataItemFilters(), false);
        xoh.b(parcel, iA);
    }

    @NonNull
    @zzv
    public static Builder builder(@NonNull ConnectionDelayFilters connectionDelayFilters) {
        return new zzf(connectionDelayFilters);
    }
}
