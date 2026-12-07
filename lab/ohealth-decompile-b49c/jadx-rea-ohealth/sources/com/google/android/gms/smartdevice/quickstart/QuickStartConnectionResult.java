package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.smartdevice.postsetup.ConnectionHint;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class QuickStartConnectionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<QuickStartConnectionResult> CREATOR = new zzd();

    @ConnectionHint.UserVerificationStatus
    private final int zza;

    public QuickStartConnectionResult(@ConnectionHint.UserVerificationStatus int i) {
        this.zza = i;
    }

    @ConnectionHint.UserVerificationStatus
    public int getUserVerificationStatus() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getUserVerificationStatus());
        xoh.b(parcel, iA);
    }
}
