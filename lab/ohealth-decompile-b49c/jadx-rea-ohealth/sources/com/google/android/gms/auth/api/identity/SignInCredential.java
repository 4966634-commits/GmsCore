package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.wgs;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class SignInCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInCredential> CREATOR = new wgs();
    private final String zzbf;

    @Nullable
    private final String zzbg;

    @Nullable
    private final String zzbh;

    @Nullable
    private final String zzbi;

    @Nullable
    private final Uri zzbj;

    @Nullable
    private final String zzbk;

    @Nullable
    private final String zzbl;

    public SignInCredential(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Uri uri, @Nullable String str5, @Nullable String str6) {
        this.zzbf = ise.f(str);
        this.zzbg = str2;
        this.zzbh = str3;
        this.zzbi = str4;
        this.zzbj = uri;
        this.zzbk = str5;
        this.zzbl = str6;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return icd.a(this.zzbf, signInCredential.zzbf) && icd.a(this.zzbg, signInCredential.zzbg) && icd.a(this.zzbh, signInCredential.zzbh) && icd.a(this.zzbi, signInCredential.zzbi) && icd.a(this.zzbj, signInCredential.zzbj) && icd.a(this.zzbk, signInCredential.zzbk) && icd.a(this.zzbl, signInCredential.zzbl);
    }

    @Nullable
    public final String getDisplayName() {
        return this.zzbg;
    }

    @Nullable
    public final String getFamilyName() {
        return this.zzbi;
    }

    @Nullable
    public final String getGivenName() {
        return this.zzbh;
    }

    @Nullable
    public final String getGoogleIdToken() {
        return this.zzbl;
    }

    public final String getId() {
        return this.zzbf;
    }

    @Nullable
    public final String getPassword() {
        return this.zzbk;
    }

    @Nullable
    public final Uri getProfilePictureUri() {
        return this.zzbj;
    }

    public final int hashCode() {
        return icd.b(this.zzbf, this.zzbg, this.zzbh, this.zzbi, this.zzbj, this.zzbk, this.zzbl);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getId(), false);
        xoh.H(parcel, 2, getDisplayName(), false);
        xoh.H(parcel, 3, getGivenName(), false);
        xoh.H(parcel, 4, getFamilyName(), false);
        xoh.F(parcel, 5, getProfilePictureUri(), i, false);
        xoh.H(parcel, 6, getPassword(), false);
        xoh.H(parcel, 7, getGoogleIdToken(), false);
        xoh.b(parcel, iA);
    }
}
