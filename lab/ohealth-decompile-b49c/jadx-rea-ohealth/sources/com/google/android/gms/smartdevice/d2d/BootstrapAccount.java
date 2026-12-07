package com.google.android.gms.smartdevice.d2d;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.google.android.gms.internal.smartdevice.zzbc;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class BootstrapAccount extends zzbb {

    @NonNull
    public static final Parcelable.Creator<BootstrapAccount> CREATOR = new zzd();
    private static final HashMap zzb;
    final Set zza;
    private String zzc;
    private String zzd;
    private boolean zze;

    @Nullable
    private String zzf;
    private boolean zzg;

    @Nullable
    private String zzh;

    @Nullable
    private String zzi;

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put("name", FastJsonResponse.Field.forString("name", 2));
        map.put("type", FastJsonResponse.Field.forString("type", 3));
        map.put("isManaged", FastJsonResponse.Field.forBoolean("isManaged", 4));
        map.put("parentId", FastJsonResponse.Field.forString("parentId", 5));
        map.put("isSupervised", FastJsonResponse.Field.forBoolean("isSupervised", 6));
        map.put("displayName", FastJsonResponse.Field.forString("displayName", 7));
        map.put("givenName", FastJsonResponse.Field.forString("givenName", 8));
    }

    public BootstrapAccount() {
        this.zza = new HashSet();
    }

    @NonNull
    public static BootstrapAccount from(@NonNull Account account) {
        return new BootstrapAccount(account.name, account.type);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof BootstrapAccount)) {
            return false;
        }
        String[] strArrSplit = getName().replace("@googlemail.com", "@gmail.com").split("\\.", -1);
        String[] strArrSplit2 = ((BootstrapAccount) obj).getName().replace("@googlemail.com", "@gmail.com").split("\\.", -1);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArrSplit) {
            sb.append(str);
        }
        for (String str2 : strArrSplit2) {
            sb2.append(str2);
        }
        return zzbc.zza(sb.toString(), sb2.toString());
    }

    @Nullable
    public String getDisplayName() {
        return this.zzh;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public HashMap<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        switch (field.getSafeParcelableFieldId()) {
            case 2:
                return this.zzc;
            case 3:
                return this.zzd;
            case 4:
                return Boolean.valueOf(this.zze);
            case 5:
                return this.zzf;
            case 6:
                return Boolean.valueOf(this.zzg);
            case 7:
                return this.zzh;
            case 8:
                return this.zzi;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.getSafeParcelableFieldId());
        }
    }

    @Nullable
    public String getGivenName() {
        return this.zzi;
    }

    @NonNull
    public String getName() {
        return this.zzc;
    }

    @Nullable
    public String getParentId() {
        return this.zzf;
    }

    @NonNull
    public String getType() {
        return this.zzd;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    public boolean isManaged() {
        return this.zze;
    }

    public boolean isSupervised() {
        return this.zzg;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBooleanInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, boolean z) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 4) {
            this.zze = z;
        } else {
            if (safeParcelableFieldId != 6) {
                throw new IllegalArgumentException(String.format("Invalid id %s", Integer.valueOf(safeParcelableFieldId)));
            }
            this.zzg = z;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    public void setDisplayName(@Nullable String str) {
        this.zza.add(7);
        this.zzh = str;
    }

    public void setGivenName(@Nullable String str) {
        this.zza.add(8);
        this.zzi = str;
    }

    public void setIsManaged(boolean z) {
        this.zza.add(4);
        this.zze = z;
    }

    public void setIsSupervised(boolean z) {
        this.zza.add(6);
        this.zzg = z;
    }

    public void setName(@NonNull String str) {
        ise.g(str, "name cannot be null or empty.");
        this.zzc = str;
        this.zza.add(2);
    }

    public void setParentId(@NonNull String str) {
        this.zza.add(5);
        this.zzf = str;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
        if (str2 == null) {
            return;
        }
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        if (safeParcelableFieldId == 2) {
            this.zzc = str2;
        } else if (safeParcelableFieldId == 3) {
            this.zzd = str2;
        } else if (safeParcelableFieldId == 5) {
            this.zzf = str2;
        } else if (safeParcelableFieldId == 7) {
            this.zzh = str2;
        } else {
            if (safeParcelableFieldId != 8) {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(safeParcelableFieldId)));
            }
            this.zzi = str2;
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    public void setType(@NonNull String str) {
        ise.g(str, "type cannot be null or empty.");
        this.zzd = str;
        this.zza.add(3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(2)) {
            xoh.H(parcel, 2, getName(), true);
        }
        if (set.contains(3)) {
            xoh.H(parcel, 3, getType(), true);
        }
        if (set.contains(4)) {
            xoh.g(parcel, 4, isManaged());
        }
        if (set.contains(5)) {
            xoh.H(parcel, 5, getParentId(), true);
        }
        if (set.contains(6)) {
            xoh.g(parcel, 6, isSupervised());
        }
        if (set.contains(7)) {
            xoh.H(parcel, 7, getDisplayName(), true);
        }
        if (set.contains(8)) {
            xoh.H(parcel, 8, getGivenName(), true);
        }
        xoh.b(parcel, iA);
    }

    public BootstrapAccount(@NonNull String str, @NonNull String str2) {
        this();
        this.zzc = str;
        this.zzd = str2;
        this.zza.add(2);
        this.zza.add(3);
    }

    public BootstrapAccount(@NonNull String str, @NonNull String str2, boolean z) {
        this();
        this.zzc = str;
        this.zzd = str2;
        this.zze = z;
        this.zza.add(2);
        this.zza.add(3);
        this.zza.add(4);
    }

    public BootstrapAccount(Set set, String str, String str2, boolean z, String str3, boolean z2, @Nullable String str4, @Nullable String str5) {
        this.zza = set;
        this.zzc = str;
        this.zzd = str2;
        this.zze = z;
        this.zzf = str3;
        this.zzg = z2;
        this.zzh = str4;
        this.zzi = str5;
    }
}
