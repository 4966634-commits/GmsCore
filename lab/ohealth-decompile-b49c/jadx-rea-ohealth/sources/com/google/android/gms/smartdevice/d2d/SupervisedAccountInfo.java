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
public class SupervisedAccountInfo extends zzbb {

    @NonNull
    public static final Parcelable.Creator<SupervisedAccountInfo> CREATOR = new zzg();
    private static final HashMap zzb;
    final Set zza;
    private String zzc;
    private String zzd;

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("parentAccountName", FastJsonResponse.Field.forString("parentAccountName", 1));
        map.put("accountSelectionToken", FastJsonResponse.Field.forString("accountSelectionToken", 2));
    }

    public SupervisedAccountInfo() {
        this.zza = new HashSet();
    }

    @Nullable
    public String getAccountSelectionToken() {
        return this.zzd;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 1) {
            return this.zzc;
        }
        if (safeParcelableFieldId == 2) {
            return this.zzd;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    @Nullable
    public String getParentAccountName() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        if (str2 == null) {
            return;
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 1) {
            this.zzc = str2;
        } else {
            if (safeParcelableFieldId != 2) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(safeParcelableFieldId)));
            }
            this.zzd = str2;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(1)) {
            xoh.H(parcel, 1, getParentAccountName(), true);
        }
        if (set.contains(2)) {
            xoh.H(parcel, 2, getAccountSelectionToken(), true);
        }
        xoh.b(parcel, iA);
    }

    public SupervisedAccountInfo(Set set, String str, String str2) {
        this.zza = set;
        this.zzc = str;
        this.zzd = str2;
    }
}
