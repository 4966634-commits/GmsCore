package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class UiCustomization extends zzbb implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<UiCustomization> CREATOR = new zzd();
    private static final HashMap zzb;
    final Set zza;

    @Alignment
    private int zzc;
    private int zzd;
    private int zze;

    public @interface Alignment {
        public static final int CENTER = 1;
        public static final int START = 0;
    }

    public static class Builder {
        private int zza;
        private int zzb;
        private int zzc;

        @NonNull
        public UiCustomization build() {
            return new UiCustomization(this.zza, this.zzb, this.zzc);
        }

        @NonNull
        public Builder setAlignment(@Alignment int i) {
            this.zza = i;
            return this;
        }

        @NonNull
        public Builder setIconSize(int i) {
            this.zzb = i;
            return this;
        }

        @NonNull
        public Builder setTitleSize(int i) {
            this.zzc = i;
            return this;
        }
    }

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("alignment", FastJsonResponse.Field.forInteger("alignment", 2));
        map.put("iconSize", FastJsonResponse.Field.forInteger("iconSize", 3));
        map.put("titleSize", FastJsonResponse.Field.forInteger("titleSize", 4));
    }

    public UiCustomization() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof UiCustomization)) {
            return false;
        }
        UiCustomization uiCustomization = (UiCustomization) obj;
        return Integer.valueOf(this.zzc).equals(Integer.valueOf(uiCustomization.zzc)) && Integer.valueOf(this.zzd).equals(Integer.valueOf(uiCustomization.zzd)) && Integer.valueOf(this.zze).equals(Integer.valueOf(uiCustomization.zze));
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
        if (safeParcelableFieldId == 2) {
            return Integer.valueOf(this.zzc);
        }
        if (safeParcelableFieldId == 3) {
            return Integer.valueOf(this.zzd);
        }
        if (safeParcelableFieldId == 4) {
            return Integer.valueOf(this.zze);
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = i;
        } else if (safeParcelableFieldId == 3) {
            this.zzd = i;
        } else {
            if (safeParcelableFieldId != 4) {
                throw new IllegalStateException(String.format("Field with id=%d  is not known to be an integer.", Integer.valueOf(safeParcelableFieldId)));
            }
            this.zze = i;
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
            xoh.u(parcel, 3, this.zzd);
        }
        if (set.contains(4)) {
            xoh.u(parcel, 4, this.zze);
        }
        xoh.b(parcel, iA);
    }

    public UiCustomization(@Alignment int i, int i2, int i3) {
        this();
        this.zzc = i;
        this.zzd = i2;
        this.zze = i3;
        this.zza.add(2);
        this.zza.add(3);
        this.zza.add(4);
    }

    public UiCustomization(Set set, @Alignment int i, int i2, int i3) {
        this.zza = set;
        this.zzc = i;
        this.zzd = i2;
        this.zze = i3;
    }
}
