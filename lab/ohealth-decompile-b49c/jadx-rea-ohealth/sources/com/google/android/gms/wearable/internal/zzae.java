package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzae extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzae> CREATOR = new zzaf();
    public final boolean zza;

    @Nullable
    public final List zzb;

    public zzae(boolean z, @Nullable List list) {
        this.zza = z;
        this.zzb = list;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzae.class == obj.getClass()) {
            zzae zzaeVar = (zzae) obj;
            if (this.zza == zzaeVar.zza && Objects.equals(this.zzb, zzaeVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        boolean z = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 59 + strValueOf.length() + 1);
        sb.append("AppWearDetailsParcelable{isWatchface=");
        sb.append(z);
        sb.append(", watchfaceCategories=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.zza;
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, z);
        xoh.J(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }
}
