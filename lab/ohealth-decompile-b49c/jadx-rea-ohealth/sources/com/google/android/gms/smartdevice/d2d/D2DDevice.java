package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class D2DDevice extends zzbb {

    @NonNull
    public static final Parcelable.Creator<D2DDevice> CREATOR = new zzf();
    private static final HashMap zzb;
    final Set zza;
    private int zzc;
    private String zzd;
    private String zze;
    private byte zzf;

    @Nullable
    @Deprecated
    private String zzg;

    @Nullable
    @Deprecated
    private byte[] zzh;
    private int zzi;

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("protocol", FastJsonResponse.Field.forInteger("protocol", 2));
        map.put("name", FastJsonResponse.Field.forString("name", 3));
        map.put("deviceId", FastJsonResponse.Field.forString("deviceId", 4));
        map.put("deviceType", FastJsonResponse.Field.forInteger("deviceType", 5));
        map.put("btUuid", FastJsonResponse.Field.forString("btUuid", 6));
        map.put("cryptAuthHello", FastJsonResponse.Field.forBase64("cryptAuthHello", 7));
        map.put("bluetoothMacAddr", FastJsonResponse.Field.forString("bluetoothMacAddr", 8));
        map.put("verificationStyle", FastJsonResponse.Field.forInteger("verificationStyle", 9));
    }

    public D2DDevice() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        D2DDevice d2DDevice = (D2DDevice) obj;
        String str = this.zzd;
        if (str == null ? d2DDevice.zzd != null : !str.equals(d2DDevice.zzd)) {
            return false;
        }
        String str2 = this.zze;
        return str2 != null ? str2.equals(d2DDevice.zze) : d2DDevice.zze == null;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        switch (field.getSafeParcelableFieldId()) {
            case 2:
                return Integer.valueOf(this.zzc);
            case 3:
                return this.zzd;
            case 4:
                return this.zze;
            case 5:
                return Byte.valueOf(this.zzf);
            case 6:
                return this.zzg;
            case 7:
                return this.zzh;
            case 8:
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
            case 9:
                return Integer.valueOf(this.zzi);
        }
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public int hashCode() {
        String str = this.zzd;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.zze;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable byte[] bArr) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 7) {
            this.zzh = bArr;
            this.zza.add(Integer.valueOf(safeParcelableFieldId));
        } else {
            throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be a byte array.");
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = i;
        } else if (safeParcelableFieldId == 5) {
            this.zzf = (byte) i;
        } else {
            if (safeParcelableFieldId != 9) {
                throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be an int.");
            }
            this.zzi = i;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        if (str2 == null) {
            return;
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 3) {
            this.zzd = str2;
        } else if (safeParcelableFieldId == 4) {
            this.zze = str2;
        } else if (safeParcelableFieldId == 6) {
            this.zzg = str2;
        } else if (safeParcelableFieldId != 8) {
            throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(safeParcelableFieldId)));
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(2)) {
            xoh.u(parcel, 2, this.zzc);
        }
        if (set.contains(3)) {
            xoh.H(parcel, 3, this.zzd, true);
        }
        if (set.contains(4)) {
            xoh.H(parcel, 4, this.zze, true);
        }
        if (set.contains(5)) {
            xoh.k(parcel, 5, this.zzf);
        }
        if (set.contains(6)) {
            xoh.H(parcel, 6, this.zzg, true);
        }
        if (set.contains(7)) {
            xoh.l(parcel, 7, this.zzh, true);
        }
        if (set.contains(9)) {
            xoh.u(parcel, 9, this.zzi);
        }
        xoh.b(parcel, iA);
    }

    public D2DDevice(Set set, int i, String str, String str2, byte b, String str3, byte[] bArr, int i2) {
        this.zza = set;
        this.zzc = i;
        this.zzd = str;
        this.zze = str2;
        this.zzf = b;
        this.zzg = str3;
        this.zzh = bArr;
        this.zzi = i2;
    }
}
