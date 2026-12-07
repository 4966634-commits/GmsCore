package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.AmsEntityUpdate;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzo extends AbstractSafeParcelable implements AmsEntityUpdate {
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();
    private final byte zza;
    private final byte zzb;
    private final String zzc;

    public zzo(byte b, byte b2, String str) {
        this.zza = b;
        this.zzb = b2;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzo.class != obj.getClass()) {
            return false;
        }
        zzo zzoVar = (zzo) obj;
        return this.zza == zzoVar.zza && this.zzb == zzoVar.zzb && this.zzc.equals(zzoVar.zzc);
    }

    public final int hashCode() {
        return ((((this.zza + 31) * 31) + this.zzb) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        byte b = this.zza;
        int length = String.valueOf((int) b).length();
        byte b2 = this.zzb;
        int length2 = String.valueOf((int) b2).length();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(length + 53 + length2 + 10 + String.valueOf(str).length() + 2);
        sb.append("AmsEntityUpdateParcelable{, mEntityId=");
        sb.append((int) b);
        sb.append(", mAttributeId=");
        sb.append((int) b2);
        sb.append(", mValue='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.k(parcel, 2, this.zza);
        xoh.k(parcel, 3, this.zzb);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.b(parcel, iA);
    }
}
