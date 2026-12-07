package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.internal.fitness.zzbn;
import com.oplus.aiunit.vision.bas;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.kkq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class GoalsReadRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<GoalsReadRequest> CREATOR = new kkq();
    private final List<DataType> zzlf;
    private final List<Integer> zzno;

    @Nullable
    private final zzbn zzrl;
    private final List<Integer> zzrm;

    public static class a {
        public static /* synthetic */ List a(a aVar) {
            throw null;
        }

        public static /* synthetic */ List b(a aVar) {
            throw null;
        }

        public static /* synthetic */ List c(a aVar) {
            throw null;
        }
    }

    public GoalsReadRequest(@Nullable IBinder iBinder, List<DataType> list, List<Integer> list2, List<Integer> list3) {
        this.zzrl = iBinder == null ? null : com.google.android.gms.internal.fitness.zzbm.zzf(iBinder);
        this.zzlf = list;
        this.zzrm = list2;
        this.zzno = list3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoalsReadRequest)) {
            return false;
        }
        GoalsReadRequest goalsReadRequest = (GoalsReadRequest) obj;
        return icd.a(this.zzlf, goalsReadRequest.zzlf) && icd.a(this.zzrm, goalsReadRequest.zzrm) && icd.a(this.zzno, goalsReadRequest.zzno);
    }

    @RecentlyNullable
    public List<String> getActivityNames() {
        if (this.zzno.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.zzno.iterator();
        while (it.hasNext()) {
            arrayList.add(bas.a(it.next().intValue()));
        }
        return arrayList;
    }

    @RecentlyNonNull
    public List<DataType> getDataTypes() {
        return this.zzlf;
    }

    @RecentlyNullable
    public List<Integer> getObjectiveTypes() {
        if (this.zzrm.isEmpty()) {
            return null;
        }
        return this.zzrm;
    }

    public int hashCode() {
        return icd.b(this.zzlf, this.zzrm, getActivityNames());
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("dataTypes", this.zzlf).a("objectiveTypes", this.zzrm).a("activities", getActivityNames()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        zzbn zzbnVar = this.zzrl;
        xoh.t(parcel, 1, zzbnVar == null ? null : zzbnVar.asBinder(), false);
        xoh.y(parcel, 2, getDataTypes(), false);
        xoh.y(parcel, 3, this.zzrm, false);
        xoh.y(parcel, 4, this.zzno, false);
        xoh.b(parcel, iA);
    }

    private GoalsReadRequest(a aVar) {
        this((zzbn) null, (List<DataType>) a.a(aVar), (List<Integer>) a.b(aVar), (List<Integer>) a.c(aVar));
    }

    public GoalsReadRequest(GoalsReadRequest goalsReadRequest, zzbn zzbnVar) {
        this(zzbnVar, goalsReadRequest.getDataTypes(), goalsReadRequest.zzrm, goalsReadRequest.zzno);
    }

    private GoalsReadRequest(@Nullable zzbn zzbnVar, List<DataType> list, List<Integer> list2, List<Integer> list3) {
        this(zzbnVar == null ? null : zzbnVar.asBinder(), list, list2, list3);
    }
}
