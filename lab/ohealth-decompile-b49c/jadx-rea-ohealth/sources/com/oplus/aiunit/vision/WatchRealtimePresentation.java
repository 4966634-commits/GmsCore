package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b*\u0010'R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b \u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b\u001d\u0010\u0016¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/s1p;", "", "", "sportTitle", "", "sportIconResourceId", "", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "metricLabels", "primaryMetricLabels", "metricValues", "Lcom/oplus/aiunit/vision/q1p;", "metricDecorations", "primaryMetricDecorations", "goalLabel", "goalFormattedTarget", "goalColorArgb", "warningText", "disconnectionText", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "k", "b", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "c", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.s1p, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class WatchRealtimePresentation {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportIconResourceId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, String> metricLabels;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, String> primaryMetricLabels;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, String> metricValues;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> metricDecorations;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> primaryMetricDecorations;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String goalLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String goalFormattedTarget;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer goalColorArgb;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String warningText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String disconnectionText;

    public WatchRealtimePresentation(@NotNull String sportTitle, @Nullable Integer num, @NotNull Map<SportRealtimeMetric, String> metricLabels, @NotNull Map<SportRealtimeMetric, String> primaryMetricLabels, @NotNull Map<SportRealtimeMetric, String> metricValues, @NotNull Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> metricDecorations, @NotNull Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> primaryMetricDecorations, @Nullable String str, @NotNull String goalFormattedTarget, @Nullable Integer num2, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(sportTitle, "sportTitle");
        Intrinsics.checkNotNullParameter(metricLabels, "metricLabels");
        Intrinsics.checkNotNullParameter(primaryMetricLabels, "primaryMetricLabels");
        Intrinsics.checkNotNullParameter(metricValues, "metricValues");
        Intrinsics.checkNotNullParameter(metricDecorations, "metricDecorations");
        Intrinsics.checkNotNullParameter(primaryMetricDecorations, "primaryMetricDecorations");
        Intrinsics.checkNotNullParameter(goalFormattedTarget, "goalFormattedTarget");
        this.sportTitle = sportTitle;
        this.sportIconResourceId = num;
        this.metricLabels = metricLabels;
        this.primaryMetricLabels = primaryMetricLabels;
        this.metricValues = metricValues;
        this.metricDecorations = metricDecorations;
        this.primaryMetricDecorations = primaryMetricDecorations;
        this.goalLabel = str;
        this.goalFormattedTarget = goalFormattedTarget;
        this.goalColorArgb = num2;
        this.warningText = str2;
        this.disconnectionText = str3;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getDisconnectionText() {
        return this.disconnectionText;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getGoalColorArgb() {
        return this.goalColorArgb;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getGoalFormattedTarget() {
        return this.goalFormattedTarget;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getGoalLabel() {
        return this.goalLabel;
    }

    @NotNull
    public final Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> e() {
        return this.metricDecorations;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchRealtimePresentation)) {
            return false;
        }
        WatchRealtimePresentation watchRealtimePresentation = (WatchRealtimePresentation) other;
        return Intrinsics.areEqual(this.sportTitle, watchRealtimePresentation.sportTitle) && Intrinsics.areEqual(this.sportIconResourceId, watchRealtimePresentation.sportIconResourceId) && Intrinsics.areEqual(this.metricLabels, watchRealtimePresentation.metricLabels) && Intrinsics.areEqual(this.primaryMetricLabels, watchRealtimePresentation.primaryMetricLabels) && Intrinsics.areEqual(this.metricValues, watchRealtimePresentation.metricValues) && Intrinsics.areEqual(this.metricDecorations, watchRealtimePresentation.metricDecorations) && Intrinsics.areEqual(this.primaryMetricDecorations, watchRealtimePresentation.primaryMetricDecorations) && Intrinsics.areEqual(this.goalLabel, watchRealtimePresentation.goalLabel) && Intrinsics.areEqual(this.goalFormattedTarget, watchRealtimePresentation.goalFormattedTarget) && Intrinsics.areEqual(this.goalColorArgb, watchRealtimePresentation.goalColorArgb) && Intrinsics.areEqual(this.warningText, watchRealtimePresentation.warningText) && Intrinsics.areEqual(this.disconnectionText, watchRealtimePresentation.disconnectionText);
    }

    @NotNull
    public final Map<SportRealtimeMetric, String> f() {
        return this.metricLabels;
    }

    @NotNull
    public final Map<SportRealtimeMetric, String> g() {
        return this.metricValues;
    }

    @NotNull
    public final Map<SportRealtimeMetric, WatchRealtimeMetricDecoration> h() {
        return this.primaryMetricDecorations;
    }

    public int hashCode() {
        int iHashCode = this.sportTitle.hashCode() * 31;
        Integer num = this.sportIconResourceId;
        int iHashCode2 = (((((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.metricLabels.hashCode()) * 31) + this.primaryMetricLabels.hashCode()) * 31) + this.metricValues.hashCode()) * 31) + this.metricDecorations.hashCode()) * 31) + this.primaryMetricDecorations.hashCode()) * 31;
        String str = this.goalLabel;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.goalFormattedTarget.hashCode()) * 31;
        Integer num2 = this.goalColorArgb;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.warningText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disconnectionText;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final Map<SportRealtimeMetric, String> i() {
        return this.primaryMetricLabels;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Integer getSportIconResourceId() {
        return this.sportIconResourceId;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSportTitle() {
        return this.sportTitle;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final String getWarningText() {
        return this.warningText;
    }

    @NotNull
    public String toString() {
        return "WatchRealtimePresentation(sportTitle=" + this.sportTitle + ", sportIconResourceId=" + this.sportIconResourceId + ", metricLabels=" + this.metricLabels + ", primaryMetricLabels=" + this.primaryMetricLabels + ", metricValues=" + this.metricValues + ", metricDecorations=" + this.metricDecorations + ", primaryMetricDecorations=" + this.primaryMetricDecorations + ", goalLabel=" + this.goalLabel + ", goalFormattedTarget=" + this.goalFormattedTarget + ", goalColorArgb=" + this.goalColorArgb + ", warningText=" + this.warningText + ", disconnectionText=" + this.disconnectionText + ")";
    }

    public /* synthetic */ WatchRealtimePresentation(String str, Integer num, Map map, Map map2, Map map3, Map map4, Map map5, String str2, String str3, Integer num2, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, map, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? MapsKt.emptyMap() : map3, (i & 32) != 0 ? MapsKt.emptyMap() : map4, (i & 64) != 0 ? MapsKt.emptyMap() : map5, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? "--" : str3, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5);
    }
}
