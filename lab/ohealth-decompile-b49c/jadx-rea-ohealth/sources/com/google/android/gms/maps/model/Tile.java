package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ekq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class Tile extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Tile> CREATOR = new ekq();

    @Nullable
    public final byte[] data;
    public final int height;
    public final int width;

    public Tile(int i, int i2, @Nullable byte[] bArr) {
        this.width = i;
        this.height = i2;
        this.data = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.width;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.u(parcel, 3, this.height);
        xoh.l(parcel, 4, this.data, false);
        xoh.b(parcel, iA);
    }
}
