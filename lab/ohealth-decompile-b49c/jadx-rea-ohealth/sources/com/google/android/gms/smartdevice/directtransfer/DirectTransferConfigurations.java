package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.smartdevice.d2d.AuthenticatingUser;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class DirectTransferConfigurations extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DirectTransferConfigurations> CREATOR = new zzb();

    @NonNull
    public static final String DEVICE_ICON_GOOGLE_G = "deviceIconGoogleG";

    @NonNull
    public static final String DEVICE_ICON_PHONE = "deviceIconPhone";

    @NonNull
    public static final String DEVICE_ICON_TV = "deviceIconTv";

    @NonNull
    public static final String DEVICE_ICON_WATCH = "deviceIconWatch";

    @NonNull
    public static final String THEME_FOLLOW_SYSTEM = "themeFollowSystem";

    @NonNull
    public static final String THEME_FORCE_DARK = "themeForceDark";

    @NonNull
    public static final String THEME_FORCE_LIGHT = "themeForceLight";

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;

    @Nullable
    private String zze;
    private boolean zzf;

    @Nullable
    private AccountPickerOptions zzg;

    @Nullable
    private String zzh;

    @Nullable
    private String zzi;

    @Nullable
    private AuthenticatingUser zzj;

    @Nullable
    private ArrayList zzk;

    @UserVerificationPreference
    private int zzl;

    @Nullable
    private UiCustomization zzm;

    public static class Builder {
        private String zza;
        private String zzb;
        private String zzc;
        private String zzd;
        private String zze;
        private String zzf;
        private boolean zzg;
        private AccountPickerOptions zzh;
        private AuthenticatingUser zzi;
        private ArrayList zzj;
        private int zzk;
        private UiCustomization zzl;

        @NonNull
        public DirectTransferConfigurations build() {
            if (this.zzk != 0) {
                if (this.zzg) {
                    throw new IllegalArgumentException("Cannot enable accountPicker when skipping UV");
                }
                ArrayList arrayList = this.zzj;
                if (arrayList == null || arrayList.size() != 1) {
                    throw new IllegalArgumentException("Must specify only one account when skipped UV");
                }
            }
            return new DirectTransferConfigurations(this.zza, null, this.zzb, this.zze, this.zzf, this.zzg, this.zzh, this.zzc, this.zzd, this.zzi, this.zzj, this.zzk, this.zzl);
        }

        @NonNull
        public Builder setAccountPickerEnabled(boolean z) {
            this.zzg = z;
            return this;
        }

        @NonNull
        public Builder setAccountPickerOptions(@NonNull AccountPickerOptions accountPickerOptions) {
            ise.l(accountPickerOptions);
            this.zzh = accountPickerOptions;
            return this;
        }

        @NonNull
        public Builder setAuthenticatingUser(@NonNull AuthenticatingUser authenticatingUser) {
            ise.l(authenticatingUser);
            this.zzi = authenticatingUser;
            return this;
        }

        @NonNull
        public Builder setBootstrapAccounts(@NonNull ArrayList<BootstrapAccount> arrayList) {
            ise.l(arrayList);
            this.zzj = arrayList;
            return this;
        }

        @NonNull
        public Builder setConfirmationBodyText(@NonNull String str) {
            ise.l(str);
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setConfirmationTitle(@NonNull String str) {
            ise.l(str);
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setDeviceIcon(@NonNull String str) {
            ise.l(str);
            if (!str.equals(DirectTransferConfigurations.DEVICE_ICON_PHONE) && !str.equals(DirectTransferConfigurations.DEVICE_ICON_WATCH) && !str.equals(DirectTransferConfigurations.DEVICE_ICON_TV) && !str.equals(DirectTransferConfigurations.DEVICE_ICON_GOOGLE_G)) {
                throw new IllegalArgumentException("Unknown device icon type: ".concat(str));
            }
            this.zze = str;
            return this;
        }

        @NonNull
        public Builder setTheme(@NonNull String str) {
            ise.l(str);
            if (!str.equals(DirectTransferConfigurations.THEME_FOLLOW_SYSTEM) && !str.equals(DirectTransferConfigurations.THEME_FORCE_DARK) && !str.equals(DirectTransferConfigurations.THEME_FORCE_LIGHT)) {
                throw new IllegalArgumentException("Unknown theme: ".concat(str));
            }
            this.zzf = str;
            return this;
        }

        @NonNull
        public Builder setTransitionDescription(@NonNull String str) {
            ise.l(str);
            this.zzd = str;
            return this;
        }

        @NonNull
        public Builder setTransitionTitle(@NonNull String str) {
            ise.l(str);
            this.zzc = str;
            return this;
        }

        @NonNull
        public Builder setUiCustomization(@NonNull UiCustomization uiCustomization) {
            this.zzl = uiCustomization;
            return this;
        }

        @NonNull
        public Builder setUserVerificationPreference(@UserVerificationPreference int i) {
            this.zzk = i;
            return this;
        }
    }

    public @interface DeviceIcon {
    }

    public @interface Theme {
    }

    public @interface UserVerificationPreference {
        public static final int DEFAULT = 0;
        public static final int SKIP_CONFIRMATION_AND_UV = 1;
    }

    public DirectTransferConfigurations() {
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof DirectTransferConfigurations)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        DirectTransferConfigurations directTransferConfigurations = (DirectTransferConfigurations) obj;
        return icd.a(this.zza, directTransferConfigurations.zza) && icd.a(this.zzb, directTransferConfigurations.zzb) && icd.a(this.zzc, directTransferConfigurations.zzc) && icd.a(this.zzd, directTransferConfigurations.zzd) && icd.a(this.zze, directTransferConfigurations.zze) && icd.a(Boolean.valueOf(this.zzf), Boolean.valueOf(directTransferConfigurations.zzf)) && icd.a(this.zzg, directTransferConfigurations.zzg) && icd.a(this.zzh, directTransferConfigurations.zzh) && icd.a(this.zzi, directTransferConfigurations.zzi) && icd.a(this.zzj, directTransferConfigurations.zzj) && icd.a(this.zzk, directTransferConfigurations.zzk) && icd.a(Integer.valueOf(this.zzl), Integer.valueOf(directTransferConfigurations.zzl)) && icd.a(this.zzm, directTransferConfigurations.zzm);
    }

    @Nullable
    public AccountPickerOptions getAccountPickerOptions() {
        return this.zzg;
    }

    @Nullable
    public AuthenticatingUser getAuthenticatingUser() {
        return this.zzj;
    }

    @Nullable
    public ArrayList<BootstrapAccount> getBootstrapAccounts() {
        return this.zzk;
    }

    @Nullable
    public String getConfirmationBodyText() {
        return this.zza;
    }

    @Nullable
    public String getConfirmationTitle() {
        return this.zzc;
    }

    @Nullable
    public String getDeviceIcon() {
        return this.zzd;
    }

    @Nullable
    public String getTheme() {
        return this.zze;
    }

    @Nullable
    public String getTransitionDescription() {
        return this.zzi;
    }

    @Nullable
    public String getTransitionTitle() {
        return this.zzh;
    }

    @Nullable
    public UiCustomization getUiCustomization() {
        return this.zzm;
    }

    @UserVerificationPreference
    public int getUserVerificationPreference() {
        return this.zzl;
    }

    public int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzj, this.zzk);
    }

    public boolean isAccountPickerEnabled() {
        return this.zzf;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getConfirmationBodyText(), false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, getConfirmationTitle(), false);
        xoh.H(parcel, 4, getDeviceIcon(), false);
        xoh.H(parcel, 5, getTheme(), false);
        xoh.g(parcel, 6, isAccountPickerEnabled());
        xoh.F(parcel, 7, getAccountPickerOptions(), i, false);
        xoh.H(parcel, 8, getTransitionTitle(), false);
        xoh.H(parcel, 9, getTransitionDescription(), false);
        xoh.F(parcel, 10, getAuthenticatingUser(), i, false);
        xoh.L(parcel, 11, getBootstrapAccounts(), false);
        xoh.u(parcel, 12, getUserVerificationPreference());
        xoh.F(parcel, 13, getUiCustomization(), i, false);
        xoh.b(parcel, iA);
    }

    public DirectTransferConfigurations(String str, String str2, String str3, String str4, String str5, boolean z, AccountPickerOptions accountPickerOptions, String str6, String str7, AuthenticatingUser authenticatingUser, ArrayList arrayList, @UserVerificationPreference int i, UiCustomization uiCustomization) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = z;
        this.zzg = accountPickerOptions;
        this.zzh = str6;
        this.zzi = str7;
        this.zzj = authenticatingUser;
        this.zzk = arrayList;
        this.zzl = i;
        this.zzm = uiCustomization;
    }
}
