package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zlr;

/* loaded from: classes3.dex */
public class GetSignInIntentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new zlr();

    @Nullable
    private String zzau;
    private final String zzax;

    @Nullable
    private final String zzbd;

    public static final class a {
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String c;

        public final a a(@Nullable String str) {
            this.b = str;
            return this;
        }

        public final a b(String str) {
            ise.l(str);
            this.a = str;
            return this;
        }

        public final a c(@Nullable String str) {
            this.c = str;
            return this;
        }
    }

    public GetSignInIntentRequest(String str, @Nullable String str2, @Nullable String str3) {
        ise.l(str);
        this.zzax = str;
        this.zzbd = str2;
        this.zzau = str3;
    }

    public static a builder() {
        return new a();
    }

    public static a zzc(GetSignInIntentRequest getSignInIntentRequest) {
        ise.l(getSignInIntentRequest);
        a aVarA = builder().b(getSignInIntentRequest.getServerClientId()).a(getSignInIntentRequest.getHostedDomainFilter());
        String str = getSignInIntentRequest.zzau;
        if (str != null) {
            aVarA.c(str);
        }
        return aVarA;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return icd.a(this.zzax, getSignInIntentRequest.zzax) && icd.a(this.zzbd, getSignInIntentRequest.zzbd) && icd.a(this.zzau, getSignInIntentRequest.zzau);
    }

    @Nullable
    public String getHostedDomainFilter() {
        return this.zzbd;
    }

    public String getServerClientId() {
        return this.zzax;
    }

    public int hashCode() {
        return icd.b(this.zzax, this.zzbd, this.zzau);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getServerClientId(), false);
        xoh.H(parcel, 2, getHostedDomainFilter(), false);
        xoh.H(parcel, 3, this.zzau, false);
        xoh.b(parcel, iA);
    }
}
