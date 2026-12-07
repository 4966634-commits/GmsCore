package com.google.android.gms.fitness.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.kmq;
import com.oplus.aiunit.vision.xoh;
import java.util.Locale;

/* loaded from: classes3.dex */
public class Subscription extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Subscription> CREATOR = new kmq();
    private final DataType zzkp;
    private final DataSource zzkq;
    private final long zzof;
    private final int zzog;
    private final int zzoh;

    public Subscription(DataSource dataSource, DataType dataType, long j, int i, int i2) {
        this.zzkq = dataSource;
        this.zzkp = dataType;
        this.zzof = j;
        this.zzog = i;
        this.zzoh = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return icd.a(this.zzkq, subscription.zzkq) && icd.a(this.zzkp, subscription.zzkp) && this.zzof == subscription.zzof && this.zzog == subscription.zzog && this.zzoh == subscription.zzoh;
    }

    @RecentlyNullable
    public DataSource getDataSource() {
        return this.zzkq;
    }

    @RecentlyNullable
    public DataType getDataType() {
        return this.zzkp;
    }

    public int hashCode() {
        DataSource dataSource = this.zzkq;
        return icd.b(dataSource, dataSource, Long.valueOf(this.zzof), Integer.valueOf(this.zzog), Integer.valueOf(this.zzoh));
    }

    @RecentlyNonNull
    public String toDebugString() {
        Locale locale = Locale.US;
        DataSource dataSource = this.zzkq;
        return String.format(locale, "Subscription{%s}, subscriptionType{%d}", dataSource == null ? this.zzkp.getName() : dataSource.toDebugString(), Integer.valueOf(this.zzoh));
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("dataSource", this.zzkq).a("dataType", this.zzkp).a("samplingIntervalMicros", Long.valueOf(this.zzof)).a("accuracyMode", Integer.valueOf(this.zzog)).a("subscriptionType", Integer.valueOf(this.zzoh)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataSource(), i, false);
        xoh.F(parcel, 2, getDataType(), i, false);
        xoh.z(parcel, 3, this.zzof);
        xoh.u(parcel, 4, this.zzog);
        xoh.u(parcel, 5, this.zzoh);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public final DataType zzs() {
        DataType dataType = this.zzkp;
        return dataType == null ? this.zzkq.getDataType() : dataType;
    }
}
