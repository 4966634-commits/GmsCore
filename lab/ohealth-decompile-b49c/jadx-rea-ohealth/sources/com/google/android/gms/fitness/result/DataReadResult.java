package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Bucket;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.RawBucket;
import com.google.android.gms.fitness.data.RawDataSet;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.sxq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class DataReadResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataReadResult> CREATOR = new sxq();
    private final List<DataSet> zzlh;
    private final List<DataSource> zzlr;
    private final Status zzsv;
    private final List<Bucket> zzsw;
    private int zzsx;

    public DataReadResult(List<RawDataSet> list, Status status, List<RawBucket> list2, int i, List<DataSource> list3) {
        this.zzsv = status;
        this.zzsx = i;
        this.zzlr = list3;
        this.zzlh = new ArrayList(list.size());
        Iterator<RawDataSet> it = list.iterator();
        while (it.hasNext()) {
            this.zzlh.add(new DataSet(it.next(), list3));
        }
        this.zzsw = new ArrayList(list2.size());
        Iterator<RawBucket> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.zzsw.add(new Bucket(it2.next(), list3));
        }
    }

    @RecentlyNonNull
    public static DataReadResult zza(@RecentlyNonNull Status status, @RecentlyNonNull List<DataType> list, @RecentlyNonNull List<DataSource> list2) {
        ArrayList arrayList = new ArrayList();
        Iterator<DataSource> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(DataSet.builder(it.next()).b());
        }
        Iterator<DataType> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(DataSet.builder(new DataSource.a().d(1).b(it2.next()).c("Default").a()).b());
        }
        return new DataReadResult(arrayList, Collections.EMPTY_LIST, status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataReadResult)) {
            return false;
        }
        DataReadResult dataReadResult = (DataReadResult) obj;
        return this.zzsv.equals(dataReadResult.zzsv) && icd.a(this.zzlh, dataReadResult.zzlh) && icd.a(this.zzsw, dataReadResult.zzsw);
    }

    @RecentlyNonNull
    public List<Bucket> getBuckets() {
        return this.zzsw;
    }

    @RecentlyNonNull
    public DataSet getDataSet(@RecentlyNonNull DataType dataType) {
        for (DataSet dataSet : this.zzlh) {
            if (dataType.equals(dataSet.getDataType())) {
                return dataSet;
            }
        }
        return DataSet.builder(new DataSource.a().d(1).b(dataType).a()).b();
    }

    @RecentlyNonNull
    public List<DataSet> getDataSets() {
        return this.zzlh;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzlh, this.zzsw);
    }

    @RecentlyNonNull
    public String toString() {
        Object string;
        icd.a aVarA = icd.c(this).a("status", this.zzsv);
        if (this.zzlh.size() > 5) {
            int size = this.zzlh.size();
            StringBuilder sb = new StringBuilder(21);
            sb.append(size);
            sb.append(" data sets");
            string = sb.toString();
        } else {
            string = this.zzlh;
        }
        icd.a aVarA2 = aVarA.a("dataSets", string);
        int size2 = this.zzsw.size();
        List<Bucket> list = this.zzsw;
        Object string2 = list;
        if (size2 > 5) {
            int size3 = list.size();
            StringBuilder sb2 = new StringBuilder(19);
            sb2.append(size3);
            sb2.append(" buckets");
            string2 = sb2.toString();
        }
        return aVarA2.a("buckets", string2).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        ArrayList arrayList = new ArrayList(this.zzlh.size());
        Iterator<DataSet> it = this.zzlh.iterator();
        while (it.hasNext()) {
            arrayList.add(new RawDataSet(it.next(), this.zzlr));
        }
        xoh.y(parcel, 1, arrayList, false);
        xoh.F(parcel, 2, getStatus(), i, false);
        ArrayList arrayList2 = new ArrayList(this.zzsw.size());
        Iterator<Bucket> it2 = this.zzsw.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new RawBucket(it2.next(), this.zzlr));
        }
        xoh.y(parcel, 3, arrayList2, false);
        xoh.u(parcel, 5, this.zzsx);
        xoh.L(parcel, 6, this.zzlr, false);
        xoh.b(parcel, iA);
    }

    public final int zzab() {
        return this.zzsx;
    }

    public final void zzb(@RecentlyNonNull DataReadResult dataReadResult) {
        Iterator<DataSet> it = dataReadResult.getDataSets().iterator();
        while (it.hasNext()) {
            zza(it.next(), this.zzlh);
        }
        for (Bucket bucket : dataReadResult.getBuckets()) {
            Iterator<Bucket> it2 = this.zzsw.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    this.zzsw.add(bucket);
                    break;
                }
                Bucket next = it2.next();
                if (next.zza(bucket)) {
                    Iterator<DataSet> it3 = bucket.getDataSets().iterator();
                    while (it3.hasNext()) {
                        zza(it3.next(), next.getDataSets());
                    }
                }
            }
        }
    }

    @RecentlyNonNull
    public DataSet getDataSet(@RecentlyNonNull DataSource dataSource) {
        for (DataSet dataSet : this.zzlh) {
            if (dataSource.equals(dataSet.getDataSource())) {
                return dataSet;
            }
        }
        return DataSet.builder(dataSource).b();
    }

    private DataReadResult(List<DataSet> list, List<Bucket> list2, Status status) {
        this.zzlh = list;
        this.zzsv = status;
        this.zzsw = list2;
        this.zzsx = 1;
        this.zzlr = new ArrayList();
    }

    private static void zza(DataSet dataSet, List<DataSet> list) {
        for (DataSet dataSet2 : list) {
            if (dataSet2.getDataSource().equals(dataSet.getDataSource())) {
                dataSet2.zza(dataSet.getDataPoints());
                return;
            }
        }
        list.add(dataSet);
    }
}
