package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.a2s;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new a2s();

    @Nullable
    private final String zzau;
    private final SignInPassword zzbe;

    public static final class a {
        public SignInPassword a;

        @Nullable
        public String b;

        public final a a(@NonNull SignInPassword signInPassword) {
            this.a = signInPassword;
            return this;
        }

        public final a b(@NonNull String str) {
            this.b = str;
            return this;
        }
    }

    public SavePasswordRequest(SignInPassword signInPassword, @Nullable String str) {
        this.zzbe = (SignInPassword) ise.l(signInPassword);
        this.zzau = str;
    }

    public static a builder() {
        return new a();
    }

    public static a zzc(SavePasswordRequest savePasswordRequest) {
        ise.l(savePasswordRequest);
        a aVarA = builder().a(savePasswordRequest.getSignInPassword());
        String str = savePasswordRequest.zzau;
        if (str != null) {
            aVarA.b(str);
        }
        return aVarA;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return icd.a(this.zzbe, savePasswordRequest.zzbe) && icd.a(this.zzau, savePasswordRequest.zzau);
    }

    public SignInPassword getSignInPassword() {
        return this.zzbe;
    }

    public int hashCode() {
        return icd.b(this.zzbe, this.zzau);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getSignInPassword(), i, false);
        xoh.H(parcel, 2, this.zzau, false);
        xoh.b(parcel, iA);
    }
}
