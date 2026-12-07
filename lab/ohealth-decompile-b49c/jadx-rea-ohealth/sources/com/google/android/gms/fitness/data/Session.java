package com.google.android.gms.fitness.data;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.media3.common.MimeTypes;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzkn;
import com.oplus.aiunit.vision.bas;
import com.oplus.aiunit.vision.clq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yoh;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class Session extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Session> CREATOR = new clq();

    @RecentlyNonNull
    public static final String EXTRA_SESSION = "vnd.google.fitness.session";

    @RecentlyNonNull
    public static final String MIME_TYPE_PREFIX = "vnd.google.fitness.session/";
    private final String description;

    @Nullable
    private final String name;
    private final long zzkr;
    private final long zzks;
    private final int zzlg;
    private final zza zzlw;
    private final String zzod;

    @Nullable
    private final Long zzoe;

    public static class a {
        public String d;

        @Nullable
        public Long g;
        public long a = 0;
        public long b = 0;

        @Nullable
        public String c = null;
        public String e = "";
        public int f = 4;

        @RecentlyNonNull
        public Session a() {
            ise.s(this.a > 0, "Start time should be specified.");
            long j = this.b;
            ise.s(j == 0 || j > this.a, "End time should be later than start time.");
            if (this.d == null) {
                String str = this.c;
                if (str == null) {
                    str = "";
                }
                long j2 = this.a;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20);
                sb.append(str);
                sb.append(j2);
                this.d = sb.toString();
            }
            return new Session(this);
        }

        @RecentlyNonNull
        public a b(@RecentlyNonNull String str) {
            int iB = bas.b(str);
            zzkn zzknVarZza = zzkn.zza(iB, zzkn.UNKNOWN);
            ise.c(!(zzknVarZza.zzdz() && !zzknVarZza.equals(zzkn.SLEEP)), "Unsupported session activity type %s.", Integer.valueOf(iB));
            this.f = iB;
            return this;
        }

        @RecentlyNonNull
        public a c(long j, @RecentlyNonNull TimeUnit timeUnit) {
            ise.s(j >= 0, "End time should be positive.");
            this.b = timeUnit.toMillis(j);
            return this;
        }

        @RecentlyNonNull
        public a d(long j, @RecentlyNonNull TimeUnit timeUnit) {
            ise.s(j > 0, "Start time should be positive.");
            this.a = timeUnit.toMillis(j);
            return this;
        }
    }

    public Session(long j, long j2, @Nullable String str, String str2, String str3, int i, zza zzaVar, @Nullable Long l) {
        this.zzkr = j;
        this.zzks = j2;
        this.name = str;
        this.zzod = str2;
        this.description = str3;
        this.zzlg = i;
        this.zzlw = zzaVar;
        this.zzoe = l;
    }

    @RecentlyNullable
    public static Session extract(@RecentlyNonNull Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Session) yoh.b(intent, EXTRA_SESSION, CREATOR);
    }

    @RecentlyNonNull
    public static String getMimeType(@RecentlyNonNull String str) {
        String strValueOf = String.valueOf(str);
        return strValueOf.length() != 0 ? MIME_TYPE_PREFIX.concat(strValueOf) : new String(MIME_TYPE_PREFIX);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Session)) {
            return false;
        }
        Session session = (Session) obj;
        return this.zzkr == session.zzkr && this.zzks == session.zzks && icd.a(this.name, session.name) && icd.a(this.zzod, session.zzod) && icd.a(this.description, session.description) && icd.a(this.zzlw, session.zzlw) && this.zzlg == session.zzlg;
    }

    public long getActiveTime(@RecentlyNonNull TimeUnit timeUnit) {
        Long l = this.zzoe;
        if (l != null) {
            return timeUnit.convert(l.longValue(), TimeUnit.MILLISECONDS);
        }
        throw new IllegalStateException("Active time is not set");
    }

    @RecentlyNonNull
    public String getActivity() {
        return bas.a(this.zzlg);
    }

    @RecentlyNullable
    public String getAppPackageName() {
        zza zzaVar = this.zzlw;
        if (zzaVar == null) {
            return null;
        }
        return zzaVar.getPackageName();
    }

    @RecentlyNonNull
    public String getDescription() {
        return this.description;
    }

    public long getEndTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzks, TimeUnit.MILLISECONDS);
    }

    @RecentlyNonNull
    public String getIdentifier() {
        return this.zzod;
    }

    @RecentlyNullable
    public String getName() {
        return this.name;
    }

    public long getStartTime(@RecentlyNonNull TimeUnit timeUnit) {
        return timeUnit.convert(this.zzkr, TimeUnit.MILLISECONDS);
    }

    public boolean hasActiveTime() {
        return this.zzoe != null;
    }

    public int hashCode() {
        return icd.b(Long.valueOf(this.zzkr), Long.valueOf(this.zzks), this.zzod);
    }

    public boolean isOngoing() {
        return this.zzks == 0;
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("startTime", Long.valueOf(this.zzkr)).a("endTime", Long.valueOf(this.zzks)).a("name", this.name).a("identifier", this.zzod).a("description", this.description).a("activity", Integer.valueOf(this.zzlg)).a(MimeTypes.BASE_TYPE_APPLICATION, this.zzlw).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zzkr);
        xoh.z(parcel, 2, this.zzks);
        xoh.H(parcel, 3, getName(), false);
        xoh.H(parcel, 4, getIdentifier(), false);
        xoh.H(parcel, 5, getDescription(), false);
        xoh.u(parcel, 7, this.zzlg);
        xoh.F(parcel, 8, this.zzlw, i, false);
        xoh.C(parcel, 9, this.zzoe, false);
        xoh.b(parcel, iA);
    }

    private Session(a aVar) {
        this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, null, aVar.g);
    }
}
