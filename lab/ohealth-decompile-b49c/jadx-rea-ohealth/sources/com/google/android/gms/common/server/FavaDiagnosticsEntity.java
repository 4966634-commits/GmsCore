package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ubq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new ubq();
    final int zaa;

    @NonNull
    public final String zab;
    public final int zac;

    public FavaDiagnosticsEntity(int i, @NonNull String str, int i2) {
        this.zaa = i;
        this.zab = str;
        this.zac = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.zaa;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.H(parcel, 2, this.zab, false);
        xoh.u(parcel, 3, this.zac);
        xoh.b(parcel, iA);
    }

    public FavaDiagnosticsEntity(@NonNull String str, int i) {
        this.zaa = 1;
        this.zab = str;
        this.zac = i;
    }
}
