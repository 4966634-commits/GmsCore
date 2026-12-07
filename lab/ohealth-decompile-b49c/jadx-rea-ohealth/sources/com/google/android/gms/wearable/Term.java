package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class Term extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Term> CREATOR = new zzw();
    private final int zza;
    private final String zzb;
    private final boolean zzc;
    private final String zzd;
    private final String zze;
    private final int zzf;

    public Term(int i, @NonNull String str, boolean z, @NonNull String str2, @NonNull String str3, int i2) {
        this.zza = i;
        this.zzd = str2;
        this.zzc = z;
        this.zzb = str;
        this.zze = str3;
        this.zzf = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.g(parcel, 3, this.zzc);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.H(parcel, 5, this.zze, false);
        xoh.u(parcel, 6, this.zzf);
        xoh.b(parcel, iA);
    }
}
