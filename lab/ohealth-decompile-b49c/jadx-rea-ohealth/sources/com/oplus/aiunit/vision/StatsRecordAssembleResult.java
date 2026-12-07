package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.sports.cast.watch.protocol.StatsRecordAssembleError;
import com.heytap.sports.cast.watch.protocol.StatsRecordCompletion;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b#\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0001\u001dBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u00101\u001a\u0004\b%\u00102R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b3\u00100R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b4\u0010.\u001a\u0004\b4\u00100R\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b-\u00100R\u0011\u00106\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001d\u00100¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/y6l;", "", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;", "resultCode", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;", "state", "", "correctIndex", "Lcom/oplus/aiunit/vision/wn0;", "completedRecord", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, "", "completed", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;", "completion", "retryable", "terminal", "newlyAccepted", "<init>", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;ILcom/oplus/aiunit/vision/wn0;Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;ZLcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;ZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;", "g", "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;", "b", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;", "c", "I", "d", "Lcom/oplus/aiunit/vision/wn0;", "()Lcom/oplus/aiunit/vision/wn0;", "e", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", "()Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", "f", "Z", "getCompleted", "()Z", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;", "()Lcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;", "getRetryable", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "accepted", "k", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.y6l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class StatsRecordAssembleResult {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorResultCode resultCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ScreenMirrorSportProto.ScreenMirrorReceiveState state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int correctIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final AssembledSportRecord completedRecord;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final StatsRecordAssembleError error;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean completed;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final StatsRecordCompletion completion;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean retryable;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean terminal;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean newlyAccepted;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/y6l$a;", "", "<init>", "()V", "", "correctIndex", "Lcom/oplus/aiunit/vision/wn0;", "completedRecord", "", "completed", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;", "completion", "newlyAccepted", "Lcom/oplus/aiunit/vision/y6l;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/oplus/aiunit/vision/wn0;ZLcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;Z)Lcom/oplus/aiunit/vision/y6l;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;", "resultCode", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;", "state", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, "c", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorResultCode;Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorReceiveState;ILcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;)Lcom/oplus/aiunit/vision/y6l;", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.y6l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StatsRecordAssembleResult b(Companion companion, int i, AssembledSportRecord assembledSportRecord, boolean z, StatsRecordCompletion statsRecordCompletion, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                assembledSportRecord = null;
            }
            AssembledSportRecord assembledSportRecord2 = assembledSportRecord;
            if ((i2 & 4) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i2 & 8) != 0) {
                statsRecordCompletion = StatsRecordCompletion.NONE;
            }
            StatsRecordCompletion statsRecordCompletion2 = statsRecordCompletion;
            if ((i2 & 16) != 0) {
                z2 = true;
            }
            return companion.a(i, assembledSportRecord2, z3, statsRecordCompletion2, z2);
        }

        @NotNull
        public final StatsRecordAssembleResult a(int correctIndex, @Nullable AssembledSportRecord completedRecord, boolean completed, @NotNull StatsRecordCompletion completion, boolean newlyAccepted) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new StatsRecordAssembleResult(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SUCCESS, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_SUCCESS, correctIndex, completedRecord, null, completed, completion, false, false, newlyAccepted, 400, null);
        }

        @NotNull
        public final StatsRecordAssembleResult c(@NotNull ScreenMirrorSportProto.ScreenMirrorResultCode resultCode, @NotNull ScreenMirrorSportProto.ScreenMirrorReceiveState state, int correctIndex, @NotNull StatsRecordAssembleError error) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(error, "error");
            return new StatsRecordAssembleResult(resultCode, state, correctIndex, null, error, false, null, true, false, false, 872, null);
        }

        @NotNull
        public final StatsRecordAssembleResult d(@NotNull ScreenMirrorSportProto.ScreenMirrorResultCode resultCode, @NotNull ScreenMirrorSportProto.ScreenMirrorReceiveState state, int correctIndex, @NotNull StatsRecordAssembleError error) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(error, "error");
            return new StatsRecordAssembleResult(resultCode, state, correctIndex, null, error, false, null, false, true, false, 744, null);
        }

        public Companion() {
        }
    }

    public StatsRecordAssembleResult(@NotNull ScreenMirrorSportProto.ScreenMirrorResultCode resultCode, @NotNull ScreenMirrorSportProto.ScreenMirrorReceiveState state, int i, @Nullable AssembledSportRecord assembledSportRecord, @Nullable StatsRecordAssembleError statsRecordAssembleError, boolean z, @NotNull StatsRecordCompletion completion, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(resultCode, "resultCode");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.resultCode = resultCode;
        this.state = state;
        this.correctIndex = i;
        this.completedRecord = assembledSportRecord;
        this.error = statsRecordAssembleError;
        this.completed = z;
        this.completion = completion;
        this.retryable = z2;
        this.terminal = z3;
        this.newlyAccepted = z4;
    }

    public final boolean a() {
        return this.resultCode == ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SUCCESS && this.state == ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_SUCCESS;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final AssembledSportRecord getCompletedRecord() {
        return this.completedRecord;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final StatsRecordCompletion getCompletion() {
        return this.completion;
    }

    /* renamed from: d, reason: from getter */
    public final int getCorrectIndex() {
        return this.correctIndex;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final StatsRecordAssembleError getError() {
        return this.error;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StatsRecordAssembleResult)) {
            return false;
        }
        StatsRecordAssembleResult statsRecordAssembleResult = (StatsRecordAssembleResult) other;
        return this.resultCode == statsRecordAssembleResult.resultCode && this.state == statsRecordAssembleResult.state && this.correctIndex == statsRecordAssembleResult.correctIndex && Intrinsics.areEqual(this.completedRecord, statsRecordAssembleResult.completedRecord) && this.error == statsRecordAssembleResult.error && this.completed == statsRecordAssembleResult.completed && this.completion == statsRecordAssembleResult.completion && this.retryable == statsRecordAssembleResult.retryable && this.terminal == statsRecordAssembleResult.terminal && this.newlyAccepted == statsRecordAssembleResult.newlyAccepted;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getNewlyAccepted() {
        return this.newlyAccepted;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ScreenMirrorSportProto.ScreenMirrorResultCode getResultCode() {
        return this.resultCode;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ScreenMirrorSportProto.ScreenMirrorReceiveState getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((((this.resultCode.hashCode() * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.correctIndex)) * 31;
        AssembledSportRecord assembledSportRecord = this.completedRecord;
        int iHashCode2 = (iHashCode + (assembledSportRecord == null ? 0 : assembledSportRecord.hashCode())) * 31;
        StatsRecordAssembleError statsRecordAssembleError = this.error;
        return ((((((((((iHashCode2 + (statsRecordAssembleError != null ? statsRecordAssembleError.hashCode() : 0)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.completion.hashCode()) * 31) + Boolean.hashCode(this.retryable)) * 31) + Boolean.hashCode(this.terminal)) * 31) + Boolean.hashCode(this.newlyAccepted);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getTerminal() {
        return this.terminal;
    }

    @NotNull
    public String toString() {
        return "StatsRecordAssembleResult(resultCode=" + this.resultCode + ", state=" + this.state + ", correctIndex=" + this.correctIndex + ", completedRecord=" + this.completedRecord + ", error=" + this.error + ", completed=" + this.completed + ", completion=" + this.completion + ", retryable=" + this.retryable + ", terminal=" + this.terminal + ", newlyAccepted=" + this.newlyAccepted + ")";
    }

    public /* synthetic */ StatsRecordAssembleResult(ScreenMirrorSportProto.ScreenMirrorResultCode screenMirrorResultCode, ScreenMirrorSportProto.ScreenMirrorReceiveState screenMirrorReceiveState, int i, AssembledSportRecord assembledSportRecord, StatsRecordAssembleError statsRecordAssembleError, boolean z, StatsRecordCompletion statsRecordCompletion, boolean z2, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenMirrorResultCode, screenMirrorReceiveState, i, (i2 & 8) != 0 ? null : assembledSportRecord, (i2 & 16) != 0 ? null : statsRecordAssembleError, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? StatsRecordCompletion.NONE : statsRecordCompletion, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? false : z4);
    }
}
