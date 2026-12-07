package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/realtime/c;", "", CmcdData.STREAMING_FORMAT_HLS, "b", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "g", "c", "d", "Lcom/heytap/sports/cast/realtime/c$a;", "Lcom/heytap/sports/cast/realtime/c$b;", "Lcom/heytap/sports/cast/realtime/c$c;", "Lcom/heytap/sports/cast/realtime/c$d;", "Lcom/heytap/sports/cast/realtime/c$e;", "Lcom/heytap/sports/cast/realtime/c$f;", "Lcom/heytap/sports/cast/realtime/c$g;", "Lcom/heytap/sports/cast/realtime/c$h;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface c {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$a;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements c {

        @NotNull
        public static final a a = new a();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$b;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements c {

        @NotNull
        public static final b a = new b();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$c;", "Lcom/heytap/sports/cast/realtime/c;", "", "recordId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.c$c, reason: collision with other inner class name and from toString */
    public static final /* data */ class NavigateToRecordDetails implements c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String recordId;

        public NavigateToRecordDetails(@NotNull String recordId) {
            Intrinsics.checkNotNullParameter(recordId, "recordId");
            this.recordId = recordId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getRecordId() {
            return this.recordId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToRecordDetails) && Intrinsics.areEqual(this.recordId, ((NavigateToRecordDetails) other).recordId);
        }

        public int hashCode() {
            return this.recordId.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToRecordDetails(recordId=" + this.recordId + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$d;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements c {

        @NotNull
        public static final d a = new d();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$e;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements c {

        @NotNull
        public static final e a = new e();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$f;", "Lcom/heytap/sports/cast/realtime/c;", "", "delayMs", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.c$f, reason: from toString */
    public static final /* data */ class ScheduleTimeout implements c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long delayMs;

        public ScheduleTimeout(long j) {
            this.delayMs = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScheduleTimeout) && this.delayMs == ((ScheduleTimeout) other).delayMs;
        }

        public int hashCode() {
            return Long.hashCode(this.delayMs);
        }

        @NotNull
        public String toString() {
            return "ScheduleTimeout(delayMs=" + this.delayMs + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$g;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements c {

        @NotNull
        public static final g a = new g();
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/cast/realtime/c$h;", "Lcom/heytap/sports/cast/realtime/c;", "<init>", "()V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements c {

        @NotNull
        public static final h a = new h();
    }
}
