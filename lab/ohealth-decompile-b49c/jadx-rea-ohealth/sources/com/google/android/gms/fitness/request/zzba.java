package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzci;
import com.google.android.gms.internal.fitness.zzcl;
import com.oplus.aiunit.vision.htq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzba extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzba> CREATOR = new htq();

    @Nullable
    private final String name;

    @Nullable
    private final String zzod;

    @Nullable
    private final zzci zzsm;

    public zzba(@Nullable String str, @Nullable String str2, @Nullable IBinder iBinder) {
        this.name = str;
        this.zzod = str2;
        this.zzsm = iBinder == null ? null : zzcl.zzi(iBinder);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzba)) {
            return false;
        }
        zzba zzbaVar = (zzba) obj;
        return icd.a(this.name, zzbaVar.name) && icd.a(this.zzod, zzbaVar.zzod);
    }

    public final int hashCode() {
        return icd.b(this.name, this.zzod);
    }

    public final String toString() {
        return icd.c(this).a("name", this.name).a("identifier", this.zzod).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.name, false);
        xoh.H(parcel, 2, this.zzod, false);
        zzci zzciVar = this.zzsm;
        xoh.t(parcel, 3, zzciVar == null ? null : zzciVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzba(@Nullable String str, @Nullable String str2, @Nullable zzci zzciVar) {
        this.name = str;
        this.zzod = str2;
        this.zzsm = zzciVar;
    }
}
