package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class AdvertisingInfo extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AdvertisingInfo> CREATOR = new zzb();

    @Nullable
    private final String zza;
    private final String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;
    private boolean zze;

    @Deprecated
    public AdvertisingInfo(@Nullable String str, @NonNull String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public boolean enableFpAdvertising() {
        return this.zze;
    }

    @NonNull
    public String getDeviceName() {
        return this.zzb;
    }

    @Nullable
    public String getEncodedKey() {
        return this.zzc;
    }

    @Nullable
    public String getPairingCode() {
        return this.zzd;
    }

    @Nullable
    public String getShortUrl() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, getShortUrl(), false);
        xoh.H(parcel, 3, getDeviceName(), false);
        xoh.H(parcel, 4, getEncodedKey(), false);
        xoh.H(parcel, 5, getPairingCode(), false);
        xoh.g(parcel, 6, enableFpAdvertising());
        xoh.b(parcel, iA);
    }

    public AdvertisingInfo(@Nullable String str, @NonNull String str2, @Nullable String str3, @Nullable String str4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
    }

    public AdvertisingInfo(@Nullable String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = z;
    }
}
