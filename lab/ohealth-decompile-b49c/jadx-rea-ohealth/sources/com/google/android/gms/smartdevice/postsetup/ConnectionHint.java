package com.google.android.gms.smartdevice.postsetup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class ConnectionHint extends zzbb {

    @NonNull
    public static final Parcelable.Creator<ConnectionHint> CREATOR = new zza();
    private static final HashMap zzb;
    final Set zza;

    @Nullable
    private String zzc;

    @Nullable
    private byte[] zzd;

    @Nullable
    private String zze;

    @Nullable
    private String zzf;

    @Nullable
    private String zzg;

    @Nullable
    private byte[] zzh;

    @UserVerificationStatus
    private int zzi;

    public @interface UserVerificationStatus {
        public static final int SOURCE_LOCK_SCREEN_NOT_REQUIRED = 4;
        public static final int SOURCE_LOCK_SCREEN_NOT_VERIFIED = 3;
        public static final int SOURCE_LOCK_SCREEN_UNAVAILABLE = 1;
        public static final int SOURCE_LOCK_SCREEN_VERIFIED = 2;
        public static final int UNKNOWN = 0;
    }

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("hint", FastJsonResponse.Field.forString("hint", 2));
        map.put("sharedSecret", FastJsonResponse.Field.forBase64("sharedSecret", 3));
        map.put("wifiDirectMacAddress", FastJsonResponse.Field.forString("wifiDirectMacAddress", 4));
        map.put("oemRestorePkg", FastJsonResponse.Field.forString("oemRestorePkg", 5));
        map.put("oemRestorePkgVersion", FastJsonResponse.Field.forString("oemRestorePkgVersion", 6));
        map.put("targetBtMacAddress", FastJsonResponse.Field.forBase64("targetBtMacAddress", 7));
        map.put("userVerificationStatus", FastJsonResponse.Field.forInteger("userVerificationStatus", 8));
    }

    public ConnectionHint() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final /* synthetic */ Map getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public final Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        switch (field.getSafeParcelableFieldId()) {
            case 2:
                return this.zzc;
            case 3:
                return this.zzd;
            case 4:
                return this.zze;
            case 5:
                return this.zzf;
            case 6:
                return this.zzg;
            case 7:
                return this.zzh;
            case 8:
                return Integer.valueOf(this.zzi);
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
        }
    }

    @Nullable
    public String getHint() {
        return this.zzc;
    }

    @Nullable
    public String getOemRestorePkg() {
        return this.zzf;
    }

    @Nullable
    public String getOemRestorePkgVersion() {
        return this.zzg;
    }

    @Nullable
    public byte[] getSharedSecret() {
        return this.zzd;
    }

    @UserVerificationStatus
    public int getUserVerificationStatus() {
        return this.zzi;
    }

    @Nullable
    public String getWifiDirectMacAddress() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @VisibleForTesting
    public final void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable byte[] bArr) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 3) {
            this.zzd = bArr;
        } else {
            if (safeParcelableFieldId != 7) {
                throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be a byte array.");
            }
            this.zzh = bArr;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 8) {
            this.zzi = i;
            this.zza.add(Integer.valueOf(safeParcelableFieldId));
        } else {
            throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be an int.");
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = str2;
        } else if (safeParcelableFieldId == 4) {
            this.zze = str2;
        } else if (safeParcelableFieldId == 5) {
            this.zzf = str2;
        } else {
            if (safeParcelableFieldId != 6) {
                throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be a String.");
            }
            this.zzg = str2;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(2)) {
            xoh.H(parcel, 2, getHint(), true);
        }
        if (set.contains(3)) {
            xoh.l(parcel, 3, getSharedSecret(), true);
        }
        if (set.contains(4)) {
            xoh.H(parcel, 4, getWifiDirectMacAddress(), true);
        }
        if (set.contains(5)) {
            xoh.H(parcel, 5, getOemRestorePkg(), true);
        }
        if (set.contains(6)) {
            xoh.H(parcel, 6, getOemRestorePkgVersion(), true);
        }
        if (set.contains(7)) {
            xoh.l(parcel, 7, this.zzh, true);
        }
        if (set.contains(8)) {
            xoh.u(parcel, 8, getUserVerificationStatus());
        }
        xoh.b(parcel, iA);
    }

    public ConnectionHint(Set set, String str, byte[] bArr, String str2, String str3, String str4, byte[] bArr2, @UserVerificationStatus int i) {
        this.zza = set;
        this.zzc = str;
        this.zzd = bArr;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = str4;
        this.zzh = bArr2;
        this.zzi = i;
    }
}
