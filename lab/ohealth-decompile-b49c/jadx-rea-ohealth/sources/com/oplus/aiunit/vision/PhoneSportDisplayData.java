package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b \u0010\u0014R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b,\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b%\u0010#¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/fge;", "", "", "durationText", "distanceText", "", "distanceM", "", "showPace", "paceText", "showSpeed", "speedText", "showSteps", "stepsText", "caloriesText", "sportMode", "isPaused", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;IZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "I", "getDistanceM", "d", "Z", "getShowPace", "()Z", "e", "f", "getShowSpeed", "g", "getSpeedText", CmcdData.STREAMING_FORMAT_HLS, "getShowSteps", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getStepsText", "j", "k", CmcdData.STREAM_TYPE_LIVE, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.fge, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PhoneSportDisplayData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String durationText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String distanceText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int distanceM;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showPace;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paceText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showSpeed;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String speedText;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean showSteps;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stepsText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String caloriesText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int sportMode;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean isPaused;

    public PhoneSportDisplayData() {
        this(null, null, 0, false, null, false, null, false, null, null, 0, false, 4095, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCaloriesText() {
        return this.caloriesText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDistanceText() {
        return this.distanceText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDurationText() {
        return this.durationText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPaceText() {
        return this.paceText;
    }

    /* renamed from: e, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneSportDisplayData)) {
            return false;
        }
        PhoneSportDisplayData phoneSportDisplayData = (PhoneSportDisplayData) other;
        return Intrinsics.areEqual(this.durationText, phoneSportDisplayData.durationText) && Intrinsics.areEqual(this.distanceText, phoneSportDisplayData.distanceText) && this.distanceM == phoneSportDisplayData.distanceM && this.showPace == phoneSportDisplayData.showPace && Intrinsics.areEqual(this.paceText, phoneSportDisplayData.paceText) && this.showSpeed == phoneSportDisplayData.showSpeed && Intrinsics.areEqual(this.speedText, phoneSportDisplayData.speedText) && this.showSteps == phoneSportDisplayData.showSteps && Intrinsics.areEqual(this.stepsText, phoneSportDisplayData.stepsText) && Intrinsics.areEqual(this.caloriesText, phoneSportDisplayData.caloriesText) && this.sportMode == phoneSportDisplayData.sportMode && this.isPaused == phoneSportDisplayData.isPaused;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.durationText.hashCode() * 31) + this.distanceText.hashCode()) * 31) + Integer.hashCode(this.distanceM)) * 31) + Boolean.hashCode(this.showPace)) * 31) + this.paceText.hashCode()) * 31) + Boolean.hashCode(this.showSpeed)) * 31) + this.speedText.hashCode()) * 31) + Boolean.hashCode(this.showSteps)) * 31) + this.stepsText.hashCode()) * 31) + this.caloriesText.hashCode()) * 31) + Integer.hashCode(this.sportMode)) * 31) + Boolean.hashCode(this.isPaused);
    }

    @NotNull
    public String toString() {
        return "PhoneSportDisplayData(durationText=" + this.durationText + ", distanceText=" + this.distanceText + ", distanceM=" + this.distanceM + ", showPace=" + this.showPace + ", paceText=" + this.paceText + ", showSpeed=" + this.showSpeed + ", speedText=" + this.speedText + ", showSteps=" + this.showSteps + ", stepsText=" + this.stepsText + ", caloriesText=" + this.caloriesText + ", sportMode=" + this.sportMode + ", isPaused=" + this.isPaused + ")";
    }

    public PhoneSportDisplayData(@NotNull String durationText, @NotNull String distanceText, int i, boolean z, @NotNull String paceText, boolean z2, @NotNull String speedText, boolean z3, @NotNull String stepsText, @NotNull String caloriesText, int i2, boolean z4) {
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(distanceText, "distanceText");
        Intrinsics.checkNotNullParameter(paceText, "paceText");
        Intrinsics.checkNotNullParameter(speedText, "speedText");
        Intrinsics.checkNotNullParameter(stepsText, "stepsText");
        Intrinsics.checkNotNullParameter(caloriesText, "caloriesText");
        this.durationText = durationText;
        this.distanceText = distanceText;
        this.distanceM = i;
        this.showPace = z;
        this.paceText = paceText;
        this.showSpeed = z2;
        this.speedText = speedText;
        this.showSteps = z3;
        this.stepsText = stepsText;
        this.caloriesText = caloriesText;
        this.sportMode = i2;
        this.isPaused = z4;
    }

    public /* synthetic */ PhoneSportDisplayData(String str, String str2, int i, boolean z, String str3, boolean z2, String str4, boolean z3, String str5, String str6, int i2, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "00:00" : str, (i3 & 2) != 0 ? "0.00" : str2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? "--'--\"" : str3, (i3 & 32) != 0 ? false : z2, (i3 & 64) != 0 ? "--" : str4, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? "0" : str5, (i3 & 512) == 0 ? str6 : "0", (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) != 0 ? false : z4);
    }
}
