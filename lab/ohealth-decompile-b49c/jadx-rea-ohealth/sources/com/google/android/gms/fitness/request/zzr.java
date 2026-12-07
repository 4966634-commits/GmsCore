package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzbl;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.pzs;
import com.oplus.aiunit.vision.xoh;

@Deprecated
/* loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new pzs();
    private final String name;
    private final com.google.android.gms.internal.fitness.zzbi zzrj;

    public zzr(String str, IBinder iBinder) {
        this.name = str;
        this.zzrj = zzbl.zze(iBinder);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != this) {
            return (obj instanceof zzr) && icd.a(this.name, ((zzr) obj).name);
        }
        return true;
    }

    public final int hashCode() {
        return icd.b(this.name);
    }

    public final String toString() {
        return icd.c(this).a("name", this.name).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.name, false);
        xoh.t(parcel, 3, this.zzrj.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzr(String str, com.google.android.gms.internal.fitness.zzbi zzbiVar) {
        this.name = str;
        this.zzrj = zzbiVar;
    }
}
