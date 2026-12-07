package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.TextUnit;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001e\u0010\"R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001b\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b'\u0010\"R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/t2e;", "", "", "barNum", "barText", "Landroidx/compose/ui/unit/TextUnit;", "barTextSize", "Landroidx/compose/ui/graphics/Color;", "barTextColor", "barColor", "barBackground", "value", "valueTextSize", "valueTextColor", "", "percent", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJJLjava/lang/String;JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", "J", "f", "()J", "e", "g", CmcdData.STREAMING_FORMAT_HLS, "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "()F", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.t2e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class PaceKmBarData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String barNum;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String barText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long barTextSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long barTextColor;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long barColor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long barBackground;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long valueTextSize;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final long valueTextColor;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final float percent;

    public /* synthetic */ PaceKmBarData(String str, String str2, long j, long j2, long j3, long j4, String str3, long j5, long j6, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, j3, j4, str3, j5, j6, f);
    }

    /* renamed from: a, reason: from getter */
    public final long getBarBackground() {
        return this.barBackground;
    }

    /* renamed from: b, reason: from getter */
    public final long getBarColor() {
        return this.barColor;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getBarNum() {
        return this.barNum;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getBarText() {
        return this.barText;
    }

    /* renamed from: e, reason: from getter */
    public final long getBarTextColor() {
        return this.barTextColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaceKmBarData)) {
            return false;
        }
        PaceKmBarData paceKmBarData = (PaceKmBarData) other;
        return Intrinsics.areEqual(this.barNum, paceKmBarData.barNum) && Intrinsics.areEqual(this.barText, paceKmBarData.barText) && TextUnit.m4558equalsimpl0(this.barTextSize, paceKmBarData.barTextSize) && Color.m2060equalsimpl0(this.barTextColor, paceKmBarData.barTextColor) && Color.m2060equalsimpl0(this.barColor, paceKmBarData.barColor) && Color.m2060equalsimpl0(this.barBackground, paceKmBarData.barBackground) && Intrinsics.areEqual(this.value, paceKmBarData.value) && TextUnit.m4558equalsimpl0(this.valueTextSize, paceKmBarData.valueTextSize) && Color.m2060equalsimpl0(this.valueTextColor, paceKmBarData.valueTextColor) && Float.compare(this.percent, paceKmBarData.percent) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final long getBarTextSize() {
        return this.barTextSize;
    }

    /* renamed from: g, reason: from getter */
    public final float getPercent() {
        return this.percent;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((((((((((((((this.barNum.hashCode() * 31) + this.barText.hashCode()) * 31) + TextUnit.m4562hashCodeimpl(this.barTextSize)) * 31) + Color.m2066hashCodeimpl(this.barTextColor)) * 31) + Color.m2066hashCodeimpl(this.barColor)) * 31) + Color.m2066hashCodeimpl(this.barBackground)) * 31) + this.value.hashCode()) * 31) + TextUnit.m4562hashCodeimpl(this.valueTextSize)) * 31) + Color.m2066hashCodeimpl(this.valueTextColor)) * 31) + Float.hashCode(this.percent);
    }

    /* renamed from: i, reason: from getter */
    public final long getValueTextColor() {
        return this.valueTextColor;
    }

    /* renamed from: j, reason: from getter */
    public final long getValueTextSize() {
        return this.valueTextSize;
    }

    @NotNull
    public String toString() {
        return "PaceKmBarData(barNum=" + this.barNum + ", barText=" + this.barText + ", barTextSize=" + TextUnit.m4568toStringimpl(this.barTextSize) + ", barTextColor=" + Color.m2067toStringimpl(this.barTextColor) + ", barColor=" + Color.m2067toStringimpl(this.barColor) + ", barBackground=" + Color.m2067toStringimpl(this.barBackground) + ", value=" + this.value + ", valueTextSize=" + TextUnit.m4568toStringimpl(this.valueTextSize) + ", valueTextColor=" + Color.m2067toStringimpl(this.valueTextColor) + ", percent=" + this.percent + ")";
    }

    public PaceKmBarData(String barNum, String barText, long j, long j2, long j3, long j4, String value, long j5, long j6, float f) {
        Intrinsics.checkNotNullParameter(barNum, "barNum");
        Intrinsics.checkNotNullParameter(barText, "barText");
        Intrinsics.checkNotNullParameter(value, "value");
        this.barNum = barNum;
        this.barText = barText;
        this.barTextSize = j;
        this.barTextColor = j2;
        this.barColor = j3;
        this.barBackground = j4;
        this.value = value;
        this.valueTextSize = j5;
        this.valueTextColor = j6;
        this.percent = f;
    }
}
