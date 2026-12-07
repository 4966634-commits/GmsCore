package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

@zzv
/* loaded from: classes3.dex */
public class ConnectionRestrictions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionRestrictions> CREATOR = new zzo();

    @Nullable
    private final List zza;

    @Nullable
    private final List zzb;

    @Nullable
    private final List zzc;

    @zzv
    public static abstract class Builder {
        @NonNull
        @zzv
        public abstract ConnectionRestrictions build();

        @NonNull
        @zzv
        public abstract Builder setAllowedCapabilities(@Nullable List<String> list);

        @NonNull
        @zzv
        public abstract Builder setAllowedDataItemFilters(@Nullable List<DataItemFilter> list);

        @NonNull
        @zzv
        public abstract Builder setAllowedPackages(@Nullable List<String> list);
    }

    public ConnectionRestrictions(@Nullable List list, @Nullable List list2, @Nullable List list3) {
        this.zza = list;
        this.zzb = list2;
        this.zzc = list3;
    }

    @NonNull
    @zzv
    public static Builder builder() {
        return new zzg();
    }

    @Nullable
    @zzv
    public List<String> getAllowedCapabilities() {
        return this.zzb;
    }

    @Nullable
    @zzv
    public List<DataItemFilter> getAllowedDataItemFilters() {
        return this.zza;
    }

    @Nullable
    @zzv
    public List<String> getAllowedPackages() {
        return this.zzc;
    }

    @NonNull
    @zzv
    public String toString() {
        com.google.android.gms.internal.wearable_oem.zzag zzagVarZza = com.google.android.gms.internal.wearable_oem.zzah.zza(this);
        zzagVarZza.zza("allowedDataItemFilters", this.zza);
        zzagVarZza.zza("allowedCapabilities", this.zzb);
        zzagVarZza.zza("allowedPackages", this.zzc);
        return zzagVarZza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getAllowedDataItemFilters(), false);
        xoh.J(parcel, 2, getAllowedCapabilities(), false);
        xoh.J(parcel, 3, getAllowedPackages(), false);
        xoh.b(parcel, iA);
    }

    @NonNull
    @zzv
    public static Builder builder(@NonNull ConnectionRestrictions connectionRestrictions) {
        return new zzg(connectionRestrictions);
    }
}
