package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u001b\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/nmo;", "", "", "todayIntake", "dailySunshineSynthesis", "dailyManualRecord", "Lcom/oplus/aiunit/vision/omo;", "chartData", "<init>", "(IIILcom/oplus/aiunit/vision/omo;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "b", "c", "g", "f", "Lcom/oplus/aiunit/vision/omo;", "()Lcom/oplus/aiunit/vision/omo;", "e", "(Lcom/oplus/aiunit/vision/omo;)V", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nmo, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class VitaminAnalyzeData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int todayIntake;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int dailySunshineSynthesis;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int dailyManualRecord;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public VitaminChartData chartData;

    public VitaminAnalyzeData() {
        this(0, 0, 0, null, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final VitaminChartData getChartData() {
        return this.chartData;
    }

    /* renamed from: b, reason: from getter */
    public final int getDailyManualRecord() {
        return this.dailyManualRecord;
    }

    /* renamed from: c, reason: from getter */
    public final int getDailySunshineSynthesis() {
        return this.dailySunshineSynthesis;
    }

    /* renamed from: d, reason: from getter */
    public final int getTodayIntake() {
        return this.todayIntake;
    }

    public final void e(@NotNull VitaminChartData vitaminChartData) {
        Intrinsics.checkNotNullParameter(vitaminChartData, "<set-?>");
        this.chartData = vitaminChartData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VitaminAnalyzeData)) {
            return false;
        }
        VitaminAnalyzeData vitaminAnalyzeData = (VitaminAnalyzeData) other;
        return this.todayIntake == vitaminAnalyzeData.todayIntake && this.dailySunshineSynthesis == vitaminAnalyzeData.dailySunshineSynthesis && this.dailyManualRecord == vitaminAnalyzeData.dailyManualRecord && Intrinsics.areEqual(this.chartData, vitaminAnalyzeData.chartData);
    }

    public final void f(int i) {
        this.dailyManualRecord = i;
    }

    public final void g(int i) {
        this.dailySunshineSynthesis = i;
    }

    public final void h(int i) {
        this.todayIntake = i;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.todayIntake) * 31) + Integer.hashCode(this.dailySunshineSynthesis)) * 31) + Integer.hashCode(this.dailyManualRecord)) * 31) + this.chartData.hashCode();
    }

    @NotNull
    public String toString() {
        return "VitaminAnalyzeData(todayIntake=" + this.todayIntake + ", dailySunshineSynthesis=" + this.dailySunshineSynthesis + ", dailyManualRecord=" + this.dailyManualRecord + ", chartData=" + this.chartData + ")";
    }

    public VitaminAnalyzeData(int i, int i2, int i3, @NotNull VitaminChartData chartData) {
        Intrinsics.checkNotNullParameter(chartData, "chartData");
        this.todayIntake = i;
        this.dailySunshineSynthesis = i2;
        this.dailyManualRecord = i3;
        this.chartData = chartData;
    }

    public /* synthetic */ VitaminAnalyzeData(int i, int i2, int i3, VitaminChartData vitaminChartData, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? new VitaminChartData(0, null, null, 7, null) : vitaminChartData);
    }
}
