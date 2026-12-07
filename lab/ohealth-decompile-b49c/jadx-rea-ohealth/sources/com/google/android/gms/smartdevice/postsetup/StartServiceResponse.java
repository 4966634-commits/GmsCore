package com.google.android.gms.smartdevice.postsetup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class StartServiceResponse extends zzbb {

    @NonNull
    public static final Parcelable.Creator<StartServiceResponse> CREATOR = new zzad();
    private static final HashMap zzb;
    final Set zza;
    private int zzc;

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("result", FastJsonResponse.Field.forInteger("result", 1));
    }

    public StartServiceResponse() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        if (field.getSafeParcelableFieldId() == 1) {
            return Integer.valueOf(this.zzc);
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    public int getResult() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 1) {
            this.zzc = i;
            this.zza.add(Integer.valueOf(safeParcelableFieldId));
        } else {
            throw new IllegalArgumentException("Field with id=" + safeParcelableFieldId + " is not known to be an int.");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        if (this.zza.contains(1)) {
            xoh.u(parcel, 1, getResult());
        }
        xoh.b(parcel, iA);
    }

    public StartServiceResponse(int i) {
        this();
        this.zzc = i;
        this.zza.add(1);
    }

    public StartServiceResponse(Set set, int i) {
        this.zza = set;
        this.zzc = i;
    }
}
