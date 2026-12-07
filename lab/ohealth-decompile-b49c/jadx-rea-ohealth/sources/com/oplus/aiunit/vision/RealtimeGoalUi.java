package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/nof;", "", "", "progress", "", "formattedCurrent", "formattedTarget", DBIndicatorStat.UNIT, "metricKey", "label", "", "colorArgb", "<init>", "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "d", "()F", "b", "Ljava/lang/String;", "getFormattedCurrent", "c", "getFormattedTarget", "getUnit", "e", "f", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeContracts.kt\ncom/heytap/sports/realtimeui/RealtimeGoalUi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.nof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeGoalUi {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float progress;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedCurrent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedTarget;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String unit;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String metricKey;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer colorArgb;

    public RealtimeGoalUi(float f, @NotNull String formattedCurrent, @NotNull String formattedTarget, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(formattedCurrent, "formattedCurrent");
        Intrinsics.checkNotNullParameter(formattedTarget, "formattedTarget");
        this.progress = f;
        this.formattedCurrent = formattedCurrent;
        this.formattedTarget = formattedTarget;
        this.unit = str;
        this.metricKey = str2;
        this.label = str3;
        this.colorArgb = num;
        if (Math.abs(f) > Float.MAX_VALUE || 0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException("progress must be finite and between 0 and 1");
        }
        if (StringsKt.isBlank(formattedCurrent)) {
            throw new IllegalArgumentException("formattedCurrent must not be blank");
        }
        if (StringsKt.isBlank(formattedTarget)) {
            throw new IllegalArgumentException("formattedTarget must not be blank");
        }
        if (str != null && StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("unit must be null or non-blank");
        }
        if (str2 != null && StringsKt.isBlank(str2)) {
            throw new IllegalArgumentException("metricKey must be null or non-blank");
        }
        if (str3 != null && StringsKt.isBlank(str3)) {
            throw new IllegalArgumentException("label must be null or non-blank");
        }
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getColorArgb() {
        return this.colorArgb;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getMetricKey() {
        return this.metricKey;
    }

    /* renamed from: d, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeGoalUi)) {
            return false;
        }
        RealtimeGoalUi realtimeGoalUi = (RealtimeGoalUi) other;
        return Float.compare(this.progress, realtimeGoalUi.progress) == 0 && Intrinsics.areEqual(this.formattedCurrent, realtimeGoalUi.formattedCurrent) && Intrinsics.areEqual(this.formattedTarget, realtimeGoalUi.formattedTarget) && Intrinsics.areEqual(this.unit, realtimeGoalUi.unit) && Intrinsics.areEqual(this.metricKey, realtimeGoalUi.metricKey) && Intrinsics.areEqual(this.label, realtimeGoalUi.label) && Intrinsics.areEqual(this.colorArgb, realtimeGoalUi.colorArgb);
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.progress) * 31) + this.formattedCurrent.hashCode()) * 31) + this.formattedTarget.hashCode()) * 31;
        String str = this.unit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.metricKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.colorArgb;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RealtimeGoalUi(progress=" + this.progress + ", formattedCurrent=" + this.formattedCurrent + ", formattedTarget=" + this.formattedTarget + ", unit=" + this.unit + ", metricKey=" + this.metricKey + ", label=" + this.label + ", colorArgb=" + this.colorArgb + ")";
    }

    public /* synthetic */ RealtimeGoalUi(float f, String str, String str2, String str3, String str4, String str5, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, str, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num);
    }
}
