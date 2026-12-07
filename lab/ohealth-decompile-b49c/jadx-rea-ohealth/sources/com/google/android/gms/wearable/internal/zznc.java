package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.xoh;
import java.time.Duration;

/* loaded from: classes3.dex */
public final class zznc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zznc> CREATOR = new zznd();
    private final String zza;
    private final int zzb;
    private final long zzc;

    public zznc(String str, int i, long j) {
        this.zza = str;
        this.zzb = i;
        this.zzc = j;
    }

    public final String toString() {
        String strValueOf = String.valueOf(Duration.ofMillis(this.zzc));
        String str = this.zza;
        int length = String.valueOf(str).length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i).length() + 1 + strValueOf.length() + 1);
        sb.append("RequestConnection[");
        sb.append(str);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(i);
        sb.append(Consistents.CONTACT_DOS);
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, str, false);
        xoh.u(parcel, 2, this.zzb);
        xoh.z(parcel, 3, this.zzc);
        xoh.b(parcel, iA);
    }
}
