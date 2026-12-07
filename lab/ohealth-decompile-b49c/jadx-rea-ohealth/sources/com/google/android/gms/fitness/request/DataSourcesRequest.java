package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzbh;
import com.oplus.aiunit.vision.drs;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

/* loaded from: classes3.dex */
public class DataSourcesRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataSourcesRequest> CREATOR = new drs();
    private final List<DataType> zzlf;
    private final List<Integer> zzrg;
    private final boolean zzrh;

    @Nullable
    private final zzbh zzri;

    public static class a {
        public static /* synthetic */ List a(a aVar) {
            throw null;
        }

        public static /* synthetic */ List b(a aVar) {
            throw null;
        }
    }

    public DataSourcesRequest(List<DataType> list, List<Integer> list2, boolean z, @Nullable IBinder iBinder) {
        this.zzlf = list;
        this.zzrg = list2;
        this.zzrh = z;
        this.zzri = iBinder == null ? null : com.google.android.gms.internal.fitness.zzbg.zzd(iBinder);
    }

    @RecentlyNonNull
    public List<DataType> getDataTypes() {
        return this.zzlf;
    }

    @RecentlyNonNull
    public String toString() {
        icd.a aVarA = icd.c(this).a("dataTypes", this.zzlf).a("sourceTypes", this.zzrg);
        if (this.zzrh) {
            aVarA.a("includeDbOnlySources", "true");
        }
        return aVarA.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getDataTypes(), false);
        xoh.w(parcel, 2, this.zzrg, false);
        xoh.g(parcel, 3, this.zzrh);
        zzbh zzbhVar = this.zzri;
        xoh.t(parcel, 4, zzbhVar == null ? null : zzbhVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    private DataSourcesRequest(a aVar) {
        this((List<DataType>) a.a(aVar), (List<Integer>) a.b(aVar), false, (zzbh) null);
    }

    public DataSourcesRequest(DataSourcesRequest dataSourcesRequest, zzbh zzbhVar) {
        this(dataSourcesRequest.zzlf, dataSourcesRequest.zzrg, dataSourcesRequest.zzrh, zzbhVar);
    }

    private DataSourcesRequest(List<DataType> list, List<Integer> list2, boolean z, @Nullable zzbh zzbhVar) {
        this.zzlf = list;
        this.zzrg = list2;
        this.zzrh = z;
        this.zzri = zzbhVar;
    }
}
