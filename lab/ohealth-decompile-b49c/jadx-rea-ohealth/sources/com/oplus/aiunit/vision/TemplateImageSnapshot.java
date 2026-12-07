package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\ba\b\u0081\b\u0018\u00002\u00020\u0001B¥\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\n\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u0013\u0012\u0006\u0010\u001d\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0011\u0012\u0006\u0010 \u001a\u00020\u0011\u0012\u0006\u0010!\u001a\u00020\u0011\u0012\u0006\u0010\"\u001a\u00020\u0011\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010)R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u0010)R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b7\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u0010)R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bC\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u00100\u001a\u0004\bE\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u00100\u001a\u0004\bG\u0010)R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u00100\u001a\u0004\bI\u0010)R\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010AR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010+R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0015\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010RR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bU\u0010M\u001a\u0004\bV\u0010+R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bW\u0010M\u001a\u0004\bX\u0010+R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u00100\u001a\u0004\bZ\u0010)R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b[\u0010?\u001a\u0004\b\\\u0010AR\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b]\u0010?\u001a\u0004\b^\u0010AR\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b_\u0010P\u001a\u0004\b`\u0010RR\u0017\u0010\u001c\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\ba\u0010P\u001a\u0004\bb\u0010RR\u0017\u0010\u001d\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bc\u0010P\u001a\u0004\bd\u0010RR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\be\u00100\u001a\u0004\bf\u0010)R\u0017\u0010\u001f\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bg\u0010M\u001a\u0004\bh\u0010+R\u0017\u0010 \u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bi\u0010M\u001a\u0004\bj\u0010+R\u0017\u0010!\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bk\u0010M\u001a\u0004\bl\u0010+R\u0017\u0010\"\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bm\u0010M\u001a\u0004\bn\u0010+R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u00100\u001a\u0004\bp\u0010)R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u00100\u001a\u0004\br\u0010)R\u0017\u0010%\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bP\u0010?\u001a\u0004\bs\u0010A¨\u0006t"}, d2 = {"Lcom/oplus/aiunit/vision/num;", "", "", "widgetId", "relatedId", "dataSourceId", "text", "sourceUri", "presetImagePath", "userImagePath", "", "userImageReplaced", "bgPath", "fgPath", "dofBitmapPath", "dofMaskPath", "strokeEnabled", "", "strokeColor", "", "strokeWidth", "strokeOffset", "strokeStyle", "strokeCapStyle", "borderDofBitmapPath", "dofEnabled", "cutoutEnabled", "contentScale", "contentTranslateX", "contentTranslateY", "fgStatus", "positionX", "positionY", "widthPx", "heightPx", "bgColor", "bgShadeMask", "bgShadeNotTint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIFFIILjava/lang/String;ZZFFFLjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getWidgetId", "b", "getRelatedId", "c", "getDataSourceId", "d", "getText", "e", "getSourceUri", "f", "getPresetImagePath", "g", "getUserImagePath", CmcdData.STREAMING_FORMAT_HLS, "Z", "getUserImageReplaced", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getBgPath", "j", "getFgPath", "k", "getDofBitmapPath", CmcdData.STREAM_TYPE_LIVE, "getDofMaskPath", CmcdData.OBJECT_TYPE_MANIFEST, "getStrokeEnabled", "n", "I", "getStrokeColor", "o", UserInfo.SEX_FEMALE, "getStrokeWidth", "()F", TtmlNode.TAG_P, "getStrokeOffset", "q", "getStrokeStyle", "r", "getStrokeCapStyle", CmcdData.STREAMING_FORMAT_SS, "getBorderDofBitmapPath", "t", "getDofEnabled", "u", "getCutoutEnabled", "v", "getContentScale", "w", "getContentTranslateX", "x", "getContentTranslateY", "y", "getFgStatus", "z", "getPositionX", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getPositionY", "B", "getWidthPx", "C", "getHeightPx", "D", "getBgColor", ExifInterface.LONGITUDE_EAST, "getBgShadeMask", "getBgShadeNotTint", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.num, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateImageSnapshot {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final int positionY;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final int widthPx;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final int heightPx;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgColor;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgShadeMask;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final boolean bgShadeNotTint;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String widgetId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String relatedId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String sourceUri;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String presetImagePath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String userImagePath;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean userImageReplaced;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bgPath;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fgPath;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dofBitmapPath;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dofMaskPath;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean strokeEnabled;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final int strokeColor;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final float strokeWidth;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final float strokeOffset;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final int strokeStyle;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final int strokeCapStyle;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @Nullable
    public final String borderDofBitmapPath;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final boolean dofEnabled;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final boolean cutoutEnabled;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final float contentScale;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final float contentTranslateX;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final float contentTranslateY;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fgStatus;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final int positionX;

    public TemplateImageSnapshot(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, boolean z, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, boolean z2, int i, float f, float f2, int i2, int i3, @Nullable String str12, boolean z3, boolean z4, float f3, float f4, float f5, @NotNull String fgStatus, int i4, int i5, int i6, int i7, @Nullable String str13, @Nullable String str14, boolean z5) {
        Intrinsics.checkNotNullParameter(fgStatus, "fgStatus");
        this.widgetId = str;
        this.relatedId = str2;
        this.dataSourceId = str3;
        this.text = str4;
        this.sourceUri = str5;
        this.presetImagePath = str6;
        this.userImagePath = str7;
        this.userImageReplaced = z;
        this.bgPath = str8;
        this.fgPath = str9;
        this.dofBitmapPath = str10;
        this.dofMaskPath = str11;
        this.strokeEnabled = z2;
        this.strokeColor = i;
        this.strokeWidth = f;
        this.strokeOffset = f2;
        this.strokeStyle = i2;
        this.strokeCapStyle = i3;
        this.borderDofBitmapPath = str12;
        this.dofEnabled = z3;
        this.cutoutEnabled = z4;
        this.contentScale = f3;
        this.contentTranslateX = f4;
        this.contentTranslateY = f5;
        this.fgStatus = fgStatus;
        this.positionX = i4;
        this.positionY = i5;
        this.widthPx = i6;
        this.heightPx = i7;
        this.bgColor = str13;
        this.bgShadeMask = str14;
        this.bgShadeNotTint = z5;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateImageSnapshot)) {
            return false;
        }
        TemplateImageSnapshot templateImageSnapshot = (TemplateImageSnapshot) other;
        return Intrinsics.areEqual(this.widgetId, templateImageSnapshot.widgetId) && Intrinsics.areEqual(this.relatedId, templateImageSnapshot.relatedId) && Intrinsics.areEqual(this.dataSourceId, templateImageSnapshot.dataSourceId) && Intrinsics.areEqual(this.text, templateImageSnapshot.text) && Intrinsics.areEqual(this.sourceUri, templateImageSnapshot.sourceUri) && Intrinsics.areEqual(this.presetImagePath, templateImageSnapshot.presetImagePath) && Intrinsics.areEqual(this.userImagePath, templateImageSnapshot.userImagePath) && this.userImageReplaced == templateImageSnapshot.userImageReplaced && Intrinsics.areEqual(this.bgPath, templateImageSnapshot.bgPath) && Intrinsics.areEqual(this.fgPath, templateImageSnapshot.fgPath) && Intrinsics.areEqual(this.dofBitmapPath, templateImageSnapshot.dofBitmapPath) && Intrinsics.areEqual(this.dofMaskPath, templateImageSnapshot.dofMaskPath) && this.strokeEnabled == templateImageSnapshot.strokeEnabled && this.strokeColor == templateImageSnapshot.strokeColor && Float.compare(this.strokeWidth, templateImageSnapshot.strokeWidth) == 0 && Float.compare(this.strokeOffset, templateImageSnapshot.strokeOffset) == 0 && this.strokeStyle == templateImageSnapshot.strokeStyle && this.strokeCapStyle == templateImageSnapshot.strokeCapStyle && Intrinsics.areEqual(this.borderDofBitmapPath, templateImageSnapshot.borderDofBitmapPath) && this.dofEnabled == templateImageSnapshot.dofEnabled && this.cutoutEnabled == templateImageSnapshot.cutoutEnabled && Float.compare(this.contentScale, templateImageSnapshot.contentScale) == 0 && Float.compare(this.contentTranslateX, templateImageSnapshot.contentTranslateX) == 0 && Float.compare(this.contentTranslateY, templateImageSnapshot.contentTranslateY) == 0 && Intrinsics.areEqual(this.fgStatus, templateImageSnapshot.fgStatus) && this.positionX == templateImageSnapshot.positionX && this.positionY == templateImageSnapshot.positionY && this.widthPx == templateImageSnapshot.widthPx && this.heightPx == templateImageSnapshot.heightPx && Intrinsics.areEqual(this.bgColor, templateImageSnapshot.bgColor) && Intrinsics.areEqual(this.bgShadeMask, templateImageSnapshot.bgShadeMask) && this.bgShadeNotTint == templateImageSnapshot.bgShadeNotTint;
    }

    public int hashCode() {
        String str = this.widgetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.relatedId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dataSourceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourceUri;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.presetImagePath;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.userImagePath;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.userImageReplaced)) * 31;
        String str8 = this.bgPath;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.fgPath;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dofBitmapPath;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.dofMaskPath;
        int iHashCode11 = (((((((((((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.strokeEnabled)) * 31) + Integer.hashCode(this.strokeColor)) * 31) + Float.hashCode(this.strokeWidth)) * 31) + Float.hashCode(this.strokeOffset)) * 31) + Integer.hashCode(this.strokeStyle)) * 31) + Integer.hashCode(this.strokeCapStyle)) * 31;
        String str12 = this.borderDofBitmapPath;
        int iHashCode12 = (((((((((((((((((((((iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31) + Float.hashCode(this.contentScale)) * 31) + Float.hashCode(this.contentTranslateX)) * 31) + Float.hashCode(this.contentTranslateY)) * 31) + this.fgStatus.hashCode()) * 31) + Integer.hashCode(this.positionX)) * 31) + Integer.hashCode(this.positionY)) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx)) * 31;
        String str13 = this.bgColor;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.bgShadeMask;
        return ((iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31) + Boolean.hashCode(this.bgShadeNotTint);
    }

    @NotNull
    public String toString() {
        return "TemplateImageSnapshot(widgetId=" + this.widgetId + ", relatedId=" + this.relatedId + ", dataSourceId=" + this.dataSourceId + ", text=" + this.text + ", sourceUri=" + this.sourceUri + ", presetImagePath=" + this.presetImagePath + ", userImagePath=" + this.userImagePath + ", userImageReplaced=" + this.userImageReplaced + ", bgPath=" + this.bgPath + ", fgPath=" + this.fgPath + ", dofBitmapPath=" + this.dofBitmapPath + ", dofMaskPath=" + this.dofMaskPath + ", strokeEnabled=" + this.strokeEnabled + ", strokeColor=" + this.strokeColor + ", strokeWidth=" + this.strokeWidth + ", strokeOffset=" + this.strokeOffset + ", strokeStyle=" + this.strokeStyle + ", strokeCapStyle=" + this.strokeCapStyle + ", borderDofBitmapPath=" + this.borderDofBitmapPath + ", dofEnabled=" + this.dofEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", contentScale=" + this.contentScale + ", contentTranslateX=" + this.contentTranslateX + ", contentTranslateY=" + this.contentTranslateY + ", fgStatus=" + this.fgStatus + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", bgColor=" + this.bgColor + ", bgShadeMask=" + this.bgShadeMask + ", bgShadeNotTint=" + this.bgShadeNotTint + ")";
    }
}
