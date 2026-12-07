package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.fitness.data.zzae;
import com.oplus.aiunit.vision.csr;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class SessionReadResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<SessionReadResult> CREATOR = new csr();
    private final List<Session> zzqr;
    private final Status zzsv;
    private final List<zzae> zzta;

    public SessionReadResult(@RecentlyNonNull List<Session> list, @RecentlyNonNull List<zzae> list2, @RecentlyNonNull Status status) {
        this.zzqr = list;
        this.zzta = Collections.unmodifiableList(list2);
        this.zzsv = status;
    }

    @RecentlyNonNull
    public static SessionReadResult zze(@RecentlyNonNull Status status) {
        return new SessionReadResult(new ArrayList(), new ArrayList(), status);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReadResult)) {
            return false;
        }
        SessionReadResult sessionReadResult = (SessionReadResult) obj;
        return this.zzsv.equals(sessionReadResult.zzsv) && icd.a(this.zzqr, sessionReadResult.zzqr) && icd.a(this.zzta, sessionReadResult.zzta);
    }

    @RecentlyNonNull
    public List<DataSet> getDataSet(@RecentlyNonNull Session session, @RecentlyNonNull DataType dataType) {
        ise.c(this.zzqr.contains(session), "Attempting to read data for session %s which was not returned", session);
        ArrayList arrayList = new ArrayList();
        for (zzae zzaeVar : this.zzta) {
            if (icd.a(session, zzaeVar.getSession()) && dataType.equals(zzaeVar.getDataSet().getDataType())) {
                arrayList.add(zzaeVar.getDataSet());
            }
        }
        return arrayList;
    }

    @RecentlyNonNull
    public List<Session> getSessions() {
        return this.zzqr;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @RecentlyNonNull
    public Status getStatus() {
        return this.zzsv;
    }

    public int hashCode() {
        return icd.b(this.zzsv, this.zzqr, this.zzta);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("sessions", this.zzqr).a("sessionDataSets", this.zzta).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getSessions(), false);
        xoh.L(parcel, 2, this.zzta, false);
        xoh.F(parcel, 3, getStatus(), i, false);
        xoh.b(parcel, iA);
    }

    @RecentlyNonNull
    public List<DataSet> getDataSet(@RecentlyNonNull Session session) {
        ise.c(this.zzqr.contains(session), "Attempting to read data for session %s which was not returned", session);
        ArrayList arrayList = new ArrayList();
        for (zzae zzaeVar : this.zzta) {
            if (icd.a(session, zzaeVar.getSession())) {
                arrayList.add(zzaeVar.getDataSet());
            }
        }
        return arrayList;
    }
}
