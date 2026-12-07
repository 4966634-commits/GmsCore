package com.heytap.sports.cast.realtime;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import com.oplus.aiunit.vision.CastTrackPoint;
import com.oplus.aiunit.vision.SportRealtimeMetricLayout;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b/\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0001%B\u00ad\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010!R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b/\u00106R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b1\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b,\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b7\u0010=R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u00109\u001a\u0004\b>\u0010:R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\b;\u0010CR#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\f\n\u0004\b0\u0010D\u001a\u0004\b8\u0010ER\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b*\u0010F\u001a\u0004\b(\u0010\u001f¨\u0006H"}, d2 = {"Lcom/heytap/sports/cast/realtime/i;", "", "Lcom/oplus/aiunit/vision/o3p;", "displayData", "", "Lcom/oplus/aiunit/vision/h13;", "trackPoints", "", "startCountdownToken", "trackCameraFitToken", "", "initialLocked", "", "fixedLockProgress", "initialControlPanelExpanded", "fixedCountdown", "Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "layoutProfile", "Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", "theme", "metricPolicySportMode", "Lcom/oplus/aiunit/vision/rjk;", "metricLayoutOverride", "", "Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "", "metricLabelOverrides", "distanceLabelOverride", "<init>", "(Lcom/oplus/aiunit/vision/o3p;Ljava/util/List;IIZLjava/lang/Float;ZLjava/lang/Integer;Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/rjk;Ljava/util/Map;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/o3p;", "()Lcom/oplus/aiunit/vision/o3p;", "b", "Ljava/util/List;", "n", "()Ljava/util/List;", "c", "I", "k", "d", CmcdData.OBJECT_TYPE_MANIFEST, "e", "Z", "f", "()Z", "Ljava/lang/Float;", "()Ljava/lang/Float;", "g", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "()Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "j", "Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/sports/cast/realtime/SportCastVisualTheme;", "Lcom/oplus/aiunit/vision/rjk;", "()Lcom/oplus/aiunit/vision/rjk;", "Ljava/util/Map;", "()Ljava/util/Map;", "Ljava/lang/String;", "o", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.realtime.i, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportRealtimeUiState {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final WatchSportDisplayData displayData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CastTrackPoint> trackPoints;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int startCountdownToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int trackCameraFitToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean initialLocked;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float fixedLockProgress;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean initialControlPanelExpanded;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fixedCountdown;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportRealtimeLayoutProfile layoutProfile;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastVisualTheme theme;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer metricPolicySportMode;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final SportRealtimeMetricLayout metricLayoutOverride;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<SportRealtimeMetric, String> metricLabelOverrides;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final String distanceLabelOverride;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/realtime/i$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "displayData", "", "Lcom/oplus/aiunit/vision/h13;", "trackPoints", "", "startCountdownToken", "trackCameraFitToken", "", "initialLocked", "initialControlPanelExpanded", "Lcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;", "layoutProfile", "Lcom/heytap/sports/cast/realtime/i;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;Ljava/util/List;IIZZLcom/heytap/sports/cast/realtime/SportRealtimeLayoutProfile;)Lcom/heytap/sports/cast/realtime/i;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.realtime.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportRealtimeUiState a(@NotNull WatchSportDisplayData displayData, @NotNull List<CastTrackPoint> trackPoints, int startCountdownToken, int trackCameraFitToken, boolean initialLocked, boolean initialControlPanelExpanded, @NotNull SportRealtimeLayoutProfile layoutProfile) {
            Intrinsics.checkNotNullParameter(displayData, "displayData");
            Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
            Intrinsics.checkNotNullParameter(layoutProfile, "layoutProfile");
            return new SportRealtimeUiState(displayData, trackPoints, startCountdownToken, trackCameraFitToken, initialLocked, null, initialControlPanelExpanded, null, layoutProfile, null, null, null, null, null, 16032, null);
        }

        public Companion() {
        }
    }

    public SportRealtimeUiState(@NotNull WatchSportDisplayData displayData, @NotNull List<CastTrackPoint> trackPoints, int i, int i2, boolean z, @Nullable Float f, boolean z2, @Nullable Integer num, @NotNull SportRealtimeLayoutProfile layoutProfile, @NotNull SportCastVisualTheme theme, @Nullable Integer num2, @Nullable SportRealtimeMetricLayout sportRealtimeMetricLayout, @NotNull Map<SportRealtimeMetric, String> metricLabelOverrides, @Nullable String str) {
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        Intrinsics.checkNotNullParameter(layoutProfile, "layoutProfile");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(metricLabelOverrides, "metricLabelOverrides");
        this.displayData = displayData;
        this.trackPoints = trackPoints;
        this.startCountdownToken = i;
        this.trackCameraFitToken = i2;
        this.initialLocked = z;
        this.fixedLockProgress = f;
        this.initialControlPanelExpanded = z2;
        this.fixedCountdown = num;
        this.layoutProfile = layoutProfile;
        this.theme = theme;
        this.metricPolicySportMode = num2;
        this.metricLayoutOverride = sportRealtimeMetricLayout;
        this.metricLabelOverrides = metricLabelOverrides;
        this.distanceLabelOverride = str;
        if (num != null && !new IntRange(1, 3).contains(num.intValue())) {
            throw new IllegalArgumentException("fixedCountdown must be between 1 and 3");
        }
        if (f != null && !RangesKt.rangeTo(0.0f, 1.0f).contains(f)) {
            throw new IllegalArgumentException("fixedLockProgress must be between 0 and 1");
        }
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final WatchSportDisplayData getDisplayData() {
        return this.displayData;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getDistanceLabelOverride() {
        return this.distanceLabelOverride;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Integer getFixedCountdown() {
        return this.fixedCountdown;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Float getFixedLockProgress() {
        return this.fixedLockProgress;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getInitialControlPanelExpanded() {
        return this.initialControlPanelExpanded;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportRealtimeUiState)) {
            return false;
        }
        SportRealtimeUiState sportRealtimeUiState = (SportRealtimeUiState) other;
        return Intrinsics.areEqual(this.displayData, sportRealtimeUiState.displayData) && Intrinsics.areEqual(this.trackPoints, sportRealtimeUiState.trackPoints) && this.startCountdownToken == sportRealtimeUiState.startCountdownToken && this.trackCameraFitToken == sportRealtimeUiState.trackCameraFitToken && this.initialLocked == sportRealtimeUiState.initialLocked && Intrinsics.areEqual((Object) this.fixedLockProgress, (Object) sportRealtimeUiState.fixedLockProgress) && this.initialControlPanelExpanded == sportRealtimeUiState.initialControlPanelExpanded && Intrinsics.areEqual(this.fixedCountdown, sportRealtimeUiState.fixedCountdown) && this.layoutProfile == sportRealtimeUiState.layoutProfile && this.theme == sportRealtimeUiState.theme && Intrinsics.areEqual(this.metricPolicySportMode, sportRealtimeUiState.metricPolicySportMode) && Intrinsics.areEqual(this.metricLayoutOverride, sportRealtimeUiState.metricLayoutOverride) && Intrinsics.areEqual(this.metricLabelOverrides, sportRealtimeUiState.metricLabelOverrides) && Intrinsics.areEqual(this.distanceLabelOverride, sportRealtimeUiState.distanceLabelOverride);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getInitialLocked() {
        return this.initialLocked;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final SportRealtimeLayoutProfile getLayoutProfile() {
        return this.layoutProfile;
    }

    @NotNull
    public final Map<SportRealtimeMetric, String> h() {
        return this.metricLabelOverrides;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.displayData.hashCode() * 31) + this.trackPoints.hashCode()) * 31) + Integer.hashCode(this.startCountdownToken)) * 31) + Integer.hashCode(this.trackCameraFitToken)) * 31) + Boolean.hashCode(this.initialLocked)) * 31;
        Float f = this.fixedLockProgress;
        int iHashCode2 = (((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + Boolean.hashCode(this.initialControlPanelExpanded)) * 31;
        Integer num = this.fixedCountdown;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.layoutProfile.hashCode()) * 31) + this.theme.hashCode()) * 31;
        Integer num2 = this.metricPolicySportMode;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        SportRealtimeMetricLayout sportRealtimeMetricLayout = this.metricLayoutOverride;
        int iHashCode5 = (((iHashCode4 + (sportRealtimeMetricLayout == null ? 0 : sportRealtimeMetricLayout.hashCode())) * 31) + this.metricLabelOverrides.hashCode()) * 31;
        String str = this.distanceLabelOverride;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final SportRealtimeMetricLayout getMetricLayoutOverride() {
        return this.metricLayoutOverride;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Integer getMetricPolicySportMode() {
        return this.metricPolicySportMode;
    }

    /* renamed from: k, reason: from getter */
    public final int getStartCountdownToken() {
        return this.startCountdownToken;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final SportCastVisualTheme getTheme() {
        return this.theme;
    }

    /* renamed from: m, reason: from getter */
    public final int getTrackCameraFitToken() {
        return this.trackCameraFitToken;
    }

    @NotNull
    public final List<CastTrackPoint> n() {
        return this.trackPoints;
    }

    @NotNull
    public String toString() {
        return "SportRealtimeUiState(displayData=" + this.displayData + ", trackPoints=" + this.trackPoints + ", startCountdownToken=" + this.startCountdownToken + ", trackCameraFitToken=" + this.trackCameraFitToken + ", initialLocked=" + this.initialLocked + ", fixedLockProgress=" + this.fixedLockProgress + ", initialControlPanelExpanded=" + this.initialControlPanelExpanded + ", fixedCountdown=" + this.fixedCountdown + ", layoutProfile=" + this.layoutProfile + ", theme=" + this.theme + ", metricPolicySportMode=" + this.metricPolicySportMode + ", metricLayoutOverride=" + this.metricLayoutOverride + ", metricLabelOverrides=" + this.metricLabelOverrides + ", distanceLabelOverride=" + this.distanceLabelOverride + ")";
    }

    public /* synthetic */ SportRealtimeUiState(WatchSportDisplayData watchSportDisplayData, List list, int i, int i2, boolean z, Float f, boolean z2, Integer num, SportRealtimeLayoutProfile sportRealtimeLayoutProfile, SportCastVisualTheme sportCastVisualTheme, Integer num2, SportRealtimeMetricLayout sportRealtimeMetricLayout, Map map, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(watchSportDisplayData, (i3 & 2) != 0 ? CollectionsKt.emptyList() : list, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : f, (i3 & 64) == 0 ? z2 : false, (i3 & 128) != 0 ? null : num, (i3 & 256) != 0 ? SportRealtimeLayoutProfile.PHONE : sportRealtimeLayoutProfile, (i3 & 512) != 0 ? SportCastVisualTheme.SYSTEM : sportCastVisualTheme, (i3 & 1024) != 0 ? null : num2, (i3 & 2048) != 0 ? null : sportRealtimeMetricLayout, (i3 & 4096) != 0 ? MapsKt.emptyMap() : map, (i3 & 8192) != 0 ? null : str);
    }
}
