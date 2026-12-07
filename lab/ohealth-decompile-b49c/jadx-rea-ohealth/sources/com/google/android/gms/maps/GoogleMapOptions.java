package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.njq;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zgq;

/* loaded from: classes3.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new njq();
    private static final Integer zza = Integer.valueOf(Color.argb(255, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, 225));

    @Nullable
    private Boolean zzb;

    @Nullable
    private Boolean zzc;
    private int zzd;

    @Nullable
    private CameraPosition zze;

    @Nullable
    private Boolean zzf;

    @Nullable
    private Boolean zzg;

    @Nullable
    private Boolean zzh;

    @Nullable
    private Boolean zzi;

    @Nullable
    private Boolean zzj;

    @Nullable
    private Boolean zzk;

    @Nullable
    private Boolean zzl;

    @Nullable
    private Boolean zzm;

    @Nullable
    private Boolean zzn;

    @Nullable
    private Float zzo;

    @Nullable
    private Float zzp;

    @Nullable
    private LatLngBounds zzq;

    @Nullable
    private Boolean zzr;

    @Nullable
    @ColorInt
    private Integer zzs;

    @Nullable
    private String zzt;

    public GoogleMapOptions() {
        this.zzd = -1;
        this.zzo = null;
        this.zzp = null;
        this.zzq = null;
        this.zzs = null;
        this.zzt = null;
    }

    @Nullable
    public static GoogleMapOptions createFromAttributes(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        String string;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i = R$styleable.MapAttrs_mapType;
        if (typedArrayObtainAttributes.hasValue(i)) {
            googleMapOptions.mapType(typedArrayObtainAttributes.getInt(i, -1));
        }
        int i2 = R$styleable.MapAttrs_zOrderOnTop;
        if (typedArrayObtainAttributes.hasValue(i2)) {
            googleMapOptions.zOrderOnTop(typedArrayObtainAttributes.getBoolean(i2, false));
        }
        int i3 = R$styleable.MapAttrs_useViewLifecycle;
        if (typedArrayObtainAttributes.hasValue(i3)) {
            googleMapOptions.useViewLifecycleInFragment(typedArrayObtainAttributes.getBoolean(i3, false));
        }
        int i4 = R$styleable.MapAttrs_uiCompass;
        if (typedArrayObtainAttributes.hasValue(i4)) {
            googleMapOptions.compassEnabled(typedArrayObtainAttributes.getBoolean(i4, true));
        }
        int i5 = R$styleable.MapAttrs_uiRotateGestures;
        if (typedArrayObtainAttributes.hasValue(i5)) {
            googleMapOptions.rotateGesturesEnabled(typedArrayObtainAttributes.getBoolean(i5, true));
        }
        int i6 = R$styleable.MapAttrs_uiScrollGesturesDuringRotateOrZoom;
        if (typedArrayObtainAttributes.hasValue(i6)) {
            googleMapOptions.scrollGesturesEnabledDuringRotateOrZoom(typedArrayObtainAttributes.getBoolean(i6, true));
        }
        int i7 = R$styleable.MapAttrs_uiScrollGestures;
        if (typedArrayObtainAttributes.hasValue(i7)) {
            googleMapOptions.scrollGesturesEnabled(typedArrayObtainAttributes.getBoolean(i7, true));
        }
        int i8 = R$styleable.MapAttrs_uiTiltGestures;
        if (typedArrayObtainAttributes.hasValue(i8)) {
            googleMapOptions.tiltGesturesEnabled(typedArrayObtainAttributes.getBoolean(i8, true));
        }
        int i9 = R$styleable.MapAttrs_uiZoomGestures;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            googleMapOptions.zoomGesturesEnabled(typedArrayObtainAttributes.getBoolean(i9, true));
        }
        int i10 = R$styleable.MapAttrs_uiZoomControls;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            googleMapOptions.zoomControlsEnabled(typedArrayObtainAttributes.getBoolean(i10, true));
        }
        int i11 = R$styleable.MapAttrs_liteMode;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.liteMode(typedArrayObtainAttributes.getBoolean(i11, false));
        }
        int i12 = R$styleable.MapAttrs_uiMapToolbar;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.mapToolbarEnabled(typedArrayObtainAttributes.getBoolean(i12, true));
        }
        int i13 = R$styleable.MapAttrs_ambientEnabled;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.ambientEnabled(typedArrayObtainAttributes.getBoolean(i13, false));
        }
        int i14 = R$styleable.MapAttrs_cameraMinZoomPreference;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.minZoomPreference(typedArrayObtainAttributes.getFloat(i14, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.maxZoomPreference(typedArrayObtainAttributes.getFloat(R$styleable.MapAttrs_cameraMaxZoomPreference, Float.POSITIVE_INFINITY));
        }
        int i15 = R$styleable.MapAttrs_backgroundColor;
        if (typedArrayObtainAttributes.hasValue(i15)) {
            googleMapOptions.backgroundColor(Integer.valueOf(typedArrayObtainAttributes.getColor(i15, zza.intValue())));
        }
        int i16 = R$styleable.MapAttrs_mapId;
        if (typedArrayObtainAttributes.hasValue(i16) && (string = typedArrayObtainAttributes.getString(i16)) != null && !string.isEmpty()) {
            googleMapOptions.mapId(string);
        }
        googleMapOptions.latLngBoundsForCameraTarget(zzb(context, attributeSet));
        googleMapOptions.camera(zza(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    @Nullable
    public static CameraPosition zza(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        int i = R$styleable.MapAttrs_cameraTargetLat;
        LatLng latLng = new LatLng(typedArrayObtainAttributes.hasValue(i) ? typedArrayObtainAttributes.getFloat(i, 0.0f) : 0.0f, typedArrayObtainAttributes.hasValue(R$styleable.MapAttrs_cameraTargetLng) ? typedArrayObtainAttributes.getFloat(r0, 0.0f) : 0.0f);
        CameraPosition.a aVarBuilder = CameraPosition.builder();
        aVarBuilder.c(latLng);
        int i2 = R$styleable.MapAttrs_cameraZoom;
        if (typedArrayObtainAttributes.hasValue(i2)) {
            aVarBuilder.e(typedArrayObtainAttributes.getFloat(i2, 0.0f));
        }
        int i3 = R$styleable.MapAttrs_cameraBearing;
        if (typedArrayObtainAttributes.hasValue(i3)) {
            aVarBuilder.a(typedArrayObtainAttributes.getFloat(i3, 0.0f));
        }
        int i4 = R$styleable.MapAttrs_cameraTilt;
        if (typedArrayObtainAttributes.hasValue(i4)) {
            aVarBuilder.d(typedArrayObtainAttributes.getFloat(i4, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return aVarBuilder.b();
    }

    @Nullable
    public static LatLngBounds zzb(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R$styleable.MapAttrs);
        int i = R$styleable.MapAttrs_latLngBoundsSouthWestLatitude;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i, 0.0f)) : null;
        int i2 = R$styleable.MapAttrs_latLngBoundsSouthWestLongitude;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i2) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i2, 0.0f)) : null;
        int i3 = R$styleable.MapAttrs_latLngBoundsNorthEastLatitude;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i3) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i3, 0.0f)) : null;
        int i4 = R$styleable.MapAttrs_latLngBoundsNorthEastLongitude;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i4) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i4, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    @NonNull
    public GoogleMapOptions ambientEnabled(boolean z) {
        this.zzn = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions backgroundColor(@Nullable @ColorInt Integer num) {
        this.zzs = num;
        return this;
    }

    @NonNull
    public GoogleMapOptions camera(@Nullable CameraPosition cameraPosition) {
        this.zze = cameraPosition;
        return this;
    }

    @NonNull
    public GoogleMapOptions compassEnabled(boolean z) {
        this.zzg = Boolean.valueOf(z);
        return this;
    }

    @Nullable
    public Boolean getAmbientEnabled() {
        return this.zzn;
    }

    @Nullable
    @ColorInt
    public Integer getBackgroundColor() {
        return this.zzs;
    }

    @Nullable
    public CameraPosition getCamera() {
        return this.zze;
    }

    @Nullable
    public Boolean getCompassEnabled() {
        return this.zzg;
    }

    @Nullable
    public LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.zzq;
    }

    @Nullable
    public Boolean getLiteMode() {
        return this.zzl;
    }

    @Nullable
    public String getMapId() {
        return this.zzt;
    }

    @Nullable
    public Boolean getMapToolbarEnabled() {
        return this.zzm;
    }

    public int getMapType() {
        return this.zzd;
    }

    @Nullable
    public Float getMaxZoomPreference() {
        return this.zzp;
    }

    @Nullable
    public Float getMinZoomPreference() {
        return this.zzo;
    }

    @Nullable
    public Boolean getRotateGesturesEnabled() {
        return this.zzk;
    }

    @Nullable
    public Boolean getScrollGesturesEnabled() {
        return this.zzh;
    }

    @Nullable
    public Boolean getScrollGesturesEnabledDuringRotateOrZoom() {
        return this.zzr;
    }

    @Nullable
    public Boolean getTiltGesturesEnabled() {
        return this.zzj;
    }

    @Nullable
    public Boolean getUseViewLifecycleInFragment() {
        return this.zzc;
    }

    @Nullable
    public Boolean getZOrderOnTop() {
        return this.zzb;
    }

    @Nullable
    public Boolean getZoomControlsEnabled() {
        return this.zzf;
    }

    @Nullable
    public Boolean getZoomGesturesEnabled() {
        return this.zzi;
    }

    @NonNull
    public GoogleMapOptions latLngBoundsForCameraTarget(@Nullable LatLngBounds latLngBounds) {
        this.zzq = latLngBounds;
        return this;
    }

    @NonNull
    public GoogleMapOptions liteMode(boolean z) {
        this.zzl = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions mapId(@NonNull String str) {
        this.zzt = str;
        return this;
    }

    @NonNull
    public GoogleMapOptions mapToolbarEnabled(boolean z) {
        this.zzm = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions mapType(int i) {
        this.zzd = i;
        return this;
    }

    @NonNull
    public GoogleMapOptions maxZoomPreference(float f) {
        this.zzp = Float.valueOf(f);
        return this;
    }

    @NonNull
    public GoogleMapOptions minZoomPreference(float f) {
        this.zzo = Float.valueOf(f);
        return this;
    }

    @NonNull
    public GoogleMapOptions rotateGesturesEnabled(boolean z) {
        this.zzk = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions scrollGesturesEnabled(boolean z) {
        this.zzh = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions scrollGesturesEnabledDuringRotateOrZoom(boolean z) {
        this.zzr = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions tiltGesturesEnabled(boolean z) {
        this.zzj = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public String toString() {
        return icd.c(this).a("MapType", Integer.valueOf(this.zzd)).a("LiteMode", this.zzl).a("Camera", this.zze).a("CompassEnabled", this.zzg).a("ZoomControlsEnabled", this.zzf).a("ScrollGesturesEnabled", this.zzh).a("ZoomGesturesEnabled", this.zzi).a("TiltGesturesEnabled", this.zzj).a("RotateGesturesEnabled", this.zzk).a("ScrollGesturesEnabledDuringRotateOrZoom", this.zzr).a("MapToolbarEnabled", this.zzm).a("AmbientEnabled", this.zzn).a("MinZoomPreference", this.zzo).a("MaxZoomPreference", this.zzp).a("BackgroundColor", this.zzs).a("LatLngBoundsForCameraTarget", this.zzq).a("ZOrderOnTop", this.zzb).a("UseViewLifecycleInFragment", this.zzc).toString();
    }

    @NonNull
    public GoogleMapOptions useViewLifecycleInFragment(boolean z) {
        this.zzc = Boolean.valueOf(z);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.k(parcel, 2, zgq.a(this.zzb));
        xoh.k(parcel, 3, zgq.a(this.zzc));
        xoh.u(parcel, 4, getMapType());
        xoh.F(parcel, 5, getCamera(), i, false);
        xoh.k(parcel, 6, zgq.a(this.zzf));
        xoh.k(parcel, 7, zgq.a(this.zzg));
        xoh.k(parcel, 8, zgq.a(this.zzh));
        xoh.k(parcel, 9, zgq.a(this.zzi));
        xoh.k(parcel, 10, zgq.a(this.zzj));
        xoh.k(parcel, 11, zgq.a(this.zzk));
        xoh.k(parcel, 12, zgq.a(this.zzl));
        xoh.k(parcel, 14, zgq.a(this.zzm));
        xoh.k(parcel, 15, zgq.a(this.zzn));
        xoh.s(parcel, 16, getMinZoomPreference(), false);
        xoh.s(parcel, 17, getMaxZoomPreference(), false);
        xoh.F(parcel, 18, getLatLngBoundsForCameraTarget(), i, false);
        xoh.k(parcel, 19, zgq.a(this.zzr));
        xoh.x(parcel, 20, getBackgroundColor(), false);
        xoh.H(parcel, 21, getMapId(), false);
        xoh.b(parcel, iA);
    }

    @NonNull
    public GoogleMapOptions zOrderOnTop(boolean z) {
        this.zzb = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions zoomControlsEnabled(boolean z) {
        this.zzf = Boolean.valueOf(z);
        return this;
    }

    @NonNull
    public GoogleMapOptions zoomGesturesEnabled(boolean z) {
        this.zzi = Boolean.valueOf(z);
        return this;
    }

    public GoogleMapOptions(byte b, byte b2, int i, @Nullable CameraPosition cameraPosition, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9, byte b10, byte b11, @Nullable Float f, @Nullable Float f2, @Nullable LatLngBounds latLngBounds, byte b12, @Nullable @ColorInt Integer num, @Nullable String str) {
        this.zzd = -1;
        this.zzo = null;
        this.zzp = null;
        this.zzq = null;
        this.zzs = null;
        this.zzt = null;
        this.zzb = zgq.b(b);
        this.zzc = zgq.b(b2);
        this.zzd = i;
        this.zze = cameraPosition;
        this.zzf = zgq.b(b3);
        this.zzg = zgq.b(b4);
        this.zzh = zgq.b(b5);
        this.zzi = zgq.b(b6);
        this.zzj = zgq.b(b7);
        this.zzk = zgq.b(b8);
        this.zzl = zgq.b(b9);
        this.zzm = zgq.b(b10);
        this.zzn = zgq.b(b11);
        this.zzo = f;
        this.zzp = f2;
        this.zzq = latLngBounds;
        this.zzr = zgq.b(b12);
        this.zzs = num;
        this.zzt = str;
    }
}
