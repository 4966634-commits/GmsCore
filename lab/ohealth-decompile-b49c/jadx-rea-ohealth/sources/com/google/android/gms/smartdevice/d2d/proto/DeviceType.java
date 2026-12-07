package com.google.android.gms.smartdevice.d2d.proto;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.smartdevice.zzcr;
import com.google.android.gms.internal.smartdevice.zzcs;
import com.google.android.gms.internal.smartdevice.zzct;

/* loaded from: classes3.dex */
public enum DeviceType implements zzcr {
    UNKNOWN_DEVICE_TYPE(0),
    ANDROID_DEPRECATED(1),
    ANDROIDTV(2),
    WEAVE(3),
    WEAR(4),
    PHONE(5),
    TABLET(6),
    AUTO(7),
    CHROME(8);

    public static final int ANDROIDTV_VALUE = 2;

    @Deprecated
    public static final int ANDROID_DEPRECATED_VALUE = 1;
    public static final int AUTO_VALUE = 7;
    public static final int CHROME_VALUE = 8;
    public static final int PHONE_VALUE = 5;
    public static final int TABLET_VALUE = 6;
    public static final int UNKNOWN_DEVICE_TYPE_VALUE = 0;
    public static final int WEAR_VALUE = 4;
    public static final int WEAVE_VALUE = 3;
    private static final zzcs zza = new zzcs() { // from class: com.google.android.gms.smartdevice.d2d.proto.zzd
    };
    private final int zzc;

    DeviceType(int i) {
        this.zzc = i;
    }

    @NonNull
    public static DeviceType forNumber(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_DEVICE_TYPE;
            case 1:
                return ANDROID_DEPRECATED;
            case 2:
                return ANDROIDTV;
            case 3:
                return WEAVE;
            case 4:
                return WEAR;
            case 5:
                return PHONE;
            case 6:
                return TABLET;
            case 7:
                return AUTO;
            case 8:
                return CHROME;
            default:
                return null;
        }
    }

    public static zzcs<DeviceType> internalGetValueMap() {
        return zza;
    }

    public static zzct internalGetVerifier() {
        return zze.zza;
    }

    public final int getNumber() {
        return this.zzc;
    }

    @Override // java.lang.Enum
    @NonNull
    public final String toString() {
        return Integer.toString(getNumber());
    }
}
