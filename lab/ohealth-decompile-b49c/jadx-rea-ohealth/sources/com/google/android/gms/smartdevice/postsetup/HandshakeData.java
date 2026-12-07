package com.google.android.gms.smartdevice.postsetup;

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
public class HandshakeData extends zzbb {

    @NonNull
    public static final Parcelable.Creator<HandshakeData> CREATOR = new zzb();
    private static final HashMap zzb;
    final Set zza;

    @Nullable
    private byte[] zzc;

    @Nullable
    private byte[] zzd;

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("message", FastJsonResponse.Field.forBase64("message", 2));
        map.put("hmac", FastJsonResponse.Field.forBase64("hmac", 3));
    }

    public HandshakeData() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            return this.zzc;
        }
        if (safeParcelableFieldId == 3) {
            return this.zzd;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDecodedBytesInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable byte[] bArr) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = bArr;
        } else {
            if (safeParcelableFieldId != 3) {
                throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be a byte array.");
            }
            this.zzd = bArr;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(2)) {
            xoh.l(parcel, 2, this.zzc, true);
        }
        if (set.contains(3)) {
            xoh.l(parcel, 3, this.zzd, true);
        }
        xoh.b(parcel, iA);
    }

    public HandshakeData(Set set, byte[] bArr, byte[] bArr2) {
        this.zza = set;
        this.zzc = bArr;
        this.zzd = bArr2;
    }

    public HandshakeData(@NonNull byte[] bArr) {
        this();
        this.zzc = bArr;
        this.zza.add(2);
    }

    public HandshakeData(@NonNull byte[] bArr, @NonNull byte[] bArr2) {
        this();
        this.zzd = bArr2;
        this.zzc = bArr;
        this.zza.add(2);
        this.zza.add(3);
    }
}
