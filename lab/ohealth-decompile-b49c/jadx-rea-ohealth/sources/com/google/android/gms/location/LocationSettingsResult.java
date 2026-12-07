package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.miq;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements p2h {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new miq();
    private final Status zza;

    @Nullable
    private final LocationSettingsStates zzb;

    public LocationSettingsResult(@NonNull Status status, @Nullable LocationSettingsStates locationSettingsStates) {
        this.zza = status;
        this.zzb = locationSettingsStates;
    }

    @Nullable
    public LocationSettingsStates getLocationSettingsStates() {
        return this.zzb;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @NonNull
    public Status getStatus() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getStatus(), i, false);
        xoh.F(parcel, 2, getLocationSettingsStates(), i, false);
        xoh.b(parcel, iA);
    }
}
