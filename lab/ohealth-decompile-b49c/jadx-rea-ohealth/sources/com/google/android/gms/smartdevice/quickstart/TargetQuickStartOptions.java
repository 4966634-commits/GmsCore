package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class TargetQuickStartOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TargetQuickStartOptions> CREATOR = new zzg();
    private boolean zza;
    private boolean zzb;
    private String zzc;
    private long zzd;
    private String zze;

    public TargetQuickStartOptions() {
        this(false, false, null, -1L, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, this.zza);
        xoh.g(parcel, 2, this.zzb);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.z(parcel, 4, this.zzd);
        xoh.H(parcel, 5, this.zze, false);
        xoh.b(parcel, iA);
    }

    public TargetQuickStartOptions(boolean z, boolean z2, @NonNull String str, long j, @NonNull String str2) {
        this.zza = z;
        this.zzb = z2;
        this.zzc = str;
        this.zzd = j;
        this.zze = str2;
    }
}
