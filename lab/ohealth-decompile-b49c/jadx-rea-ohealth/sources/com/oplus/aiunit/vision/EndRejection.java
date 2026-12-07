package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.EndDetailReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJF\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/nx6;", "", "", "reasonCode", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "reason", "", "endTintMessage", "Lcom/oplus/aiunit/vision/lx6;", "currentData", "minSaveData", "<init>", "(ILcom/heytap/sports/cast/watch/protocol/EndDetailReason;Ljava/lang/String;Lcom/oplus/aiunit/vision/lx6;Lcom/oplus/aiunit/vision/lx6;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/sports/cast/watch/protocol/EndDetailReason;Ljava/lang/String;Lcom/oplus/aiunit/vision/lx6;Lcom/oplus/aiunit/vision/lx6;)Lcom/oplus/aiunit/vision/nx6;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "b", "Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "getReason", "()Lcom/heytap/sports/cast/watch/protocol/EndDetailReason;", "c", "Ljava/lang/String;", "d", "Lcom/oplus/aiunit/vision/lx6;", "()Lcom/oplus/aiunit/vision/lx6;", "e", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nx6, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EndRejection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int reasonCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EndDetailReason reason;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endTintMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final EndConditionData currentData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final EndConditionData minSaveData;

    public EndRejection(int i, @NotNull EndDetailReason reason, @NotNull String endTintMessage, @Nullable EndConditionData endConditionData, @Nullable EndConditionData endConditionData2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(endTintMessage, "endTintMessage");
        this.reasonCode = i;
        this.reason = reason;
        this.endTintMessage = endTintMessage;
        this.currentData = endConditionData;
        this.minSaveData = endConditionData2;
    }

    public static /* synthetic */ EndRejection b(EndRejection endRejection, int i, EndDetailReason endDetailReason, String str, EndConditionData endConditionData, EndConditionData endConditionData2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = endRejection.reasonCode;
        }
        if ((i2 & 2) != 0) {
            endDetailReason = endRejection.reason;
        }
        if ((i2 & 4) != 0) {
            str = endRejection.endTintMessage;
        }
        if ((i2 & 8) != 0) {
            endConditionData = endRejection.currentData;
        }
        if ((i2 & 16) != 0) {
            endConditionData2 = endRejection.minSaveData;
        }
        EndConditionData endConditionData3 = endConditionData2;
        String str2 = str;
        return endRejection.a(i, endDetailReason, str2, endConditionData, endConditionData3);
    }

    @NotNull
    public final EndRejection a(int reasonCode, @NotNull EndDetailReason reason, @NotNull String endTintMessage, @Nullable EndConditionData currentData, @Nullable EndConditionData minSaveData) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(endTintMessage, "endTintMessage");
        return new EndRejection(reasonCode, reason, endTintMessage, currentData, minSaveData);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final EndConditionData getCurrentData() {
        return this.currentData;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEndTintMessage() {
        return this.endTintMessage;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final EndConditionData getMinSaveData() {
        return this.minSaveData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndRejection)) {
            return false;
        }
        EndRejection endRejection = (EndRejection) other;
        return this.reasonCode == endRejection.reasonCode && this.reason == endRejection.reason && Intrinsics.areEqual(this.endTintMessage, endRejection.endTintMessage) && Intrinsics.areEqual(this.currentData, endRejection.currentData) && Intrinsics.areEqual(this.minSaveData, endRejection.minSaveData);
    }

    /* renamed from: f, reason: from getter */
    public final int getReasonCode() {
        return this.reasonCode;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.reasonCode) * 31) + this.reason.hashCode()) * 31) + this.endTintMessage.hashCode()) * 31;
        EndConditionData endConditionData = this.currentData;
        int iHashCode2 = (iHashCode + (endConditionData == null ? 0 : endConditionData.hashCode())) * 31;
        EndConditionData endConditionData2 = this.minSaveData;
        return iHashCode2 + (endConditionData2 != null ? endConditionData2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EndRejection(reasonCode=" + this.reasonCode + ", reason=" + this.reason + ", endTintMessage=" + this.endTintMessage + ", currentData=" + this.currentData + ", minSaveData=" + this.minSaveData + ")";
    }
}
