package com.google.android.gms.smartdevice.d2d;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

@SuppressLint({"VisibleForTests"})
/* loaded from: classes3.dex */
public class AuthenticatingUser extends zzbb {

    @NonNull
    public static final Parcelable.Creator<AuthenticatingUser> CREATOR = new zzc();
    private static final HashMap zzb;
    final Set zza;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;

    public static class Builder {

        @Nullable
        private String zza;

        @Nullable
        private String zzb;

        @NonNull
        public AuthenticatingUser build() {
            if (TextUtils.isEmpty(this.zza) && TextUtils.isEmpty(this.zzb)) {
                throw new IllegalArgumentException("Either obfuscatedGaiaId or email must be set");
            }
            AuthenticatingUser authenticatingUser = new AuthenticatingUser();
            authenticatingUser.setObfuscatedGaiaId(this.zza);
            authenticatingUser.setEmail(this.zzb);
            return authenticatingUser;
        }

        @NonNull
        public Builder setEmail(@NonNull String str) {
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setObfuscatedGaiaId(@NonNull String str) {
            this.zza = str;
            return this;
        }
    }

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("obfuscatedGaiaID", FastJsonResponse.Field.forString("obfuscatedGaiaID", 2));
        map.put(NotificationCompat.CATEGORY_EMAIL, FastJsonResponse.Field.forString(NotificationCompat.CATEGORY_EMAIL, 3));
    }

    public AuthenticatingUser() {
        this.zza = new HashSet();
    }

    @Nullable
    public String getEmail() {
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
        if (safeParcelableFieldId == 2) {
            return this.zzc;
        }
        if (safeParcelableFieldId == 3) {
            return this.zzd;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    @Nullable
    public String getObfuscatedGaiaId() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    public void setEmail(@NonNull String str) {
        this.zzd = str;
        this.zza.add(3);
    }

    public void setObfuscatedGaiaId(@Nullable String str) {
        this.zzc = str;
        this.zza.add(2);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        if (str2 == null) {
            return;
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = str2;
        } else {
            if (safeParcelableFieldId != 3) {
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
        if (set.contains(2)) {
            xoh.H(parcel, 2, getObfuscatedGaiaId(), true);
        }
        if (set.contains(3)) {
            xoh.H(parcel, 3, getEmail(), true);
        }
        xoh.b(parcel, iA);
    }

    @Deprecated
    public AuthenticatingUser(@Nullable String str) {
        this();
        this.zzc = str;
        this.zza.add(2);
    }

    public AuthenticatingUser(Set set, @Nullable String str, @Nullable String str2) {
        this.zza = set;
        this.zzc = str;
        this.zzd = str2;
    }
}
