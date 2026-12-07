package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.realtimeui.TabletMetricVariant;
import com.heytap.sports.realtimeui.TabletMetricVerticalAlignment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b(\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b.\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b)\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b'\u0010-R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b!\u0010-R\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b0\u0010-R\u0017\u0010\u0012\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u0010+\u001a\u0004\b2\u0010-R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b3\u00109R\u0017\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010-¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/qjm;", "", "Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "variant", "", "columns", "pageSize", "maxSecondaryRows", "", "primaryHeightDp", "secondaryHeightDp", "primaryFontSizeSp", "secondaryFontSizeSp", "labelFontSizeSp", "horizontalInsetDp", "columnGapDp", "idealGapDp", "primaryToSecondaryGapDp", "rowGapDp", "Lcom/heytap/sports/realtimeui/TabletMetricVerticalAlignment;", "verticalAlignment", "controlBandHeightDp", "<init>", "(Lcom/heytap/sports/realtimeui/TabletMetricVariant;IIIFFIIIFFFFFLcom/heytap/sports/realtimeui/TabletMetricVerticalAlignment;F)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "getVariant", "()Lcom/heytap/sports/realtimeui/TabletMetricVariant;", "b", "I", "c", "getPageSize", "d", "e", UserInfo.SEX_FEMALE, "g", "()F", "f", "k", CmcdData.STREAMING_FORMAT_HLS, "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "getIdealGapDp", CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "Lcom/heytap/sports/realtimeui/TabletMetricVerticalAlignment;", "()Lcom/heytap/sports/realtimeui/TabletMetricVerticalAlignment;", TtmlNode.TAG_P, "getControlBandHeightDp", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qjm, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TabletMetricLayoutResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TabletMetricVariant variant;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int columns;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int pageSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxSecondaryRows;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float primaryHeightDp;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float secondaryHeightDp;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int primaryFontSizeSp;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int secondaryFontSizeSp;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int labelFontSizeSp;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final float horizontalInsetDp;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final float columnGapDp;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final float idealGapDp;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final float primaryToSecondaryGapDp;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final float rowGapDp;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final TabletMetricVerticalAlignment verticalAlignment;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final float controlBandHeightDp;

    public TabletMetricLayoutResult(@NotNull TabletMetricVariant variant, int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, float f3, float f4, float f5, float f6, float f7, @NotNull TabletMetricVerticalAlignment verticalAlignment, float f8) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(verticalAlignment, "verticalAlignment");
        this.variant = variant;
        this.columns = i;
        this.pageSize = i2;
        this.maxSecondaryRows = i3;
        this.primaryHeightDp = f;
        this.secondaryHeightDp = f2;
        this.primaryFontSizeSp = i4;
        this.secondaryFontSizeSp = i5;
        this.labelFontSizeSp = i6;
        this.horizontalInsetDp = f3;
        this.columnGapDp = f4;
        this.idealGapDp = f5;
        this.primaryToSecondaryGapDp = f6;
        this.rowGapDp = f7;
        this.verticalAlignment = verticalAlignment;
        this.controlBandHeightDp = f8;
    }

    /* renamed from: a, reason: from getter */
    public final float getColumnGapDp() {
        return this.columnGapDp;
    }

    /* renamed from: b, reason: from getter */
    public final int getColumns() {
        return this.columns;
    }

    /* renamed from: c, reason: from getter */
    public final float getHorizontalInsetDp() {
        return this.horizontalInsetDp;
    }

    /* renamed from: d, reason: from getter */
    public final int getLabelFontSizeSp() {
        return this.labelFontSizeSp;
    }

    /* renamed from: e, reason: from getter */
    public final int getMaxSecondaryRows() {
        return this.maxSecondaryRows;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabletMetricLayoutResult)) {
            return false;
        }
        TabletMetricLayoutResult tabletMetricLayoutResult = (TabletMetricLayoutResult) other;
        return this.variant == tabletMetricLayoutResult.variant && this.columns == tabletMetricLayoutResult.columns && this.pageSize == tabletMetricLayoutResult.pageSize && this.maxSecondaryRows == tabletMetricLayoutResult.maxSecondaryRows && Float.compare(this.primaryHeightDp, tabletMetricLayoutResult.primaryHeightDp) == 0 && Float.compare(this.secondaryHeightDp, tabletMetricLayoutResult.secondaryHeightDp) == 0 && this.primaryFontSizeSp == tabletMetricLayoutResult.primaryFontSizeSp && this.secondaryFontSizeSp == tabletMetricLayoutResult.secondaryFontSizeSp && this.labelFontSizeSp == tabletMetricLayoutResult.labelFontSizeSp && Float.compare(this.horizontalInsetDp, tabletMetricLayoutResult.horizontalInsetDp) == 0 && Float.compare(this.columnGapDp, tabletMetricLayoutResult.columnGapDp) == 0 && Float.compare(this.idealGapDp, tabletMetricLayoutResult.idealGapDp) == 0 && Float.compare(this.primaryToSecondaryGapDp, tabletMetricLayoutResult.primaryToSecondaryGapDp) == 0 && Float.compare(this.rowGapDp, tabletMetricLayoutResult.rowGapDp) == 0 && this.verticalAlignment == tabletMetricLayoutResult.verticalAlignment && Float.compare(this.controlBandHeightDp, tabletMetricLayoutResult.controlBandHeightDp) == 0;
    }

    /* renamed from: f, reason: from getter */
    public final int getPrimaryFontSizeSp() {
        return this.primaryFontSizeSp;
    }

    /* renamed from: g, reason: from getter */
    public final float getPrimaryHeightDp() {
        return this.primaryHeightDp;
    }

    /* renamed from: h, reason: from getter */
    public final float getPrimaryToSecondaryGapDp() {
        return this.primaryToSecondaryGapDp;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.variant.hashCode() * 31) + Integer.hashCode(this.columns)) * 31) + Integer.hashCode(this.pageSize)) * 31) + Integer.hashCode(this.maxSecondaryRows)) * 31) + Float.hashCode(this.primaryHeightDp)) * 31) + Float.hashCode(this.secondaryHeightDp)) * 31) + Integer.hashCode(this.primaryFontSizeSp)) * 31) + Integer.hashCode(this.secondaryFontSizeSp)) * 31) + Integer.hashCode(this.labelFontSizeSp)) * 31) + Float.hashCode(this.horizontalInsetDp)) * 31) + Float.hashCode(this.columnGapDp)) * 31) + Float.hashCode(this.idealGapDp)) * 31) + Float.hashCode(this.primaryToSecondaryGapDp)) * 31) + Float.hashCode(this.rowGapDp)) * 31) + this.verticalAlignment.hashCode()) * 31) + Float.hashCode(this.controlBandHeightDp);
    }

    /* renamed from: i, reason: from getter */
    public final float getRowGapDp() {
        return this.rowGapDp;
    }

    /* renamed from: j, reason: from getter */
    public final int getSecondaryFontSizeSp() {
        return this.secondaryFontSizeSp;
    }

    /* renamed from: k, reason: from getter */
    public final float getSecondaryHeightDp() {
        return this.secondaryHeightDp;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TabletMetricVerticalAlignment getVerticalAlignment() {
        return this.verticalAlignment;
    }

    @NotNull
    public String toString() {
        return "TabletMetricLayoutResult(variant=" + this.variant + ", columns=" + this.columns + ", pageSize=" + this.pageSize + ", maxSecondaryRows=" + this.maxSecondaryRows + ", primaryHeightDp=" + this.primaryHeightDp + ", secondaryHeightDp=" + this.secondaryHeightDp + ", primaryFontSizeSp=" + this.primaryFontSizeSp + ", secondaryFontSizeSp=" + this.secondaryFontSizeSp + ", labelFontSizeSp=" + this.labelFontSizeSp + ", horizontalInsetDp=" + this.horizontalInsetDp + ", columnGapDp=" + this.columnGapDp + ", idealGapDp=" + this.idealGapDp + ", primaryToSecondaryGapDp=" + this.primaryToSecondaryGapDp + ", rowGapDp=" + this.rowGapDp + ", verticalAlignment=" + this.verticalAlignment + ", controlBandHeightDp=" + this.controlBandHeightDp + ")";
    }
}
