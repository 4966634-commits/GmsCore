package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class WifiTransferOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WifiTransferOptions> CREATOR = new zzj();
    private final boolean zza;

    public WifiTransferOptions() {
        this.zza = false;
    }

    public boolean forceWifiPicker() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, forceWifiPicker());
        xoh.b(parcel, iA);
    }

    public WifiTransferOptions(boolean z) {
        this.zza = z;
    }
}
