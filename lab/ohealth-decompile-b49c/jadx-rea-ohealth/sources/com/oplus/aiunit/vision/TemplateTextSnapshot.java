package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\bH\b\u0081\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b3\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b7\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010'\u001a\u0004\b9\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010AR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010?\u001a\u0004\bG\u0010AR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010AR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010?\u001a\u0004\bO\u0010AR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bP\u0010?\u001a\u0004\bQ\u0010AR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bR\u0010?\u001a\u0004\bS\u0010AR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bT\u0010'\u001a\u0004\bU\u0010 R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bV\u0010'\u001a\u0004\bW\u0010 R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bX\u0010?\u001a\u0004\bY\u0010AR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010'\u001a\u0004\b[\u0010 ¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/e2n;", "", "", "slotId", "slotName", "relatedId", "", "maxLength", "dataSourceId", "text", "colorHex", TtmlNode.ATTR_TTS_FONT_FAMILY, "fontId", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", "textSize", "rectX", "rectY", "rectW", "rectH", "", "changed", "maxFontSize", "minFontSize", "maxWidth", "drawableLeftPath", "drawableRightPath", "drawableSpacing", "align", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSlotId", "b", "getSlotName", "c", "getRelatedId", "d", "I", "getMaxLength", "e", "getDataSourceId", "f", "getText", "g", "getColorHex", CmcdData.STREAMING_FORMAT_HLS, "getFontFamily", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getFontId", "j", "Ljava/lang/Integer;", "getFontWeight", "()Ljava/lang/Integer;", "k", "Ljava/lang/Float;", "getTextSize", "()Ljava/lang/Float;", CmcdData.STREAM_TYPE_LIVE, "getRectX", CmcdData.OBJECT_TYPE_MANIFEST, "getRectY", "n", "getRectW", "o", "getRectH", TtmlNode.TAG_P, "Z", "getChanged", "()Z", "q", "getMaxFontSize", "r", "getMinFontSize", CmcdData.STREAMING_FORMAT_SS, "getMaxWidth", "t", "getDrawableLeftPath", "u", "getDrawableRightPath", "v", "getDrawableSpacing", "w", "getAlign", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.e2n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateTextSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String relatedId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int maxLength;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String text;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String colorHex;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontFamily;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fontWeight;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float textSize;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectX;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectY;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectW;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float rectH;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean changed;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxFontSize;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float minFontSize;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxWidth;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableLeftPath;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @Nullable
    public final String drawableRightPath;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float drawableSpacing;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final String align;

    public TemplateTextSnapshot(@NotNull String slotId, @NotNull String slotName, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable Float f4, @Nullable Float f5, boolean z, @Nullable Float f6, @Nullable Float f7, @Nullable Float f8, @Nullable String str7, @Nullable String str8, @Nullable Float f9, @NotNull String align) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(align, "align");
        this.slotId = slotId;
        this.slotName = slotName;
        this.relatedId = str;
        this.maxLength = i;
        this.dataSourceId = str2;
        this.text = str3;
        this.colorHex = str4;
        this.fontFamily = str5;
        this.fontId = str6;
        this.fontWeight = num;
        this.textSize = f;
        this.rectX = f2;
        this.rectY = f3;
        this.rectW = f4;
        this.rectH = f5;
        this.changed = z;
        this.maxFontSize = f6;
        this.minFontSize = f7;
        this.maxWidth = f8;
        this.drawableLeftPath = str7;
        this.drawableRightPath = str8;
        this.drawableSpacing = f9;
        this.align = align;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateTextSnapshot)) {
            return false;
        }
        TemplateTextSnapshot templateTextSnapshot = (TemplateTextSnapshot) other;
        return Intrinsics.areEqual(this.slotId, templateTextSnapshot.slotId) && Intrinsics.areEqual(this.slotName, templateTextSnapshot.slotName) && Intrinsics.areEqual(this.relatedId, templateTextSnapshot.relatedId) && this.maxLength == templateTextSnapshot.maxLength && Intrinsics.areEqual(this.dataSourceId, templateTextSnapshot.dataSourceId) && Intrinsics.areEqual(this.text, templateTextSnapshot.text) && Intrinsics.areEqual(this.colorHex, templateTextSnapshot.colorHex) && Intrinsics.areEqual(this.fontFamily, templateTextSnapshot.fontFamily) && Intrinsics.areEqual(this.fontId, templateTextSnapshot.fontId) && Intrinsics.areEqual(this.fontWeight, templateTextSnapshot.fontWeight) && Intrinsics.areEqual((Object) this.textSize, (Object) templateTextSnapshot.textSize) && Intrinsics.areEqual((Object) this.rectX, (Object) templateTextSnapshot.rectX) && Intrinsics.areEqual((Object) this.rectY, (Object) templateTextSnapshot.rectY) && Intrinsics.areEqual((Object) this.rectW, (Object) templateTextSnapshot.rectW) && Intrinsics.areEqual((Object) this.rectH, (Object) templateTextSnapshot.rectH) && this.changed == templateTextSnapshot.changed && Intrinsics.areEqual((Object) this.maxFontSize, (Object) templateTextSnapshot.maxFontSize) && Intrinsics.areEqual((Object) this.minFontSize, (Object) templateTextSnapshot.minFontSize) && Intrinsics.areEqual((Object) this.maxWidth, (Object) templateTextSnapshot.maxWidth) && Intrinsics.areEqual(this.drawableLeftPath, templateTextSnapshot.drawableLeftPath) && Intrinsics.areEqual(this.drawableRightPath, templateTextSnapshot.drawableRightPath) && Intrinsics.areEqual((Object) this.drawableSpacing, (Object) templateTextSnapshot.drawableSpacing) && Intrinsics.areEqual(this.align, templateTextSnapshot.align);
    }

    public int hashCode() {
        int iHashCode = ((this.slotId.hashCode() * 31) + this.slotName.hashCode()) * 31;
        String str = this.relatedId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.maxLength)) * 31;
        String str2 = this.dataSourceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.colorHex;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fontFamily;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.fontId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.fontWeight;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.textSize;
        int iHashCode9 = (iHashCode8 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.rectX;
        int iHashCode10 = (iHashCode9 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.rectY;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.rectW;
        int iHashCode12 = (iHashCode11 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.rectH;
        int iHashCode13 = (((iHashCode12 + (f5 == null ? 0 : f5.hashCode())) * 31) + Boolean.hashCode(this.changed)) * 31;
        Float f6 = this.maxFontSize;
        int iHashCode14 = (iHashCode13 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.minFontSize;
        int iHashCode15 = (iHashCode14 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.maxWidth;
        int iHashCode16 = (iHashCode15 + (f8 == null ? 0 : f8.hashCode())) * 31;
        String str7 = this.drawableLeftPath;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.drawableRightPath;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f9 = this.drawableSpacing;
        return ((iHashCode18 + (f9 != null ? f9.hashCode() : 0)) * 31) + this.align.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateTextSnapshot(slotId=" + this.slotId + ", slotName=" + this.slotName + ", relatedId=" + this.relatedId + ", maxLength=" + this.maxLength + ", dataSourceId=" + this.dataSourceId + ", text=" + this.text + ", colorHex=" + this.colorHex + ", fontFamily=" + this.fontFamily + ", fontId=" + this.fontId + ", fontWeight=" + this.fontWeight + ", textSize=" + this.textSize + ", rectX=" + this.rectX + ", rectY=" + this.rectY + ", rectW=" + this.rectW + ", rectH=" + this.rectH + ", changed=" + this.changed + ", maxFontSize=" + this.maxFontSize + ", minFontSize=" + this.minFontSize + ", maxWidth=" + this.maxWidth + ", drawableLeftPath=" + this.drawableLeftPath + ", drawableRightPath=" + this.drawableRightPath + ", drawableSpacing=" + this.drawableSpacing + ", align=" + this.align + ")";
    }
}
