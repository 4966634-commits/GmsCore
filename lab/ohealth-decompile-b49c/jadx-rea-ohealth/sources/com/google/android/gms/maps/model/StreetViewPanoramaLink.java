package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.m2t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new m2t();
    public final float bearing;

    @NonNull
    public final String panoId;

    public StreetViewPanoramaLink(@NonNull String str, float f) {
        this.panoId = str;
        this.bearing = (((double) f) <= AudioStats.AUDIO_AMPLITUDE_NONE ? (f % 360.0f) + 360.0f : f) % 360.0f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        return this.panoId.equals(streetViewPanoramaLink.panoId) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(streetViewPanoramaLink.bearing);
    }

    public int hashCode() {
        return icd.b(this.panoId, Float.valueOf(this.bearing));
    }

    @NonNull
    public String toString() {
        return icd.c(this).a("panoId", this.panoId).a("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        String str = this.panoId;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, str, false);
        xoh.q(parcel, 3, this.bearing);
        xoh.b(parcel, iA);
    }
}
