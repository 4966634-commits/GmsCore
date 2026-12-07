package com.google.android.gms.smartdevice.quickstart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class WifiNetworkDetails extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WifiNetworkDetails> CREATOR = new zzi();
    private final String zza;
    private final String zzb;

    @Nullable
    private final String zzc;
    private final boolean zzd;

    public WifiNetworkDetails(@NonNull String str, @NonNull String str2, @Nullable String str3, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = z;
    }

    @Nullable
    public String getPassword() {
        return this.zzc;
    }

    @NonNull
    public String getSecurityType() {
        return this.zzb;
    }

    @NonNull
    public String getSsid() {
        return this.zza;
    }

    public boolean isHidden() {
        return this.zzd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getSsid(), false);
        xoh.H(parcel, 2, getSecurityType(), false);
        xoh.H(parcel, 3, getPassword(), false);
        xoh.g(parcel, 4, isHidden());
        xoh.b(parcel, iA);
    }
}
