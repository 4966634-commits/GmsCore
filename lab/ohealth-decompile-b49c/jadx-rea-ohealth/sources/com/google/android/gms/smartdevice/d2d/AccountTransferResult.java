package com.google.android.gms.smartdevice.d2d;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.oplus.aiunit.vision.xoh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class AccountTransferResult extends zzbb {

    @NonNull
    public static final Parcelable.Creator<AccountTransferResult> CREATOR = new zza();
    public static final int RESULT_FAILURE = 2;
    public static final int RESULT_SUCCESS = 1;
    private static final HashMap zzb;
    final Set zza;
    private BootstrapAccount zzc;
    private int zzd;

    @LockScreenAuthenticationType
    private int zze;
    private SupervisedAccountInfo zzf;

    public @interface LockScreenAuthenticationType {
        public static final int BIOMETRIC = 2;
        public static final int DEVICE_CREDENTIAL = 1;
        public static final int DEVICE_CREDENTIAL_OR_BIOMETRIC = 3;
        public static final int NO_LOCKSCREEN = 4;
        public static final int UNKNOWN = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultValue {
    }

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("bootstrapAccount", FastJsonResponse.Field.forConcreteType("bootstrapAccount", 2, BootstrapAccount.class));
        map.put("RESULT", FastJsonResponse.Field.forInteger("RESULT", 3));
        map.put("lockScreenAuthenticationType", FastJsonResponse.Field.forInteger("lockScreenAuthenticationType", 4));
        map.put("supervisedAccountInfo", FastJsonResponse.Field.forConcreteType("supervisedAccountInfo", 5, SupervisedAccountInfo.class));
    }

    public AccountTransferResult() {
        this.zza = new HashSet();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public <T extends FastJsonResponse> void addConcreteTypeInternal(@NonNull FastJsonResponse.Field field, @NonNull String str, @NonNull T t) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = (BootstrapAccount) t;
        } else {
            if (safeParcelableFieldId != 5) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a concrete type.", Integer.valueOf(safeParcelableFieldId)));
            }
            this.zzf = (SupervisedAccountInfo) t;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @NonNull
    public BootstrapAccount getAccount() {
        return this.zzc;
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
            return Integer.valueOf(this.zzd);
        }
        if (safeParcelableFieldId == 4) {
            return Integer.valueOf(this.zze);
        }
        if (safeParcelableFieldId == 5) {
            return this.zzf;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
    }

    @LockScreenAuthenticationType
    public int getLockscreenAuthType() {
        return this.zze;
    }

    public int getResult() {
        return this.zzd;
    }

    @NonNull
    public SupervisedAccountInfo getSupervisedAccountInfo() {
        return this.zzf;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setIntegerInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, int i) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 3) {
            this.zzd = i;
        } else {
            if (safeParcelableFieldId != 4) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be an int.", Integer.valueOf(safeParcelableFieldId)));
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
            xoh.F(parcel, 2, getAccount(), i, true);
        }
        if (set.contains(3)) {
            xoh.u(parcel, 3, getResult());
        }
        if (set.contains(4)) {
            xoh.u(parcel, 4, getLockscreenAuthType());
        }
        if (set.contains(5)) {
            xoh.F(parcel, 5, getSupervisedAccountInfo(), i, true);
        }
        xoh.b(parcel, iA);
    }

    public AccountTransferResult(Set set, BootstrapAccount bootstrapAccount, int i, int i2, SupervisedAccountInfo supervisedAccountInfo) {
        this.zza = set;
        this.zzc = bootstrapAccount;
        this.zzd = i;
        this.zze = i2;
        this.zzf = supervisedAccountInfo;
    }
}
