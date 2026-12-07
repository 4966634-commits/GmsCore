package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.j2s;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class HintRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = new j2s();
    private final String[] zzab;
    private final boolean zzae;

    @Nullable
    private final String zzaf;

    @Nullable
    private final String zzag;
    private final CredentialPickerConfig zzai;
    private final boolean zzaj;
    private final boolean zzak;
    private final int zzv;

    public static final class a {
        public static /* synthetic */ CredentialPickerConfig a(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean b(a aVar) {
            throw null;
        }

        public static /* synthetic */ boolean c(a aVar) {
            throw null;
        }

        public static /* synthetic */ String[] d(a aVar) {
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

    public HintRequest(int i, CredentialPickerConfig credentialPickerConfig, boolean z, boolean z2, String[] strArr, boolean z3, @Nullable String str, @Nullable String str2) {
        this.zzv = i;
        this.zzai = (CredentialPickerConfig) ise.l(credentialPickerConfig);
        this.zzaj = z;
        this.zzak = z2;
        this.zzab = (String[]) ise.l(strArr);
        if (i < 2) {
            this.zzae = true;
            this.zzaf = null;
            this.zzag = null;
        } else {
            this.zzae = z3;
            this.zzaf = str;
            this.zzag = str2;
        }
    }

    @NonNull
    public final String[] getAccountTypes() {
        return this.zzab;
    }

    @NonNull
    public final CredentialPickerConfig getHintPickerConfig() {
        return this.zzai;
    }

    @Nullable
    public final String getIdTokenNonce() {
        return this.zzag;
    }

    @Nullable
    public final String getServerClientId() {
        return this.zzaf;
    }

    public final boolean isEmailAddressIdentifierSupported() {
        return this.zzaj;
    }

    public final boolean isIdTokenRequested() {
        return this.zzae;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getHintPickerConfig(), i, false);
        xoh.g(parcel, 2, isEmailAddressIdentifierSupported());
        xoh.g(parcel, 3, this.zzak);
        xoh.I(parcel, 4, getAccountTypes(), false);
        xoh.g(parcel, 5, isIdTokenRequested());
        xoh.H(parcel, 6, getServerClientId(), false);
        xoh.H(parcel, 7, getIdTokenNonce(), false);
        xoh.u(parcel, 1000, this.zzv);
        xoh.b(parcel, iA);
    }

    private HintRequest(a aVar) {
        this(2, a.a(aVar), a.b(aVar), a.c(aVar), a.d(aVar), a.e(aVar), a.f(aVar), a.g(aVar));
    }
}
