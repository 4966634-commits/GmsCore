package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.ylr;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class CredentialRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CredentialRequest> CREATOR = new ylr();
    private final boolean zzaa;
    private final String[] zzab;
    private final CredentialPickerConfig zzac;
    private final CredentialPickerConfig zzad;
    private final boolean zzae;

    @Nullable
    private final String zzaf;

    @Nullable
    private final String zzag;
    private final boolean zzah;
    private final int zzv;

    public static final class a {
        public static /* synthetic */ boolean a(a aVar) {
            throw null;
        }

        public static /* synthetic */ String[] b(a aVar) {
            throw null;
        }

        public static /* synthetic */ CredentialPickerConfig c(a aVar) {
            throw null;
        }

        public static /* synthetic */ CredentialPickerConfig d(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean e(a aVar) {
            throw null;
        }

        public static /* synthetic */ String f(a aVar) {
            throw null;
        }

        public static /* synthetic */ String g(a aVar) {
            throw null;
        }
    }

    public CredentialRequest(int i, boolean z, String[] strArr, @Nullable CredentialPickerConfig credentialPickerConfig, @Nullable CredentialPickerConfig credentialPickerConfig2, boolean z2, @Nullable String str, @Nullable String str2, boolean z3) {
        this.zzv = i;
        this.zzaa = z;
        this.zzab = (String[]) ise.l(strArr);
        this.zzac = credentialPickerConfig == null ? new CredentialPickerConfig.a().a() : credentialPickerConfig;
        this.zzad = credentialPickerConfig2 == null ? new CredentialPickerConfig.a().a() : credentialPickerConfig2;
        if (i < 3) {
            this.zzae = true;
            this.zzaf = null;
            this.zzag = null;
        } else {
            this.zzae = z2;
            this.zzaf = str;
            this.zzag = str2;
        }
        this.zzah = z3;
    }

    @NonNull
    public final String[] getAccountTypes() {
        return this.zzab;
    }

    @NonNull
    public final Set<String> getAccountTypesSet() {
        return new HashSet(Arrays.asList(this.zzab));
    }

    @NonNull
    public final CredentialPickerConfig getCredentialHintPickerConfig() {
        return this.zzad;
    }

    @NonNull
    public final CredentialPickerConfig getCredentialPickerConfig() {
        return this.zzac;
    }

    @Nullable
    public final String getIdTokenNonce() {
        return this.zzag;
    }

    @Nullable
    public final String getServerClientId() {
        return this.zzaf;
    }

    @Deprecated
    public final boolean getSupportsPasswordLogin() {
        return isPasswordLoginSupported();
    }

    public final boolean isIdTokenRequested() {
        return this.zzae;
    }

    public final boolean isPasswordLoginSupported() {
        return this.zzaa;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, isPasswordLoginSupported());
        xoh.I(parcel, 2, getAccountTypes(), false);
        xoh.F(parcel, 3, getCredentialPickerConfig(), i, false);
        xoh.F(parcel, 4, getCredentialHintPickerConfig(), i, false);
        xoh.g(parcel, 5, isIdTokenRequested());
        xoh.H(parcel, 6, getServerClientId(), false);
        xoh.H(parcel, 7, getIdTokenNonce(), false);
        xoh.g(parcel, 8, this.zzah);
        xoh.u(parcel, 1000, this.zzv);
        xoh.b(parcel, iA);
    }

    private CredentialRequest(a aVar) {
        this(4, a.a(aVar), a.b(aVar), a.c(aVar), a.d(aVar), a.e(aVar), a.f(aVar), a.g(aVar), false);
    }
}
