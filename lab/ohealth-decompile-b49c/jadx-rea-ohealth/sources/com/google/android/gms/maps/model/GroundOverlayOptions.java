package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.mlr;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class GroundOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new mlr();
    public static final float NO_DIMENSION = -1.0f;
    private fm1 zza;

    @Nullable
    private LatLng zzb;
    private float zzc;
    private float zzd;

    @Nullable
    private LatLngBounds zze;
    private float zzf;
    private float zzg;
    private boolean zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private boolean zzl;

    public GroundOverlayOptions() {
        this.zzh = true;
        this.zzi = 0.0f;
        this.zzj = 0.5f;
        this.zzk = 0.5f;
        this.zzl = false;
    }

    private final GroundOverlayOptions zza(LatLng latLng, float f, float f2) {
        this.zzb = latLng;
        this.zzc = f;
        this.zzd = f2;
        return this;
    }

    @NonNull
    public GroundOverlayOptions anchor(float f, float f2) {
        this.zzj = f;
        this.zzk = f2;
        return this;
    }

    @NonNull
    public GroundOverlayOptions bearing(float f) {
        this.zzf = ((f % 360.0f) + 360.0f) % 360.0f;
        return this;
    }

    @NonNull
    public GroundOverlayOptions clickable(boolean z) {
        this.zzl = z;
        return this;
    }

    public float getAnchorU() {
        return this.zzj;
    }

    public float getAnchorV() {
        return this.zzk;
    }

    public float getBearing() {
        return this.zzf;
    }

    @Nullable
    public LatLngBounds getBounds() {
        return this.zze;
    }

    public float getHeight() {
        return this.zzd;
    }

    @NonNull
    public fm1 getImage() {
        return this.zza;
    }

    @Nullable
    public LatLng getLocation() {
        return this.zzb;
    }

    public float getTransparency() {
        return this.zzi;
    }

    public float getWidth() {
        return this.zzc;
    }

    public float getZIndex() {
        return this.zzg;
    }

    @NonNull
    public GroundOverlayOptions image(@NonNull fm1 fm1Var) {
        ise.m(fm1Var, "imageDescriptor must not be null");
        this.zza = fm1Var;
        return this;
    }

    public boolean isClickable() {
        return this.zzl;
    }

    public boolean isVisible() {
        return this.zzh;
    }

    @NonNull
    public GroundOverlayOptions position(@NonNull LatLng latLng, float f) {
        ise.s(this.zze == null, "Position has already been set using positionFromBounds");
        ise.b(latLng != null, "Location must be specified");
        ise.b(f >= 0.0f, "Width must be non-negative");
        zza(latLng, f, -1.0f);
        return this;
    }

    @NonNull
    public GroundOverlayOptions positionFromBounds(@NonNull LatLngBounds latLngBounds) {
        LatLng latLng = this.zzb;
        ise.s(latLng == null, "Position has already been set using position: ".concat(String.valueOf(latLng)));
        this.zze = latLngBounds;
        return this;
    }

    @NonNull
    public GroundOverlayOptions transparency(float f) {
        boolean z = false;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        ise.b(z, "Transparency must be in the range [0..1]");
        this.zzi = f;
        return this;
    }

    @NonNull
    public GroundOverlayOptions visible(boolean z) {
        this.zzh = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.t(parcel, 2, this.zza.a().asBinder(), false);
        xoh.F(parcel, 3, getLocation(), i, false);
        xoh.q(parcel, 4, getWidth());
        xoh.q(parcel, 5, getHeight());
        xoh.F(parcel, 6, getBounds(), i, false);
        xoh.q(parcel, 7, getBearing());
        xoh.q(parcel, 8, getZIndex());
        xoh.g(parcel, 9, isVisible());
        xoh.q(parcel, 10, getTransparency());
        xoh.q(parcel, 11, getAnchorU());
        xoh.q(parcel, 12, getAnchorV());
        xoh.g(parcel, 13, isClickable());
        xoh.b(parcel, iA);
    }

    @NonNull
    public GroundOverlayOptions zIndex(float f) {
        this.zzg = f;
        return this;
    }

    public GroundOverlayOptions(IBinder iBinder, LatLng latLng, float f, float f2, LatLngBounds latLngBounds, float f3, float f4, boolean z, float f5, float f6, float f7, boolean z2) {
        this.zzh = true;
        this.zzi = 0.0f;
        this.zzj = 0.5f;
        this.zzk = 0.5f;
        this.zzl = false;
        this.zza = new fm1(IObjectWrapper.Stub.asInterface(iBinder));
        this.zzb = latLng;
        this.zzc = f;
        this.zzd = f2;
        this.zze = latLngBounds;
        this.zzf = f3;
        this.zzg = f4;
        this.zzh = z;
        this.zzi = f5;
        this.zzj = f6;
        this.zzk = f7;
        this.zzl = z2;
    }

    @NonNull
    public GroundOverlayOptions position(@NonNull LatLng latLng, float f, float f2) {
        ise.s(this.zze == null, "Position has already been set using positionFromBounds");
        ise.b(latLng != null, "Location must be specified");
        ise.b(f >= 0.0f, "Width must be non-negative");
        ise.b(f2 >= 0.0f, "Height must be non-negative");
        zza(latLng, f, f2);
        return this;
    }
}
