package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class VerificationInfo extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VerificationInfo> CREATOR = new zzh();
    private String zza;
    private final int zzb;
    private boolean zzc;

    public VerificationInfo(@NonNull String str, int i) {
        this(str, i, false);
    }

    @NonNull
    public String getPin() {
        return this.zza;
    }

    public int getVerificationStyle() {
        return this.zzb;
    }

    public boolean isPinFallbackSupported() {
        return this.zzc;
    }

    public void setPin(@NonNull String str) {
        this.zza = str;
    }

    public void setPinFallbackSupported(boolean z) {
        this.zzc = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, getPin(), false);
        xoh.u(parcel, 3, getVerificationStyle());
        xoh.g(parcel, 4, isPinFallbackSupported());
        xoh.b(parcel, iA);
    }

    public VerificationInfo(@NonNull String str, int i, boolean z) {
        this.zza = str;
        this.zzb = i;
        this.zzc = z;
    }
}
