package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.tos;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class SignInPassword extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInPassword> CREATOR = new tos();
    private final String zzbf;
    private final String zzbk;

    public SignInPassword(String str, String str2) {
        this.zzbf = ise.g(((String) ise.m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.zzbk = ise.f(str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return icd.a(this.zzbf, signInPassword.zzbf) && icd.a(this.zzbk, signInPassword.zzbk);
    }

    public String getId() {
        return this.zzbf;
    }

    public String getPassword() {
        return this.zzbk;
    }

    public int hashCode() {
        return icd.b(this.zzbf, this.zzbk);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getId(), false);
        xoh.H(parcel, 2, getPassword(), false);
        xoh.b(parcel, iA);
    }
}
