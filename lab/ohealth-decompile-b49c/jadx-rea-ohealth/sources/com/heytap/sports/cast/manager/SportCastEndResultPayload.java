package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.EndDetailReason;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/manager/l;", "", "", "success", "", "reasonCode", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "reason", "<init>", "(ZLjava/lang/Integer;Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "c", "()Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "()Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.manager.l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastEndResultPayload {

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

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/manager/l$a;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/protocol/d;", "result", "Lcom/heytap/sports/cast/manager/l;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/watch/protocol/d;)Lcom/heytap/sports/cast/manager/l;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportCastEndResultPayload a(@NotNull V1CommandResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new SportCastEndResultPayload(result.e() && result.getEndRejection() == null, result.getDetailReasonCode(), result.getDetailReason());
        }

        public Companion() {
        }
    }

    public SportCastEndResultPayload(boolean z, @Nullable Integer num, @NotNull EndDetailReason reason) {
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
        if (!(other instanceof SportCastEndResultPayload)) {
            return false;
        }
        SportCastEndResultPayload sportCastEndResultPayload = (SportCastEndResultPayload) other;
        return this.success == sportCastEndResultPayload.success && Intrinsics.areEqual(this.reasonCode, sportCastEndResultPayload.reasonCode) && this.reason == sportCastEndResultPayload.reason;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        Integer num = this.reasonCode;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastEndResultPayload(success=" + this.success + ", reasonCode=" + this.reasonCode + ", reason=" + this.reason + ")";
    }
}
