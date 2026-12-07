package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.smartdevice.zzbb;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class AccountPickerOptions extends zzbb {

    @NonNull
    public static final Parcelable.Creator<AccountPickerOptions> CREATOR = new zza();
    private static final HashMap zzb;
    final Set zza;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public static class Builder {

        @Nullable
        private String zza;

        @Nullable
        private String zzb;
        private boolean zzc = true;
        private boolean zzd = false;
        private boolean zze = false;
        private boolean zzf = false;
        private boolean zzg = false;

        @NonNull
        public AccountPickerOptions build() {
            return new AccountPickerOptions(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        }

        @NonNull
        public Builder setCorpAccountsSupported(boolean z) {
            this.zzf = z;
            return this;
        }

        @NonNull
        public Builder setDescription(@NonNull String str) {
            ise.m(str, "Description cannot be null");
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setKidsOnboardingEnforced(boolean z) {
            this.zzg = z;
            return this;
        }

        @NonNull
        public Builder setMultiSelectEnabled(boolean z) {
            this.zzd = z;
            return this;
        }

        @NonNull
        public Builder setSkipButtonVisible(boolean z) {
            this.zzc = z;
            return this;
        }

        @NonNull
        public Builder setSupervisedAccountsSupported(boolean z) {
            this.zze = z;
            return this;
        }

        @NonNull
        public Builder setTitle(@NonNull String str) {
            ise.g(str, "Title cannot be null or empty.");
            this.zza = str;
            return this;
        }
    }

    static {
        HashMap map = new HashMap();
        zzb = map;
        map.put(DBHealthReviewPlan.TITLE, FastJsonResponse.Field.forString(DBHealthReviewPlan.TITLE, 2));
        map.put("description", FastJsonResponse.Field.forString("description", 3));
        map.put("skipButtonVisible", FastJsonResponse.Field.forBoolean("skipButtonVisible", 4));
        map.put("multiSelectEnabled", FastJsonResponse.Field.forBoolean("multiSelectEnabled", 5));
        map.put("supervisedAccountsSupported", FastJsonResponse.Field.forBoolean("supervisedAccountsSupported", 6));
        map.put("corpAccountsSupported", FastJsonResponse.Field.forBoolean("corpAccountsSupported", 7));
        map.put("kidsOnboardingEnforced", FastJsonResponse.Field.forBoolean("kidsOnboardingEnforced", 8));
    }

    public AccountPickerOptions() {
        this.zze = true;
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzi = false;
        this.zza = new HashSet();
    }

    public boolean areCorpAccountsSupported() {
        return this.zzh;
    }

    public boolean areSupervisedAccountsSupported() {
        return this.zzg;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof AccountPickerOptions) {
            AccountPickerOptions accountPickerOptions = (AccountPickerOptions) obj;
            if (icd.a(this.zzc, accountPickerOptions.zzc) && icd.a(this.zzd, accountPickerOptions.zzd) && this.zze == accountPickerOptions.zze && this.zzf == accountPickerOptions.zzf && this.zzg == accountPickerOptions.zzg && this.zzh == accountPickerOptions.zzh && this.zzi == accountPickerOptions.zzi) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public String getDescription() {
        return this.zzd;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @NonNull
    public final Map getFieldMappings() {
        return zzb;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    @Nullable
    public Object getFieldValue(@NonNull FastJsonResponse.Field field) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        switch (safeParcelableFieldId) {
            case 2:
                return this.zzc;
            case 3:
                return this.zzd;
            case 4:
                return Boolean.valueOf(this.zze);
            case 5:
                return Boolean.valueOf(this.zzf);
            case 6:
                return Boolean.valueOf(this.zzg);
            case 7:
                return Boolean.valueOf(this.zzh);
            case 8:
                return Boolean.valueOf(this.zzi);
            default:
                throw new IllegalStateException("Unknown field ID: " + safeParcelableFieldId);
        }
    }

    @Nullable
    public String getTitle() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public int hashCode() {
        return icd.b(this.zzc, this.zzd, Boolean.valueOf(this.zze), Boolean.valueOf(this.zzi));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean isFieldSet(@NonNull FastJsonResponse.Field field) {
        return this.zza.contains(Integer.valueOf(field.getSafeParcelableFieldId()));
    }

    public boolean isKidsOnboardingEnforced() {
        return this.zzi;
    }

    public boolean isMultiSelectEnabled() {
        return this.zzf;
    }

    public boolean isSkipButtonVisible() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setBooleanInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, boolean z) {
        int safeParcelableFieldId = field.getSafeParcelableFieldId();
        switch (safeParcelableFieldId) {
            case 4:
                this.zze = z;
                break;
            case 5:
                this.zzf = z;
                break;
            case 6:
                this.zzg = z;
                break;
            case 7:
                this.zzh = z;
                break;
            case 8:
                this.zzi = z;
                break;
            default:
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a boolean.", Integer.valueOf(safeParcelableFieldId)));
        }
        this.zza.add(Integer.valueOf(safeParcelableFieldId));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final void setStringInternal(@NonNull FastJsonResponse.Field<?, ?> field, @NonNull String str, @Nullable String str2) {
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
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        Set set = this.zza;
        if (set.contains(2)) {
            xoh.H(parcel, 2, getTitle(), true);
        }
        if (set.contains(3)) {
            xoh.H(parcel, 3, getDescription(), true);
        }
        if (set.contains(4)) {
            xoh.g(parcel, 4, isSkipButtonVisible());
        }
        if (set.contains(5)) {
            xoh.g(parcel, 5, isMultiSelectEnabled());
        }
        if (set.contains(6)) {
            xoh.g(parcel, 6, areSupervisedAccountsSupported());
        }
        if (set.contains(7)) {
            xoh.g(parcel, 7, areCorpAccountsSupported());
        }
        if (set.contains(8)) {
            xoh.g(parcel, 8, isKidsOnboardingEnforced());
        }
        xoh.b(parcel, iA);
    }

    public AccountPickerOptions(@Nullable String str, @Nullable String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.zze = true;
        this.zzf = false;
        this.zzg = false;
        this.zzh = false;
        this.zzi = false;
        HashSet hashSet = new HashSet();
        this.zza = hashSet;
        this.zzc = str;
        this.zzd = str2;
        this.zze = z;
        this.zzf = z2;
        this.zzg = z3;
        this.zzh = z4;
        this.zzi = z5;
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(4);
        hashSet.add(5);
        hashSet.add(6);
        hashSet.add(7);
        hashSet.add(8);
    }

    public AccountPickerOptions(Set set, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.zza = set;
        this.zzc = str;
        this.zzd = str2;
        this.zze = z;
        this.zzf = z2;
        this.zzg = z3;
        this.zzh = z4;
        this.zzi = z5;
    }
}
