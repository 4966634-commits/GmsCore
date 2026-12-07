package com.heytap.sports.cast.watch.protocol;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.AssembledSportRecord;
import com.oplus.aiunit.vision.CastTrackBatch;
import com.oplus.aiunit.vision.SportSessionEnvelope;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.WatchSportStatusNotify;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "k", "j", "e", CmcdData.STREAMING_FORMAT_HLS, "g", "c", "d", "f", "Lcom/heytap/sports/cast/watch/protocol/b$a;", "Lcom/heytap/sports/cast/watch/protocol/b$b;", "Lcom/heytap/sports/cast/watch/protocol/b$c;", "Lcom/heytap/sports/cast/watch/protocol/b$d;", "Lcom/heytap/sports/cast/watch/protocol/b$e;", "Lcom/heytap/sports/cast/watch/protocol/b$f;", "Lcom/heytap/sports/cast/watch/protocol/b$g;", "Lcom/heytap/sports/cast/watch/protocol/b$h;", "Lcom/heytap/sports/cast/watch/protocol/b$i;", "Lcom/heytap/sports/cast/watch/protocol/b$j;", "Lcom/heytap/sports/cast/watch/protocol/b$k;", "Lcom/heytap/sports/cast/watch/protocol/b$l;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface b {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$a;", "Lcom/heytap/sports/cast/watch/protocol/b;", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$a, reason: from toString */
    public static final /* data */ class DataRegistrationSent implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long sessionId;

        public DataRegistrationSent(long j) {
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
            return (other instanceof DataRegistrationSent) && this.sessionId == ((DataRegistrationSent) other).sessionId;
        }

        public int hashCode() {
            return Long.hashCode(this.sessionId);
        }

        @NotNull
        public String toString() {
            return "DataRegistrationSent(sessionId=" + this.sessionId + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$b;", "Lcom/heytap/sports/cast/watch/protocol/b;", "", "sessionId", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSyncStatus;", "status", "correctSeq", "", "ackSent", "<init>", "(JLcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSyncStatus;JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSyncStatus;", "c", "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSyncStatus;", "getCorrectSeq", "d", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$b, reason: collision with other inner class name and from toString */
    public static final /* data */ class DataSyncStatus implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long sessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ScreenMirrorSportProto.ScreenMirrorSyncStatus status;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long correctSeq;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean ackSent;

        public DataSyncStatus(long j, @NotNull ScreenMirrorSportProto.ScreenMirrorSyncStatus status, long j2, boolean z) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.sessionId = j;
            this.status = status;
            this.correctSeq = j2;
            this.ackSent = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getAckSent() {
            return this.ackSent;
        }

        /* renamed from: b, reason: from getter */
        public final long getSessionId() {
            return this.sessionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ScreenMirrorSportProto.ScreenMirrorSyncStatus getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataSyncStatus)) {
                return false;
            }
            DataSyncStatus dataSyncStatus = (DataSyncStatus) other;
            return this.sessionId == dataSyncStatus.sessionId && this.status == dataSyncStatus.status && this.correctSeq == dataSyncStatus.correctSeq && this.ackSent == dataSyncStatus.ackSent;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.sessionId) * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.correctSeq)) * 31) + Boolean.hashCode(this.ackSent);
        }

        @NotNull
        public String toString() {
            return "DataSyncStatus(sessionId=" + this.sessionId + ", status=" + this.status + ", correctSeq=" + this.correctSeq + ", ackSent=" + this.ackSent + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$c;", "Lcom/heytap/sports/cast/watch/protocol/b;", "", "connected", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$c, reason: from toString */
    public static final /* data */ class DeviceConnectionChanged implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean connected;

        public DeviceConnectionChanged(boolean z) {
            this.connected = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getConnected() {
            return this.connected;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceConnectionChanged) && this.connected == ((DeviceConnectionChanged) other).connected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.connected);
        }

        @NotNull
        public String toString() {
            return "DeviceConnectionChanged(connected=" + this.connected + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$d;", "Lcom/heytap/sports/cast/watch/protocol/b;", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$d, reason: from toString */
    public static final /* data */ class ExternalTerminalSignal implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long sessionId;

        public ExternalTerminalSignal(long j) {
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
            return (other instanceof ExternalTerminalSignal) && this.sessionId == ((ExternalTerminalSignal) other).sessionId;
        }

        public int hashCode() {
            return Long.hashCode(this.sessionId);
        }

        @NotNull
        public String toString() {
            return "ExternalTerminalSignal(sessionId=" + this.sessionId + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$e;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "<init>", "(Lcom/oplus/aiunit/vision/wok;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$e, reason: from toString */
    public static final /* data */ class NoRecordCompleted implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionStartSnapshot snapshot;

        public NoRecordCompleted(@NotNull SportSessionStartSnapshot snapshot) {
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
            return (other instanceof NoRecordCompleted) && Intrinsics.areEqual(this.snapshot, ((NoRecordCompleted) other).snapshot);
        }

        public int hashCode() {
            return this.snapshot.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoRecordCompleted(snapshot=" + this.snapshot + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$f;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "<init>", "(Lcom/oplus/aiunit/vision/wok;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$f, reason: from toString */
    public static final /* data */ class ReconnectSessionSnapshot implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final SportSessionStartSnapshot snapshot;

        public ReconnectSessionSnapshot(@Nullable SportSessionStartSnapshot sportSessionStartSnapshot) {
            this.snapshot = sportSessionStartSnapshot;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final SportSessionStartSnapshot getSnapshot() {
            return this.snapshot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReconnectSessionSnapshot) && Intrinsics.areEqual(this.snapshot, ((ReconnectSessionSnapshot) other).snapshot);
        }

        public int hashCode() {
            SportSessionStartSnapshot sportSessionStartSnapshot = this.snapshot;
            if (sportSessionStartSnapshot == null) {
                return 0;
            }
            return sportSessionStartSnapshot.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReconnectSessionSnapshot(snapshot=" + this.snapshot + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$g;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, "<init>", "(Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", "()Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$g, reason: from toString */
    public static final /* data */ class RecordFileFailed implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final StatsRecordAssembleError error;

        public RecordFileFailed(@Nullable StatsRecordAssembleError statsRecordAssembleError) {
            this.error = statsRecordAssembleError;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final StatsRecordAssembleError getError() {
            return this.error;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecordFileFailed) && this.error == ((RecordFileFailed) other).error;
        }

        public int hashCode() {
            StatsRecordAssembleError statsRecordAssembleError = this.error;
            if (statsRecordAssembleError == null) {
                return 0;
            }
            return statsRecordAssembleError.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecordFileFailed(error=" + this.error + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$h;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/wn0;", "record", "", "deviceMac", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "<init>", "(Lcom/oplus/aiunit/vision/wn0;Ljava/lang/String;Lcom/oplus/aiunit/vision/wok;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wn0;", "b", "()Lcom/oplus/aiunit/vision/wn0;", "Ljava/lang/String;", "c", "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$h, reason: from toString */
    public static final /* data */ class RecordFileReady implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AssembledSportRecord record;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String deviceMac;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionStartSnapshot snapshot;

        public RecordFileReady(@NotNull AssembledSportRecord record, @NotNull String deviceMac, @NotNull SportSessionStartSnapshot snapshot) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.record = record;
            this.deviceMac = deviceMac;
            this.snapshot = snapshot;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDeviceMac() {
            return this.deviceMac;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AssembledSportRecord getRecord() {
            return this.record;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SportSessionStartSnapshot getSnapshot() {
            return this.snapshot;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordFileReady)) {
                return false;
            }
            RecordFileReady recordFileReady = (RecordFileReady) other;
            return Intrinsics.areEqual(this.record, recordFileReady.record) && Intrinsics.areEqual(this.deviceMac, recordFileReady.deviceMac) && Intrinsics.areEqual(this.snapshot, recordFileReady.snapshot);
        }

        public int hashCode() {
            return (((this.record.hashCode() * 31) + this.deviceMac.hashCode()) * 31) + this.snapshot.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecordFileReady(record=" + this.record + ", deviceMac=" + this.deviceMac + ", snapshot=" + this.snapshot + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$i;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/vok;", "", "", "envelope", "<init>", "(Lcom/oplus/aiunit/vision/vok;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vok;", "()Lcom/oplus/aiunit/vision/vok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$i, reason: from toString */
    public static final /* data */ class SampleData implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionEnvelope<Map<Integer, Integer>> envelope;

        public SampleData(@NotNull SportSessionEnvelope<Map<Integer, Integer>> envelope) {
            Intrinsics.checkNotNullParameter(envelope, "envelope");
            this.envelope = envelope;
        }

        @NotNull
        public final SportSessionEnvelope<Map<Integer, Integer>> a() {
            return this.envelope;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SampleData) && Intrinsics.areEqual(this.envelope, ((SampleData) other).envelope);
        }

        public int hashCode() {
            return this.envelope.hashCode();
        }

        @NotNull
        public String toString() {
            return "SampleData(envelope=" + this.envelope + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$j;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "<init>", "(Lcom/oplus/aiunit/vision/wok;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wok;", "()Lcom/oplus/aiunit/vision/wok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$j, reason: from toString */
    public static final /* data */ class SportEndReport implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionStartSnapshot snapshot;

        public SportEndReport(@NotNull SportSessionStartSnapshot snapshot) {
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
            return (other instanceof SportEndReport) && Intrinsics.areEqual(this.snapshot, ((SportEndReport) other).snapshot);
        }

        public int hashCode() {
            return this.snapshot.hashCode();
        }

        @NotNull
        public String toString() {
            return "SportEndReport(snapshot=" + this.snapshot + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$k;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/r3p;", "notify", "<init>", "(Lcom/oplus/aiunit/vision/r3p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/r3p;", "()Lcom/oplus/aiunit/vision/r3p;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$k, reason: from toString */
    public static final /* data */ class StatusNotify implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final WatchSportStatusNotify notify;

        public StatusNotify(@NotNull WatchSportStatusNotify notify) {
            Intrinsics.checkNotNullParameter(notify, "notify");
            this.notify = notify;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final WatchSportStatusNotify getNotify() {
            return this.notify;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StatusNotify) && Intrinsics.areEqual(this.notify, ((StatusNotify) other).notify);
        }

        public int hashCode() {
            return this.notify.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatusNotify(notify=" + this.notify + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/b$l;", "Lcom/heytap/sports/cast/watch/protocol/b;", "Lcom/oplus/aiunit/vision/vok;", "Lcom/oplus/aiunit/vision/f13;", "envelope", "<init>", "(Lcom/oplus/aiunit/vision/vok;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/vok;", "()Lcom/oplus/aiunit/vision/vok;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.b$l, reason: from toString */
    public static final /* data */ class TrackBatch implements b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportSessionEnvelope<CastTrackBatch> envelope;

        public TrackBatch(@NotNull SportSessionEnvelope<CastTrackBatch> envelope) {
            Intrinsics.checkNotNullParameter(envelope, "envelope");
            this.envelope = envelope;
        }

        @NotNull
        public final SportSessionEnvelope<CastTrackBatch> a() {
            return this.envelope;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackBatch) && Intrinsics.areEqual(this.envelope, ((TrackBatch) other).envelope);
        }

        public int hashCode() {
            return this.envelope.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackBatch(envelope=" + this.envelope + ")";
        }
    }
}
