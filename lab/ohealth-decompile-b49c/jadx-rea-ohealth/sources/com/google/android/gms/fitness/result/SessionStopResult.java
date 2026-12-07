package com.google.android.gms.fitness.result;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Session;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.kxr;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class SessionStopResult extends AbstractSafeParcelable implements p2h {

    @RecentlyNonNull
    public static final Parcelable.Creator<SessionStopResult> CREATOR = new kxr();
    private final List<Session> zzqr;
    private final Status zzsv;

    public SessionStopResult(@RecentlyNonNull Status status, @RecentlyNonNull List<Session> list) {
        this.zzsv = status;
        this.zzqr = Collections.unmodifiableList(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionStopResult)) {
            return false;
        }
        SessionStopResult sessionStopResult = (SessionStopResult) obj;
        return this.zzsv.equals(sessionStopResult.zzsv) && icd.a(this.zzqr, sessionStopResult.zzqr);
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
        return icd.b(this.zzsv, this.zzqr);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("status", this.zzsv).a("sessions", this.zzqr).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 2, getStatus(), i, false);
        xoh.L(parcel, 3, getSessions(), false);
        xoh.b(parcel, iA);
    }
}
