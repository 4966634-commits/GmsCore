package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.dfq;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

/* loaded from: classes3.dex */
public final class zag extends AbstractSafeParcelable implements p2h {
    public static final Parcelable.Creator<zag> CREATOR = new dfq();
    private final List zaa;

    @Nullable
    private final String zab;

    public zag(List list, @Nullable String str) {
        this.zaa = list;
        this.zab = str;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zab != null ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.zaa;
        int iA = xoh.a(parcel);
        xoh.J(parcel, 1, list, false);
        xoh.H(parcel, 2, this.zab, false);
        xoh.b(parcel, iA);
    }
}
