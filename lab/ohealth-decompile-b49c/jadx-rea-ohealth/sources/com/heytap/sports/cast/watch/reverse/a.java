package com.heytap.sports.cast.watch.reverse;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.CastFailureReason;
import com.oplus.aiunit.vision.ReverseStartRequest;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/a;", "", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/reverse/a$a;", "Lcom/heytap/sports/cast/watch/reverse/a$b;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface a {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/a$a;", "Lcom/heytap/sports/cast/watch/reverse/a;", "Lcom/oplus/aiunit/vision/y3h;", "request", "Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "reason", "<init>", "(Lcom/oplus/aiunit/vision/y3h;Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/y3h;", "b", "()Lcom/oplus/aiunit/vision/y3h;", "Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "()Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.reverse.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class Failed implements a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ReverseStartRequest request;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastFailureReason reason;

        public Failed(@NotNull ReverseStartRequest request, @NotNull CastFailureReason reason) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.request = request;
            this.reason = reason;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CastFailureReason getReason() {
            return this.reason;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ReverseStartRequest getRequest() {
            return this.request;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.request, failed.request) && this.reason == failed.reason;
        }

        public int hashCode() {
            return (this.request.hashCode() * 31) + this.reason.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(request=" + this.request + ", reason=" + this.reason + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/a$b;", "Lcom/heytap/sports/cast/watch/reverse/a;", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "<init>", "(Lcom/oplus/aiunit/vision/wok;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.reverse.a$b, reason: from toString */
    public static final /* data */ class Started implements a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionStartSnapshot snapshot;

        public Started(@NotNull SportSessionStartSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.snapshot = snapshot;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SportSessionStartSnapshot getSnapshot() {
            return this.snapshot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Started) && Intrinsics.areEqual(this.snapshot, ((Started) other).snapshot);
        }

        public int hashCode() {
            return this.snapshot.hashCode();
        }

        @NotNull
        public String toString() {
            return "Started(snapshot=" + this.snapshot + ")";
        }
    }
}
