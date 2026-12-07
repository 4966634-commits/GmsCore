package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.qxq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zza extends AbstractSafeParcelable {
    private final String packageName;
    public static final zza zzlb = new zza("com.google.android.gms");
    public static final Parcelable.Creator<zza> CREATOR = new qxq();

    public zza(String str) {
        this.packageName = (String) ise.l(str);
    }

    public static zza zza(String str) {
        return "com.google.android.gms".equals(str) ? zzlb : new zza(str);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zza) {
            return this.packageName.equals(((zza) obj).packageName);
        }
        return false;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int hashCode() {
        return this.packageName.hashCode();
    }

    public final String toString() {
        return String.format("Application{%s}", this.packageName);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.packageName, false);
        xoh.b(parcel, iA);
    }
}
