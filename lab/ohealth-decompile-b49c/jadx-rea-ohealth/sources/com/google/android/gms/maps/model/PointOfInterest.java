package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.irs;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class PointOfInterest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PointOfInterest> CREATOR = new irs();

    @NonNull
    public final LatLng latLng;

    @NonNull
    public final String name;

    @NonNull
    public final String placeId;

    public PointOfInterest(@NonNull LatLng latLng, @NonNull String str, @NonNull String str2) {
        this.latLng = latLng;
        this.placeId = str;
        this.name = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        LatLng latLng = this.latLng;
        int iA = xoh.a(parcel);
        xoh.F(parcel, 2, latLng, i, false);
        xoh.H(parcel, 3, this.placeId, false);
        xoh.H(parcel, 4, this.name, false);
        xoh.b(parcel, iA);
    }
}
