package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new com.google.android.gms.auth.api.identity.a();
    private final PasswordRequestOptions zzas;
    private final GoogleIdTokenRequestOptions zzat;

    @Nullable
    private final String zzau;
    private final boolean zzav;

    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new b();
        private final boolean zzaw;

        @Nullable
        private final String zzax;

        @Nullable
        private final String zzay;
        private final boolean zzaz;

        @Nullable
        private final String zzba;

        @Nullable
        private final List<String> zzbb;

        public static final class a {
            public boolean a = false;

            @Nullable
            public String b = null;

            @Nullable
            public String c = null;
            public boolean d = true;

            @Nullable
            public String e = null;

            @Nullable
            public List<String> f = null;

            public final GoogleIdTokenRequestOptions a() {
                return new GoogleIdTokenRequestOptions(this.a, this.b, this.c, this.d, null, null);
            }

            public final a b(boolean z) {
                this.a = z;
                return this;
            }
        }

        public GoogleIdTokenRequestOptions(boolean z, @Nullable String str, @Nullable String str2, boolean z2, @Nullable String str3, @Nullable List<String> list) {
            this.zzaw = z;
            if (z) {
                ise.m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.zzax = str;
            this.zzay = str2;
            this.zzaz = z2;
            this.zzbb = BeginSignInRequest.zzc(list);
            this.zzba = str3;
        }

        public static a builder() {
            return new a();
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.zzaw == googleIdTokenRequestOptions.zzaw && icd.a(this.zzax, googleIdTokenRequestOptions.zzax) && icd.a(this.zzay, googleIdTokenRequestOptions.zzay) && this.zzaz == googleIdTokenRequestOptions.zzaz && icd.a(this.zzba, googleIdTokenRequestOptions.zzba) && icd.a(this.zzbb, googleIdTokenRequestOptions.zzbb);
        }

        public final boolean filterByAuthorizedAccounts() {
            return this.zzaz;
        }

        @Nullable
        public final String getNonce() {
            return this.zzay;
        }

        @Nullable
        public final String getServerClientId() {
            return this.zzax;
        }

        public final int hashCode() {
            return icd.b(Boolean.valueOf(this.zzaw), this.zzax, this.zzay, Boolean.valueOf(this.zzaz), this.zzba, this.zzbb);
        }

        public final boolean isSupported() {
            return this.zzaw;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.g(parcel, 1, isSupported());
            xoh.H(parcel, 2, getServerClientId(), false);
            xoh.H(parcel, 3, getNonce(), false);
            xoh.g(parcel, 4, filterByAuthorizedAccounts());
            xoh.H(parcel, 5, this.zzba, false);
            xoh.J(parcel, 6, this.zzbb, false);
            xoh.b(parcel, iA);
        }
    }

    public static final class PasswordRequestOptions extends AbstractSafeParcelable {
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new c();
        private final boolean zzaw;

        public static final class a {
            public boolean a = false;

            public final PasswordRequestOptions a() {
                return new PasswordRequestOptions(this.a);
            }

            public final a b(boolean z) {
                this.a = z;
                return this;
            }
        }

        public PasswordRequestOptions(boolean z) {
            this.zzaw = z;
        }

        public static a builder() {
            return new a();
        }

        public final boolean equals(@Nullable Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.zzaw == ((PasswordRequestOptions) obj).zzaw;
        }

        public final int hashCode() {
            return icd.b(Boolean.valueOf(this.zzaw));
        }

        public final boolean isSupported() {
            return this.zzaw;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.g(parcel, 1, isSupported());
            xoh.b(parcel, iA);
        }
    }

    public static final class a {
        public PasswordRequestOptions a = PasswordRequestOptions.builder().b(false).a();
        public GoogleIdTokenRequestOptions b = GoogleIdTokenRequestOptions.builder().b(false).a();

        @Nullable
        public String c;
        public boolean d;

        public final a a(boolean z) {
            this.d = z;
            return this;
        }

        public final a b(@NonNull GoogleIdTokenRequestOptions googleIdTokenRequestOptions) {
            this.b = (GoogleIdTokenRequestOptions) ise.l(googleIdTokenRequestOptions);
            return this;
        }

        public final a c(@NonNull PasswordRequestOptions passwordRequestOptions) {
            this.a = (PasswordRequestOptions) ise.l(passwordRequestOptions);
            return this;
        }

        public final a d(@NonNull String str) {
            this.c = str;
            return this;
        }
    }

    public BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, @Nullable String str, boolean z) {
        this.zzas = (PasswordRequestOptions) ise.l(passwordRequestOptions);
        this.zzat = (GoogleIdTokenRequestOptions) ise.l(googleIdTokenRequestOptions);
        this.zzau = str;
        this.zzav = z;
    }

    public static a builder() {
        return new a();
    }

    public static a zzc(BeginSignInRequest beginSignInRequest) {
        ise.l(beginSignInRequest);
        a aVarA = builder().b(beginSignInRequest.getGoogleIdTokenRequestOptions()).c(beginSignInRequest.getPasswordRequestOptions()).a(beginSignInRequest.zzav);
        String str = beginSignInRequest.zzau;
        if (str != null) {
            aVarA.d(str);
        }
        return aVarA;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return icd.a(this.zzas, beginSignInRequest.zzas) && icd.a(this.zzat, beginSignInRequest.zzat) && icd.a(this.zzau, beginSignInRequest.zzau) && this.zzav == beginSignInRequest.zzav;
    }

    public final GoogleIdTokenRequestOptions getGoogleIdTokenRequestOptions() {
        return this.zzat;
    }

    public final PasswordRequestOptions getPasswordRequestOptions() {
        return this.zzas;
    }

    public final int hashCode() {
        return icd.b(this.zzas, this.zzat, this.zzau, Boolean.valueOf(this.zzav));
    }

    public final boolean isAutoSelectEnabled() {
        return this.zzav;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getPasswordRequestOptions(), i, false);
        xoh.F(parcel, 2, getGoogleIdTokenRequestOptions(), i, false);
        xoh.H(parcel, 3, this.zzau, false);
        xoh.g(parcel, 4, isAutoSelectEnabled());
        xoh.b(parcel, iA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static List<String> zzc(@Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        return arrayList;
    }
}
