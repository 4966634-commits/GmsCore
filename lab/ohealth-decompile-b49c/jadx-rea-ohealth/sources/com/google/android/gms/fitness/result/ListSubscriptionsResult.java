package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Subscription;
import com.oplus.aiunit.vision.emr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class ListSubscriptionsResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<ListSubscriptionsResult> CREATOR = new emr();
    private final Status zzsv;
    private final List<Subscription> zzsz;

    public ListSubscriptionsResult(@RecentlyNonNull List<Subscription> list, @RecentlyNonNull Status status) {
        this.zzsz = list;
        this.zzsv = status;
    }

    @RecentlyNonNull
    public static ListSubscriptionsResult zzd(@RecentlyNonNull Status status) {
        return new ListSubscriptionsResult(Collections.EMPTY_LIST, status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListSubscriptionsResult)) {
            return false;
        }
        ListSubscriptionsResult listSubscriptionsResult = (ListSubscriptionsResult) obj;
        return this.zzsv.equals(listSubscriptionsResult.zzsv) && icd.a(this.zzsz, listSubscriptionsResult.zzsz);
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    @RecentlyNonNull
    public List<Subscription> getSubscriptions() {
        return this.zzsz;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzsz);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("subscriptions", this.zzsz).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getSubscriptions(), false);
        xoh.F(parcel, 2, getStatus(), i, false);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public List<Subscription> getSubscriptions(@RecentlyNonNull DataType dataType) {
        ArrayList arrayList = new ArrayList();
        for (Subscription subscription : this.zzsz) {
            if (dataType.equals(subscription.zzs())) {
                arrayList.add(subscription);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
