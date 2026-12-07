package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.krq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class Cap extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Cap> CREATOR = new krq();
    private static final String zza = "Cap";
    private final int zzb;

    @Nullable
    private final fm1 zzc;

    @Nullable
    private final Float zzd;

    public Cap(int i) {
        this(i, (fm1) null, (Float) null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.zzb == cap.zzb && icd.a(this.zzc, cap.zzc) && icd.a(this.zzd, cap.zzd);
    }

    public int hashCode() {
        return icd.b(Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    @NonNull
    public String toString() {
        return "[Cap: type=" + this.zzb + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zzb;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        fm1 fm1Var = this.zzc;
        xoh.t(parcel, 3, fm1Var == null ? null : fm1Var.a().asBinder(), false);
        xoh.s(parcel, 4, this.zzd, false);
        xoh.b(parcel, iA);
    }

    public final Cap zza() {
        int i = this.zzb;
        if (i == 0) {
            return new ButtCap();
        }
        if (i == 1) {
            return new SquareCap();
        }
        if (i == 2) {
            return new RoundCap();
        }
        if (i == 3) {
            ise.s(this.zzc != null, "bitmapDescriptor must not be null");
            ise.s(this.zzd != null, "bitmapRefWidth must not be null");
            return new CustomCap(this.zzc, this.zzd.floatValue());
        }
        Log.w(zza, "Unknown Cap type: " + i);
        return this;
    }

    public Cap(int i, @Nullable IBinder iBinder, @Nullable Float f) {
        this(i, iBinder == null ? null : new fm1(IObjectWrapper.Stub.asInterface(iBinder)), f);
    }

    private Cap(int i, @Nullable fm1 fm1Var, @Nullable Float f) {
        boolean z = f != null && f.floatValue() > 0.0f;
        if (i == 3) {
            z = fm1Var != null && z;
            i = 3;
        }
        ise.b(z, String.format("Invalid Cap: type=%s bitmapDescriptor=%s bitmapRefWidth=%s", Integer.valueOf(i), fm1Var, f));
        this.zzb = i;
        this.zzc = fm1Var;
        this.zzd = f;
    }

    public Cap(@NonNull fm1 fm1Var, float f) {
        this(3, fm1Var, Float.valueOf(f));
    }
}
