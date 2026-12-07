package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.r5t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new r5t();
    public final float bearing;
    public final float tilt;

    public static final class a {
        public float a;
        public float b;

        public a() {
        }

        @NonNull
        public a a(float f) {
            this.a = f;
            return this;
        }

        @NonNull
        public StreetViewPanoramaOrientation b() {
            return new StreetViewPanoramaOrientation(this.b, this.a);
        }

        @NonNull
        public a c(float f) {
            this.b = f;
            return this;
        }

        public a(@NonNull StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
            ise.m(streetViewPanoramaOrientation, "StreetViewPanoramaOrientation must not be null.");
            this.a = streetViewPanoramaOrientation.bearing;
            this.b = streetViewPanoramaOrientation.tilt;
        }
    }

    public StreetViewPanoramaOrientation(float f, float f2) {
        boolean z = false;
        if (f >= -90.0f && f <= 90.0f) {
            z = true;
        }
        ise.b(z, "Tilt needs to be between -90 and 90 inclusive: " + f);
        this.tilt = f + 0.0f;
        this.bearing = (((double) f2) <= AudioStats.AUDIO_AMPLITUDE_NONE ? (f2 % 360.0f) + 360.0f : f2) % 360.0f;
    }

    @NonNull
    public static a builder() {
        return new a();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        return Float.floatToIntBits(this.tilt) == Float.floatToIntBits(streetViewPanoramaOrientation.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(streetViewPanoramaOrientation.bearing);
    }

    public int hashCode() {
        return icd.b(Float.valueOf(this.tilt), Float.valueOf(this.bearing));
    }

    @NonNull
    public String toString() {
        return icd.c(this).a("tilt", Float.valueOf(this.tilt)).a("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        float f = this.tilt;
        int iA = xoh.a(parcel);
        xoh.q(parcel, 2, f);
        xoh.q(parcel, 3, this.bearing);
        xoh.b(parcel, iA);
    }

    @NonNull
    public static a builder(@NonNull StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
        return new a(streetViewPanoramaOrientation);
    }
}
