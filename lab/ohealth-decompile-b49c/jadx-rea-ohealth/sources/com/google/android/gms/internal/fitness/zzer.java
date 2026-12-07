package com.google.android.gms.internal.fitness;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.wdr;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzer extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzer> CREATOR = new wdr();
    private final List<DataType> zzlf;

    public zzer(List<DataType> list) {
        this.zzlf = list;
    }

    public final List<DataType> getDataTypes() {
        return Collections.unmodifiableList(this.zzlf);
    }

    public final String toString() {
        return icd.c(this).a("dataTypes", this.zzlf).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, Collections.unmodifiableList(this.zzlf), false);
        xoh.b(parcel, iA);
    }
}
