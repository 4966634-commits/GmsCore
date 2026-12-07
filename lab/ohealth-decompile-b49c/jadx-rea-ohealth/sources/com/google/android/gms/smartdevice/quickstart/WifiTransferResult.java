package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class WifiTransferResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WifiTransferResult> CREATOR = new zzk();
    private final WifiNetworkDetails zza;

    public WifiTransferResult(@NonNull WifiNetworkDetails wifiNetworkDetails) {
        this.zza = wifiNetworkDetails;
    }

    @NonNull
    public WifiNetworkDetails getNetworkDetails() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getNetworkDetails(), i, false);
        xoh.b(parcel, iA);
    }
}
