package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzey> CREATOR = new zzez();
    private final String zza;
    private final int zzb;
    private final int zzc;

    public zzey(String str, int i, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 17 + length2 + 1 + String.valueOf(i2).length() + 1);
        sb.append("ConnectionEvent[");
        sb.append(str);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(i);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(i2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.u(parcel, 2, this.zzb);
        xoh.u(parcel, 3, this.zzc);
        xoh.b(parcel, iA);
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
