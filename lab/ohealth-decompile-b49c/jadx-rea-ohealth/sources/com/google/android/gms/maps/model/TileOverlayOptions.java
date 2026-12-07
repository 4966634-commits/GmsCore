package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.maps.zzao;
import com.google.android.gms.internal.maps.zzap;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.tcn;
import com.oplus.aiunit.vision.vlq;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zkq;

/* loaded from: classes3.dex */
public final class TileOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new vlq();

    @Nullable
    private zzap zza;

    @Nullable
    private tcn zzb;
    private boolean zzc;
    private float zzd;
    private boolean zze;
    private float zzf;

    public TileOverlayOptions() {
        this.zzc = true;
        this.zze = true;
        this.zzf = 0.0f;
    }

    @NonNull
    public TileOverlayOptions fadeIn(boolean z) {
        this.zze = z;
        return this;
    }

    public boolean getFadeIn() {
        return this.zze;
    }

    @Nullable
    public tcn getTileProvider() {
        return this.zzb;
    }

    public float getTransparency() {
        return this.zzf;
    }

    public float getZIndex() {
        return this.zzd;
    }

    public boolean isVisible() {
        return this.zzc;
    }

    @NonNull
    public TileOverlayOptions tileProvider(@NonNull tcn tcnVar) {
        this.zzb = (tcn) ise.m(tcnVar, "tileProvider must not be null.");
        this.zza = new zzag(this, tcnVar);
        return this;
    }

    @NonNull
    public TileOverlayOptions transparency(float f) {
        boolean z = false;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        ise.b(z, "Transparency must be in the range [0..1]");
        this.zzf = f;
        return this;
    }

    @NonNull
    public TileOverlayOptions visible(boolean z) {
        this.zzc = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        zzap zzapVar = this.zza;
        xoh.t(parcel, 2, zzapVar == null ? null : zzapVar.asBinder(), false);
        xoh.g(parcel, 3, isVisible());
        xoh.q(parcel, 4, getZIndex());
        xoh.g(parcel, 5, getFadeIn());
        xoh.q(parcel, 6, getTransparency());
        xoh.b(parcel, iA);
    }

    @NonNull
    public TileOverlayOptions zIndex(float f) {
        this.zzd = f;
        return this;
    }

    public TileOverlayOptions(IBinder iBinder, boolean z, float f, boolean z2, float f2) {
        this.zzc = true;
        this.zze = true;
        this.zzf = 0.0f;
        zzap zzapVarZzc = zzao.zzc(iBinder);
        this.zza = zzapVarZzc;
        this.zzb = zzapVarZzc == null ? null : new zkq(this);
        this.zzc = z;
        this.zzd = f;
        this.zze = z2;
        this.zzf = f2;
    }
}
