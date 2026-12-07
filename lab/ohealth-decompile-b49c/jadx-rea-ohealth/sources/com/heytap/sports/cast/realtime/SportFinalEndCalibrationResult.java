package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.EndDetailReason;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/realtime/e;", "", "", "success", "", "reasonCode", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "reason", "<init>", "(ZLjava/lang/Integer;Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "()Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.realtime.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportFinalEndCalibrationResult {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean success;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer reasonCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EndDetailReason reason;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/realtime/e$a;", "", "<init>", "()V", "", "success", "", "reasonCode", "Lcom/heytap/sports/cast/realtime/e;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLjava/lang/Integer;)Lcom/heytap/sports/cast/realtime/e;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportFinalEndCalibrationResult a(boolean success, @Nullable Integer reasonCode) {
            return new SportFinalEndCalibrationResult(success, reasonCode, EndDetailReason.INSTANCE.a(reasonCode));
        }

        public Companion() {
        }
    }

    public SportFinalEndCalibrationResult(boolean z, @Nullable Integer num, @NotNull EndDetailReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.success = z;
        this.reasonCode = num;
        this.reason = reason;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EndDetailReason getReason() {
        return this.reason;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getReasonCode() {
        return this.reasonCode;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportFinalEndCalibrationResult)) {
            return false;
        }
        SportFinalEndCalibrationResult sportFinalEndCalibrationResult = (SportFinalEndCalibrationResult) other;
        return this.success == sportFinalEndCalibrationResult.success && Intrinsics.areEqual(this.reasonCode, sportFinalEndCalibrationResult.reasonCode) && this.reason == sportFinalEndCalibrationResult.reason;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        Integer num = this.reasonCode;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportFinalEndCalibrationResult(success=" + this.success + ", reasonCode=" + this.reasonCode + ", reason=" + this.reason + ")";
    }
}
