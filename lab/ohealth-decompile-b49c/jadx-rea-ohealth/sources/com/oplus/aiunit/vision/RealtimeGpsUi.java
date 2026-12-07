package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.sports.realtimeui.RealtimeGpsLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/oof;", "", "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", DBPhysicalMentalAchievement.LEVEL, "", "formattedLabel", "<init>", "(Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "b", "()Lcom/heytap/sports/realtimeui/RealtimeGpsLevel;", "Ljava/lang/String;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.oof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeGpsUi {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeGpsLevel level;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String formattedLabel;

    public RealtimeGpsUi(@NotNull RealtimeGpsLevel level, @Nullable String str) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        this.formattedLabel = str;
        if (str != null && StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("formattedLabel must be null or non-blank");
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getFormattedLabel() {
        return this.formattedLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RealtimeGpsLevel getLevel() {
        return this.level;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeGpsUi)) {
            return false;
        }
        RealtimeGpsUi realtimeGpsUi = (RealtimeGpsUi) other;
        return this.level == realtimeGpsUi.level && Intrinsics.areEqual(this.formattedLabel, realtimeGpsUi.formattedLabel);
    }

    public int hashCode() {
        int iHashCode = this.level.hashCode() * 31;
        String str = this.formattedLabel;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RealtimeGpsUi(level=" + this.level + ", formattedLabel=" + this.formattedLabel + ")";
    }
}
