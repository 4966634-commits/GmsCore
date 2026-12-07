package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.gsq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new gsq();
    private final String zza;

    @Deprecated
    private final int zzb;
    private final long zzc;

    public Feature(@NonNull String str, int i, long j) {
        this.zza = str;
        this.zzb = i;
        this.zzc = j;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((getName() != null && getName().equals(feature.getName())) || (getName() == null && feature.getName() == null)) && getVersion() == feature.getVersion()) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String getName() {
        return this.zza;
    }

    public long getVersion() {
        long j = this.zzc;
        return j == -1 ? this.zzb : j;
    }

    public final int hashCode() {
        return icd.b(getName(), Long.valueOf(getVersion()));
    }

    @NonNull
    public final String toString() {
        icd.a aVarC = icd.c(this);
        aVarC.a("name", getName());
        aVarC.a("version", Long.valueOf(getVersion()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getName(), false);
        xoh.u(parcel, 2, this.zzb);
        xoh.z(parcel, 3, getVersion());
        xoh.b(parcel, iA);
    }

    public Feature(@NonNull String str, long j) {
        this.zza = str;
        this.zzc = j;
        this.zzb = -1;
    }
}
