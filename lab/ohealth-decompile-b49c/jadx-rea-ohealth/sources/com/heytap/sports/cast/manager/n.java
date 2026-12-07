package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/n;", "", "<init>", "()V", "", "activeSessionId", "snapshotSessionId", "persistedActiveSessionId", "Lcom/heytap/sports/cast/manager/n$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJJ)Lcom/heytap/sports/cast/manager/n$a;", "incomingSessionId", "", "d", "(JJJ)Z", "castOffSessionId", "b", "phoneSportInProgress", "c", "(JJZ)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class n {

    @NotNull
    public static final n a = new n();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a;", "", "<init>", "()V", "c", "e", "d", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/n$a$a;", "Lcom/heytap/sports/cast/manager/n$a$b;", "Lcom/heytap/sports/cast/manager/n$a$c;", "Lcom/heytap/sports/cast/manager/n$a$d;", "Lcom/heytap/sports/cast/manager/n$a$e;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a$a;", "Lcom/heytap/sports/cast/manager/n$a;", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.cast.manager.n$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class FinalizeStaleAndSuppressNew extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final long sessionId;

            public FinalizeStaleAndSuppressNew(long j) {
                super(null);
                this.sessionId = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getSessionId() {
                return this.sessionId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinalizeStaleAndSuppressNew) && this.sessionId == ((FinalizeStaleAndSuppressNew) other).sessionId;
            }

            public int hashCode() {
                return Long.hashCode(this.sessionId);
            }

            @NotNull
            public String toString() {
                return "FinalizeStaleAndSuppressNew(sessionId=" + this.sessionId + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a$b;", "Lcom/heytap/sports/cast/manager/n$a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a$c;", "Lcom/heytap/sports/cast/manager/n$a;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {

            @NotNull
            public static final c a = new c();

            public c() {
                super(null);
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a$d;", "Lcom/heytap/sports/cast/manager/n$a;", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.cast.manager.n$a$d, reason: from toString */
        public static final /* data */ class ResumeSameSession extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final long sessionId;

            public ResumeSameSession(long j) {
                super(null);
                this.sessionId = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getSessionId() {
                return this.sessionId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ResumeSameSession) && this.sessionId == ((ResumeSameSession) other).sessionId;
            }

            public int hashCode() {
                return Long.hashCode(this.sessionId);
            }

            @NotNull
            public String toString() {
                return "ResumeSameSession(sessionId=" + this.sessionId + ")";
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/n$a$e;", "Lcom/heytap/sports/cast/manager/n$a;", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.cast.manager.n$a$e, reason: from toString */
        public static final /* data */ class SuppressNewOnly extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final long sessionId;

            public SuppressNewOnly(long j) {
                super(null);
                this.sessionId = j;
            }

            /* renamed from: a, reason: from getter */
            public final long getSessionId() {
                return this.sessionId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SuppressNewOnly) && this.sessionId == ((SuppressNewOnly) other).sessionId;
            }

            public int hashCode() {
                return Long.hashCode(this.sessionId);
            }

            @NotNull
            public String toString() {
                return "SuppressNewOnly(sessionId=" + this.sessionId + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @NotNull
    public final a a(long activeSessionId, long snapshotSessionId, long persistedActiveSessionId) {
        if (activeSessionId <= 0) {
            activeSessionId = persistedActiveSessionId;
        }
        boolean z = activeSessionId > 0;
        boolean z2 = snapshotSessionId > 0;
        return (z || z2) ? (z || !z2) ? (z && z2 && snapshotSessionId == activeSessionId) ? new a.ResumeSameSession(snapshotSessionId) : (!z || z2) ? new a.FinalizeStaleAndSuppressNew(snapshotSessionId) : a.b.a : new a.SuppressNewOnly(snapshotSessionId) : a.c.a;
    }

    public final boolean b(long activeSessionId, long persistedActiveSessionId, long castOffSessionId) {
        return activeSessionId <= 0 && persistedActiveSessionId > 0 && castOffSessionId == persistedActiveSessionId;
    }

    public final boolean c(long activeSessionId, long persistedActiveSessionId, boolean phoneSportInProgress) {
        return phoneSportInProgress && activeSessionId <= 0 && persistedActiveSessionId > 0;
    }

    public final boolean d(long activeSessionId, long incomingSessionId, long persistedActiveSessionId) {
        return activeSessionId <= 0 && persistedActiveSessionId > 0 && incomingSessionId > 0 && incomingSessionId != persistedActiveSessionId;
    }
}
