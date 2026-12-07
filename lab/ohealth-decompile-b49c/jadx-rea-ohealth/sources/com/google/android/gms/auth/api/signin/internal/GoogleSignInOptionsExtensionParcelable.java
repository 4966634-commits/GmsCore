package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ii8;
import com.oplus.aiunit.vision.pbq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new pbq();
    final int zaa;
    private int zab;
    private Bundle zac;

    public GoogleSignInOptionsExtensionParcelable(int i, int i2, Bundle bundle) {
        this.zaa = i;
        this.zab = i2;
        this.zac = bundle;
    }

    public int getType() {
        return this.zab;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zaa);
        xoh.u(parcel, 2, getType());
        xoh.j(parcel, 3, this.zac, false);
        xoh.b(parcel, iA);
    }

    public GoogleSignInOptionsExtensionParcelable(@NonNull ii8 ii8Var) {
        this(1, ii8Var.a(), ii8Var.toBundle());
    }
}
