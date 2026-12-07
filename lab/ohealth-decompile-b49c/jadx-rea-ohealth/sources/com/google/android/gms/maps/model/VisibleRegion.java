package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.jmq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class VisibleRegion extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new jmq();

    @NonNull
    public final LatLng farLeft;

    @NonNull
    public final LatLng farRight;

    @NonNull
    public final LatLngBounds latLngBounds;

    @NonNull
    public final LatLng nearLeft;

    @NonNull
    public final LatLng nearRight;

    public VisibleRegion(@NonNull LatLng latLng, @NonNull LatLng latLng2, @NonNull LatLng latLng3, @NonNull LatLng latLng4, @NonNull LatLngBounds latLngBounds) {
        this.nearLeft = latLng;
        this.nearRight = latLng2;
        this.farLeft = latLng3;
        this.farRight = latLng4;
        this.latLngBounds = latLngBounds;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.nearLeft.equals(visibleRegion.nearLeft) && this.nearRight.equals(visibleRegion.nearRight) && this.farLeft.equals(visibleRegion.farLeft) && this.farRight.equals(visibleRegion.farRight) && this.latLngBounds.equals(visibleRegion.latLngBounds);
    }

    public int hashCode() {
        return icd.b(this.nearLeft, this.nearRight, this.farLeft, this.farRight, this.latLngBounds);
    }

    @NonNull
    public String toString() {
        return icd.c(this).a("nearLeft", this.nearLeft).a("nearRight", this.nearRight).a("farLeft", this.farLeft).a("farRight", this.farRight).a("latLngBounds", this.latLngBounds).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        LatLng latLng = this.nearLeft;
        int iA = xoh.a(parcel);
        xoh.F(parcel, 2, latLng, i, false);
        xoh.F(parcel, 3, this.nearRight, i, false);
        xoh.F(parcel, 4, this.farLeft, i, false);
        xoh.F(parcel, 5, this.farRight, i, false);
        xoh.F(parcel, 6, this.latLngBounds, i, false);
        xoh.b(parcel, iA);
    }
}
