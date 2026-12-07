package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.sport.services.CourseWatchOverlayLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b,\u0010\u001cR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b \u0010\u001aR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b'\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b7\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b6\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b8\u00105¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/g94;", "", "Lcom/heytap/health/sport/services/CourseWatchOverlayLayout;", TtmlNode.TAG_LAYOUT, "", RecordCombinedLineChart.KEY_HEART_RATE, "heartRateContentDescription", "zoneLabel", "", "zoneLabelColorArgb", "", "zoneSegmentColorsArgb", "", "zoneProgress", "", "showZoneTracker", "calorieValue", "calorieUnit", "fatValue", "fatUnit", "sugarValue", "sugarUnit", "isWatchConnected", "<init>", "(Lcom/heytap/health/sport/services/CourseWatchOverlayLayout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;FZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sport/services/CourseWatchOverlayLayout;", "g", "()Lcom/heytap/health/sport/services/CourseWatchOverlayLayout;", "b", "Ljava/lang/String;", "e", "c", "f", "d", "k", "I", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "n", "()Ljava/util/List;", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_MANIFEST, "()F", CmcdData.STREAMING_FORMAT_HLS, "Z", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "o", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g94, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class CourseWatchOverlayUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CourseWatchOverlayLayout layout;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heartRate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heartRateContentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String zoneLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int zoneLabelColorArgb;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> zoneSegmentColorsArgb;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float zoneProgress;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean showZoneTracker;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String calorieValue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String calorieUnit;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fatValue;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fatUnit;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sugarValue;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sugarUnit;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean isWatchConnected;

    public CourseWatchOverlayUiState() {
        this(null, null, null, null, 0, null, 0.0f, false, null, null, null, null, null, null, false, 32767, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCalorieUnit() {
        return this.calorieUnit;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCalorieValue() {
        return this.calorieValue;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFatUnit() {
        return this.fatUnit;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFatValue() {
        return this.fatValue;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getHeartRate() {
        return this.heartRate;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseWatchOverlayUiState)) {
            return false;
        }
        CourseWatchOverlayUiState courseWatchOverlayUiState = (CourseWatchOverlayUiState) other;
        return this.layout == courseWatchOverlayUiState.layout && Intrinsics.areEqual(this.heartRate, courseWatchOverlayUiState.heartRate) && Intrinsics.areEqual(this.heartRateContentDescription, courseWatchOverlayUiState.heartRateContentDescription) && Intrinsics.areEqual(this.zoneLabel, courseWatchOverlayUiState.zoneLabel) && this.zoneLabelColorArgb == courseWatchOverlayUiState.zoneLabelColorArgb && Intrinsics.areEqual(this.zoneSegmentColorsArgb, courseWatchOverlayUiState.zoneSegmentColorsArgb) && Float.compare(this.zoneProgress, courseWatchOverlayUiState.zoneProgress) == 0 && this.showZoneTracker == courseWatchOverlayUiState.showZoneTracker && Intrinsics.areEqual(this.calorieValue, courseWatchOverlayUiState.calorieValue) && Intrinsics.areEqual(this.calorieUnit, courseWatchOverlayUiState.calorieUnit) && Intrinsics.areEqual(this.fatValue, courseWatchOverlayUiState.fatValue) && Intrinsics.areEqual(this.fatUnit, courseWatchOverlayUiState.fatUnit) && Intrinsics.areEqual(this.sugarValue, courseWatchOverlayUiState.sugarValue) && Intrinsics.areEqual(this.sugarUnit, courseWatchOverlayUiState.sugarUnit) && this.isWatchConnected == courseWatchOverlayUiState.isWatchConnected;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeartRateContentDescription() {
        return this.heartRateContentDescription;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final CourseWatchOverlayLayout getLayout() {
        return this.layout;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShowZoneTracker() {
        return this.showZoneTracker;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.layout.hashCode() * 31) + this.heartRate.hashCode()) * 31) + this.heartRateContentDescription.hashCode()) * 31) + this.zoneLabel.hashCode()) * 31) + Integer.hashCode(this.zoneLabelColorArgb)) * 31) + this.zoneSegmentColorsArgb.hashCode()) * 31) + Float.hashCode(this.zoneProgress)) * 31) + Boolean.hashCode(this.showZoneTracker)) * 31) + this.calorieValue.hashCode()) * 31) + this.calorieUnit.hashCode()) * 31) + this.fatValue.hashCode()) * 31) + this.fatUnit.hashCode()) * 31) + this.sugarValue.hashCode()) * 31) + this.sugarUnit.hashCode()) * 31) + Boolean.hashCode(this.isWatchConnected);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSugarUnit() {
        return this.sugarUnit;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getSugarValue() {
        return this.sugarValue;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getZoneLabel() {
        return this.zoneLabel;
    }

    /* renamed from: l, reason: from getter */
    public final int getZoneLabelColorArgb() {
        return this.zoneLabelColorArgb;
    }

    /* renamed from: m, reason: from getter */
    public final float getZoneProgress() {
        return this.zoneProgress;
    }

    @NotNull
    public final List<Integer> n() {
        return this.zoneSegmentColorsArgb;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsWatchConnected() {
        return this.isWatchConnected;
    }

    @NotNull
    public String toString() {
        return "CourseWatchOverlayUiState(layout=" + this.layout + ", heartRate=" + this.heartRate + ", heartRateContentDescription=" + this.heartRateContentDescription + ", zoneLabel=" + this.zoneLabel + ", zoneLabelColorArgb=" + this.zoneLabelColorArgb + ", zoneSegmentColorsArgb=" + this.zoneSegmentColorsArgb + ", zoneProgress=" + this.zoneProgress + ", showZoneTracker=" + this.showZoneTracker + ", calorieValue=" + this.calorieValue + ", calorieUnit=" + this.calorieUnit + ", fatValue=" + this.fatValue + ", fatUnit=" + this.fatUnit + ", sugarValue=" + this.sugarValue + ", sugarUnit=" + this.sugarUnit + ", isWatchConnected=" + this.isWatchConnected + ")";
    }

    public CourseWatchOverlayUiState(@NotNull CourseWatchOverlayLayout layout, @NotNull String heartRate, @NotNull String heartRateContentDescription, @NotNull String zoneLabel, int i, @NotNull List<Integer> zoneSegmentColorsArgb, float f, boolean z, @NotNull String calorieValue, @NotNull String calorieUnit, @NotNull String fatValue, @NotNull String fatUnit, @NotNull String sugarValue, @NotNull String sugarUnit, boolean z2) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(heartRateContentDescription, "heartRateContentDescription");
        Intrinsics.checkNotNullParameter(zoneLabel, "zoneLabel");
        Intrinsics.checkNotNullParameter(zoneSegmentColorsArgb, "zoneSegmentColorsArgb");
        Intrinsics.checkNotNullParameter(calorieValue, "calorieValue");
        Intrinsics.checkNotNullParameter(calorieUnit, "calorieUnit");
        Intrinsics.checkNotNullParameter(fatValue, "fatValue");
        Intrinsics.checkNotNullParameter(fatUnit, "fatUnit");
        Intrinsics.checkNotNullParameter(sugarValue, "sugarValue");
        Intrinsics.checkNotNullParameter(sugarUnit, "sugarUnit");
        this.layout = layout;
        this.heartRate = heartRate;
        this.heartRateContentDescription = heartRateContentDescription;
        this.zoneLabel = zoneLabel;
        this.zoneLabelColorArgb = i;
        this.zoneSegmentColorsArgb = zoneSegmentColorsArgb;
        this.zoneProgress = f;
        this.showZoneTracker = z;
        this.calorieValue = calorieValue;
        this.calorieUnit = calorieUnit;
        this.fatValue = fatValue;
        this.fatUnit = fatUnit;
        this.sugarValue = sugarValue;
        this.sugarUnit = sugarUnit;
        this.isWatchConnected = z2;
    }

    public /* synthetic */ CourseWatchOverlayUiState(CourseWatchOverlayLayout courseWatchOverlayLayout, String str, String str2, String str3, int i, List list, float f, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CourseWatchOverlayLayout.HEART_ONLY : courseWatchOverlayLayout, (i2 & 2) != 0 ? "--" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? 0.0f : f, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? "--" : str4, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? "--" : str6, (i2 & 2048) != 0 ? "" : str7, (i2 & 4096) == 0 ? str8 : "--", (i2 & 8192) == 0 ? str9 : "", (i2 & 16384) != 0 ? true : z2);
    }
}
