package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.e5r;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new e5r();

    @Deprecated
    private String zzcd;
    private GoogleSignInAccount zzce;

    @Deprecated
    private String zzcf;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.zzce = googleSignInAccount;
        this.zzcd = ise.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.zzcf = ise.g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    public final GoogleSignInAccount getGoogleSignInAccount() {
        return this.zzce;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 4, this.zzcd, false);
        xoh.F(parcel, 7, this.zzce, i, false);
        xoh.H(parcel, 8, this.zzcf, false);
        xoh.b(parcel, iA);
    }
}
