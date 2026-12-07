package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class WifiConnectionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WifiConnectionResult> CREATOR = new zzh();
    private final int zza;

    public WifiConnectionResult(int i) {
        this.zza = i;
    }

    public int getStatus() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getStatus());
        xoh.b(parcel, iA);
    }
}
