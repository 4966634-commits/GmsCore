package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b6\u0010\u001fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010!R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\b.\u0010\u001fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b%\u0010\u001fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b9\u0010@\u001a\u0004\b7\u0010AR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b;\u0010DR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bE\u00104\u001a\u0004\b?\u00105R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b=\u00104\u001a\u0004\bE\u00105R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\bB\u00105R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b'\u0010C\u001a\u0004\b,\u0010DR\u0017\u0010\u001b\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b)\u0010C\u001a\u0004\bF\u0010DR\u0019\u0010G\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\b(\u00105R\u0019\u0010H\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b*\u00105R\u0019\u0010J\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\bI\u00105R\u0019\u0010K\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bI\u00104\u001a\u0004\b:\u00105¨\u0006L"}, d2 = {"Lcom/oplus/aiunit/vision/s7n;", "", "", "slotId", "slotName", "relatedId", "text", "fontId", "", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", TtmlNode.ATTR_TTS_FONT_SIZE, "textColor", "maxLength", "dataSourceId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "rect", "align", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/y38;", "fonts", "", "hideFontOptions", "maxFontSize", "minFontSize", "maxWidth", "changed", "supportColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;ILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;Lcom/oplus/aiunit/vision/w53;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;ZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "r", "b", CmcdData.STREAMING_FORMAT_SS, "c", "q", "d", "u", "e", "f", "Ljava/lang/Integer;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/Integer;", "g", "Ljava/lang/Float;", "()Ljava/lang/Float;", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", CmcdData.OBJECT_TYPE_MANIFEST, "j", "k", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", TtmlNode.TAG_P, "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/w53;", "()Lcom/oplus/aiunit/vision/w53;", "n", "Z", "()Z", "o", "t", "centerX", "centerY", "w", "widthPx", "heightPx", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextPalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/TextSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.s7n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TextSlot {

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
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer fontWeight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float fontSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String textColor;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int maxLength;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateRect rect;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String align;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final w53<FontChoice> fonts;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean hideFontOptions;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxFontSize;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float minFontSize;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final Float maxWidth;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final boolean changed;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final boolean supportColor;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public final Float centerX;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public final Float centerY;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public final Float widthPx;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public final Float heightPx;

    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextSlot(@NotNull String slotId, @NotNull String slotName, @Nullable String str, @NotNull String text, @Nullable String str2, @Nullable Integer num, @Nullable Float f, @Nullable String str3, int i, @Nullable String str4, @Nullable TemplateRect templateRect, @NotNull String align, @NotNull w53<FontChoice> fonts, boolean z, @Nullable Float f2, @Nullable Float f3, @Nullable Float f4, boolean z2, boolean z3) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        this.slotId = slotId;
        this.slotName = slotName;
        this.relatedId = str;
        this.text = text;
        this.fontId = str2;
        this.fontWeight = num;
        this.fontSize = f;
        this.textColor = str3;
        this.maxLength = i;
        this.dataSourceId = str4;
        this.rect = templateRect;
        this.align = align;
        this.fonts = fonts;
        this.hideFontOptions = z;
        this.maxFontSize = f2;
        this.minFontSize = f3;
        this.maxWidth = f4;
        this.changed = z2;
        this.supportColor = z3;
        Float fValueOf2 = null;
        this.centerX = templateRect != null ? Float.valueOf(templateRect.getX() + (templateRect.getW() / 2.0f)) : null;
        this.centerY = templateRect != null ? Float.valueOf(templateRect.getY() + (templateRect.getH() / 2.0f)) : null;
        if (templateRect != null) {
            Integer numValueOf = Integer.valueOf(templateRect.getW());
            fValueOf = (numValueOf.intValue() <= 0 ? null : numValueOf) != null ? Float.valueOf(r4.intValue()) : null;
        }
        this.widthPx = fValueOf;
        if (templateRect != null) {
            Integer numValueOf2 = Integer.valueOf(templateRect.getH());
            if ((numValueOf2.intValue() <= 0 ? null : numValueOf2) != null) {
                fValueOf2 = Float.valueOf(r4.intValue());
            }
        }
        this.heightPx = fValueOf2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Float getCenterX() {
        return this.centerX;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Float getCenterY() {
        return this.centerY;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getChanged() {
        return this.changed;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSlot)) {
            return false;
        }
        TextSlot textSlot = (TextSlot) other;
        return Intrinsics.areEqual(this.slotId, textSlot.slotId) && Intrinsics.areEqual(this.slotName, textSlot.slotName) && Intrinsics.areEqual(this.relatedId, textSlot.relatedId) && Intrinsics.areEqual(this.text, textSlot.text) && Intrinsics.areEqual(this.fontId, textSlot.fontId) && Intrinsics.areEqual(this.fontWeight, textSlot.fontWeight) && Intrinsics.areEqual((Object) this.fontSize, (Object) textSlot.fontSize) && Intrinsics.areEqual(this.textColor, textSlot.textColor) && this.maxLength == textSlot.maxLength && Intrinsics.areEqual(this.dataSourceId, textSlot.dataSourceId) && Intrinsics.areEqual(this.rect, textSlot.rect) && Intrinsics.areEqual(this.align, textSlot.align) && Intrinsics.areEqual(this.fonts, textSlot.fonts) && this.hideFontOptions == textSlot.hideFontOptions && Intrinsics.areEqual((Object) this.maxFontSize, (Object) textSlot.maxFontSize) && Intrinsics.areEqual((Object) this.minFontSize, (Object) textSlot.minFontSize) && Intrinsics.areEqual((Object) this.maxWidth, (Object) textSlot.maxWidth) && this.changed == textSlot.changed && this.supportColor == textSlot.supportColor;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getFontId() {
        return this.fontId;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Float getFontSize() {
        return this.fontSize;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    public int hashCode() {
        int iHashCode = ((this.slotId.hashCode() * 31) + this.slotName.hashCode()) * 31;
        String str = this.relatedId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode()) * 31;
        String str2 = this.fontId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.fontWeight;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.fontSize;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        String str3 = this.textColor;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.maxLength)) * 31;
        String str4 = this.dataSourceId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TemplateRect templateRect = this.rect;
        int iHashCode8 = (((((((iHashCode7 + (templateRect == null ? 0 : templateRect.hashCode())) * 31) + this.align.hashCode()) * 31) + this.fonts.hashCode()) * 31) + Boolean.hashCode(this.hideFontOptions)) * 31;
        Float f2 = this.maxFontSize;
        int iHashCode9 = (iHashCode8 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.minFontSize;
        int iHashCode10 = (iHashCode9 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.maxWidth;
        return ((((iHashCode10 + (f4 != null ? f4.hashCode() : 0)) * 31) + Boolean.hashCode(this.changed)) * 31) + Boolean.hashCode(this.supportColor);
    }

    @NotNull
    public final w53<FontChoice> i() {
        return this.fonts;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Float getHeightPx() {
        return this.heightPx;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getHideFontOptions() {
        return this.hideFontOptions;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Float getMaxFontSize() {
        return this.maxFontSize;
    }

    /* renamed from: m, reason: from getter */
    public final int getMaxLength() {
        return this.maxLength;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final Float getMaxWidth() {
        return this.maxWidth;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final Float getMinFontSize() {
        return this.minFontSize;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getSlotName() {
        return this.slotName;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getSupportColor() {
        return this.supportColor;
    }

    @NotNull
    public String toString() {
        return "TextSlot(slotId=" + this.slotId + ", slotName=" + this.slotName + ", relatedId=" + this.relatedId + ", text=" + this.text + ", fontId=" + this.fontId + ", fontWeight=" + this.fontWeight + ", fontSize=" + this.fontSize + ", textColor=" + this.textColor + ", maxLength=" + this.maxLength + ", dataSourceId=" + this.dataSourceId + ", rect=" + this.rect + ", align=" + this.align + ", fonts=" + this.fonts + ", hideFontOptions=" + this.hideFontOptions + ", maxFontSize=" + this.maxFontSize + ", minFontSize=" + this.minFontSize + ", maxWidth=" + this.maxWidth + ", changed=" + this.changed + ", supportColor=" + this.supportColor + ")";
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: v, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final Float getWidthPx() {
        return this.widthPx;
    }
}
