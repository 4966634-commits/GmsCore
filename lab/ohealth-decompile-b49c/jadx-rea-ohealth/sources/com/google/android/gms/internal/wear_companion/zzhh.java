package com.google.android.gms.internal.wear_companion;

import androidx.autofill.HintConstants;
import com.google.android.gms.wearable.DataMap;

/* loaded from: classes3.dex */
public final class zzhh {
    final DataMap zza;

    public zzhh(DataMap dataMap) {
        DataMap dataMap2 = new DataMap();
        this.zza = dataMap2;
        if (dataMap == null) {
            return;
        }
        dataMap2.putAll(dataMap);
    }

    public static zzhh zza(byte[] bArr) {
        return new zzhh(DataMap.fromByteArray(bArr));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzhh) {
            return this.zza.equals(((zzhh) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final String zzb() {
        return this.zza.getString(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "");
    }

    public final String zzc() {
        return this.zza.getString("message", "");
    }
}
