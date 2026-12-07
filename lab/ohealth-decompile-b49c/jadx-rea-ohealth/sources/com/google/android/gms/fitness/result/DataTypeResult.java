package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.rar;
import com.oplus.aiunit.vision.xoh;

@Deprecated
/* loaded from: classes3.dex */
public class DataTypeResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataTypeResult> CREATOR = new rar();

    @Nullable
    private final DataType zzkp;
    private final Status zzsv;

    public DataTypeResult(@RecentlyNonNull Status status, @Nullable DataType dataType) {
        this.zzsv = status;
        this.zzkp = dataType;
    }

    @RecentlyNonNull
    public static DataTypeResult zzc(@RecentlyNonNull Status status) {
        return new DataTypeResult(status, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataTypeResult)) {
            return false;
        }
        DataTypeResult dataTypeResult = (DataTypeResult) obj;
        return this.zzsv.equals(dataTypeResult.zzsv) && icd.a(this.zzkp, dataTypeResult.zzkp);
    }

    @RecentlyNullable
    public DataType getDataType() {
        return this.zzkp;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzkp);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("dataType", this.zzkp).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getStatus(), i, false);
        xoh.F(parcel, 3, getDataType(), i, false);
        xoh.b(parcel, iA);
    }
}
