package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\t\u00109\u001a\u00020\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0013HÆ\u0003JÒ\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\u00132\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u000bHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0016\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0010\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b.\u0010#R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b/\u0010#R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b0\u0010#R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0016\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-¨\u0006J"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextContentItem;", "", "relatedId", "", "nameId", "slotName", "text", TtmlNode.ATTR_TTS_FONT_STYLE, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "", TtmlNode.ATTR_TTS_FONT_SIZE, "textColor", "rect", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "maxLength", "dataSourceId", "changed", "", "maxFontSize", "minFontSize", "maxWidth", "align", "supportColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/Integer;ILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;ILjava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getRelatedId", "()Ljava/lang/String;", "getNameId", "getSlotName", "getText", "getFontStyle", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "getFontWeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFontSize", "()I", "getTextColor", "getRect", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getMaxLength", "getDataSourceId", "getChanged", "()Z", "getMaxFontSize", "getMinFontSize", "getMaxWidth", "getAlign", "getSupportColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/Integer;ILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;ILjava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextContentItem;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TextContentItem {
    public static final int $stable = 8;

    @SerializedName("align")
    @NotNull
    private final String align;

    @SerializedName("changed")
    private final boolean changed;

    @SerializedName("dataSourceId")
    @Nullable
    private final String dataSourceId;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_SIZE)
    private final int fontSize;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_STYLE)
    @Nullable
    private final StylePicker<FontOption> fontStyle;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_WEIGHT)
    @Nullable
    private final Integer fontWeight;

    @SerializedName("maxFontSize")
    @Nullable
    private final Integer maxFontSize;

    @SerializedName("maxLength")
    private final int maxLength;

    @SerializedName("maxWidth")
    @Nullable
    private final Integer maxWidth;

    @SerializedName("minFontSize")
    @Nullable
    private final Integer minFontSize;

    @SerializedName("nameId")
    @Nullable
    private final String nameId;

    @SerializedName("rect")
    @Nullable
    private final TemplateRect rect;

    @SerializedName("relatedId")
    @Nullable
    private final String relatedId;

    @SerializedName("slotName")
    @NotNull
    private final String slotName;

    @SerializedName("supportColor")
    private final boolean supportColor;

    @SerializedName("text")
    @NotNull
    private final String text;

    @SerializedName("textColor")
    @Nullable
    private final String textColor;

    public TextContentItem() {
        this(null, null, null, null, null, null, 0, null, null, 0, null, false, null, null, null, null, false, 131071, null);
    }

    public static /* synthetic */ TextContentItem copy$default(TextContentItem textContentItem, String str, String str2, String str3, String str4, StylePicker stylePicker, Integer num, int i, String str5, TemplateRect templateRect, int i2, String str6, boolean z, Integer num2, Integer num3, Integer num4, String str7, boolean z2, int i3, Object obj) {
        boolean z3;
        String str8;
        String str9;
        TextContentItem textContentItem2;
        Integer num5;
        String str10;
        String str11;
        String str12;
        StylePicker stylePicker2;
        Integer num6;
        int i4;
        String str13;
        TemplateRect templateRect2;
        int i5;
        String str14;
        boolean z4;
        Integer num7;
        Integer num8;
        String str15 = (i3 & 1) != 0 ? textContentItem.relatedId : str;
        String str16 = (i3 & 2) != 0 ? textContentItem.nameId : str2;
        String str17 = (i3 & 4) != 0 ? textContentItem.slotName : str3;
        String str18 = (i3 & 8) != 0 ? textContentItem.text : str4;
        StylePicker stylePicker3 = (i3 & 16) != 0 ? textContentItem.fontStyle : stylePicker;
        Integer num9 = (i3 & 32) != 0 ? textContentItem.fontWeight : num;
        int i6 = (i3 & 64) != 0 ? textContentItem.fontSize : i;
        String str19 = (i3 & 128) != 0 ? textContentItem.textColor : str5;
        TemplateRect templateRect3 = (i3 & 256) != 0 ? textContentItem.rect : templateRect;
        int i7 = (i3 & 512) != 0 ? textContentItem.maxLength : i2;
        String str20 = (i3 & 1024) != 0 ? textContentItem.dataSourceId : str6;
        boolean z5 = (i3 & 2048) != 0 ? textContentItem.changed : z;
        Integer num10 = (i3 & 4096) != 0 ? textContentItem.maxFontSize : num2;
        Integer num11 = (i3 & 8192) != 0 ? textContentItem.minFontSize : num3;
        String str21 = str15;
        Integer num12 = (i3 & 16384) != 0 ? textContentItem.maxWidth : num4;
        String str22 = (i3 & 32768) != 0 ? textContentItem.align : str7;
        if ((i3 & 65536) != 0) {
            str8 = str22;
            z3 = textContentItem.supportColor;
            num5 = num12;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            stylePicker2 = stylePicker3;
            num6 = num9;
            i4 = i6;
            str13 = str19;
            templateRect2 = templateRect3;
            i5 = i7;
            str14 = str20;
            z4 = z5;
            num7 = num10;
            num8 = num11;
            str9 = str21;
            textContentItem2 = textContentItem;
        } else {
            z3 = z2;
            str8 = str22;
            str9 = str21;
            textContentItem2 = textContentItem;
            num5 = num12;
            str10 = str16;
            str11 = str17;
            str12 = str18;
            stylePicker2 = stylePicker3;
            num6 = num9;
            i4 = i6;
            str13 = str19;
            templateRect2 = templateRect3;
            i5 = i7;
            str14 = str20;
            z4 = z5;
            num7 = num10;
            num8 = num11;
        }
        return textContentItem2.copy(str9, str10, str11, str12, stylePicker2, num6, i4, str13, templateRect2, i5, str14, z4, num7, num8, num5, str8, z3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getRelatedId() {
        return this.relatedId;
    }

    /* renamed from: component10, reason: from getter */
    public final int getMaxLength() {
        return this.maxLength;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getChanged() {
        return this.changed;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getMaxFontSize() {
        return this.maxFontSize;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getMinFontSize() {
        return this.minFontSize;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getMaxWidth() {
        return this.maxWidth;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getSupportColor() {
        return this.supportColor;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSlotName() {
        return this.slotName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final StylePicker<FontOption> component5() {
        return this.fontStyle;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    /* renamed from: component7, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @NotNull
    public final TextContentItem copy(@Nullable String relatedId, @Nullable String nameId, @NotNull String slotName, @NotNull String text, @Nullable StylePicker<FontOption> fontStyle, @Nullable Integer fontWeight, int fontSize, @Nullable String textColor, @Nullable TemplateRect rect, int maxLength, @Nullable String dataSourceId, boolean changed, @Nullable Integer maxFontSize, @Nullable Integer minFontSize, @Nullable Integer maxWidth, @NotNull String align, boolean supportColor) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        return new TextContentItem(relatedId, nameId, slotName, text, fontStyle, fontWeight, fontSize, textColor, rect, maxLength, dataSourceId, changed, maxFontSize, minFontSize, maxWidth, align, supportColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextContentItem)) {
            return false;
        }
        TextContentItem textContentItem = (TextContentItem) other;
        return Intrinsics.areEqual(this.relatedId, textContentItem.relatedId) && Intrinsics.areEqual(this.nameId, textContentItem.nameId) && Intrinsics.areEqual(this.slotName, textContentItem.slotName) && Intrinsics.areEqual(this.text, textContentItem.text) && Intrinsics.areEqual(this.fontStyle, textContentItem.fontStyle) && Intrinsics.areEqual(this.fontWeight, textContentItem.fontWeight) && this.fontSize == textContentItem.fontSize && Intrinsics.areEqual(this.textColor, textContentItem.textColor) && Intrinsics.areEqual(this.rect, textContentItem.rect) && this.maxLength == textContentItem.maxLength && Intrinsics.areEqual(this.dataSourceId, textContentItem.dataSourceId) && this.changed == textContentItem.changed && Intrinsics.areEqual(this.maxFontSize, textContentItem.maxFontSize) && Intrinsics.areEqual(this.minFontSize, textContentItem.minFontSize) && Intrinsics.areEqual(this.maxWidth, textContentItem.maxWidth) && Intrinsics.areEqual(this.align, textContentItem.align) && this.supportColor == textContentItem.supportColor;
    }

    @NotNull
    public final String getAlign() {
        return this.align;
    }

    public final boolean getChanged() {
        return this.changed;
    }

    @Nullable
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @Nullable
    public final StylePicker<FontOption> getFontStyle() {
        return this.fontStyle;
    }

    @Nullable
    public final Integer getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final Integer getMaxFontSize() {
        return this.maxFontSize;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    @Nullable
    public final Integer getMaxWidth() {
        return this.maxWidth;
    }

    @Nullable
    public final Integer getMinFontSize() {
        return this.minFontSize;
    }

    @Nullable
    public final String getNameId() {
        return this.nameId;
    }

    @Nullable
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    public final String getRelatedId() {
        return this.relatedId;
    }

    @NotNull
    public final String getSlotName() {
        return this.slotName;
    }

    public final boolean getSupportColor() {
        return this.supportColor;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.relatedId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nameId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.slotName.hashCode()) * 31) + this.text.hashCode()) * 31;
        StylePicker<FontOption> stylePicker = this.fontStyle;
        int iHashCode3 = (iHashCode2 + (stylePicker == null ? 0 : stylePicker.hashCode())) * 31;
        Integer num = this.fontWeight;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.fontSize)) * 31;
        String str3 = this.textColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TemplateRect templateRect = this.rect;
        int iHashCode6 = (((iHashCode5 + (templateRect == null ? 0 : templateRect.hashCode())) * 31) + Integer.hashCode(this.maxLength)) * 31;
        String str4 = this.dataSourceId;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.changed)) * 31;
        Integer num2 = this.maxFontSize;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.minFontSize;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.maxWidth;
        return ((((iHashCode9 + (num4 != null ? num4.hashCode() : 0)) * 31) + this.align.hashCode()) * 31) + Boolean.hashCode(this.supportColor);
    }

    @NotNull
    public String toString() {
        return "TextContentItem(relatedId=" + this.relatedId + ", nameId=" + this.nameId + ", slotName=" + this.slotName + ", text=" + this.text + ", fontStyle=" + this.fontStyle + ", fontWeight=" + this.fontWeight + ", fontSize=" + this.fontSize + ", textColor=" + this.textColor + ", rect=" + this.rect + ", maxLength=" + this.maxLength + ", dataSourceId=" + this.dataSourceId + ", changed=" + this.changed + ", maxFontSize=" + this.maxFontSize + ", minFontSize=" + this.minFontSize + ", maxWidth=" + this.maxWidth + ", align=" + this.align + ", supportColor=" + this.supportColor + ")";
    }

    public TextContentItem(@Nullable String str, @Nullable String str2, @NotNull String slotName, @NotNull String text, @Nullable StylePicker<FontOption> stylePicker, @Nullable Integer num, int i, @Nullable String str3, @Nullable TemplateRect templateRect, int i2, @Nullable String str4, boolean z, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @NotNull String align, boolean z2) {
        Intrinsics.checkNotNullParameter(slotName, "slotName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(align, "align");
        this.relatedId = str;
        this.nameId = str2;
        this.slotName = slotName;
        this.text = text;
        this.fontStyle = stylePicker;
        this.fontWeight = num;
        this.fontSize = i;
        this.textColor = str3;
        this.rect = templateRect;
        this.maxLength = i2;
        this.dataSourceId = str4;
        this.changed = z;
        this.maxFontSize = num2;
        this.minFontSize = num3;
        this.maxWidth = num4;
        this.align = align;
        this.supportColor = z2;
    }

    public /* synthetic */ TextContentItem(String str, String str2, String str3, String str4, StylePicker stylePicker, Integer num, int i, String str5, TemplateRect templateRect, int i2, String str6, boolean z, Integer num2, Integer num3, Integer num4, String str7, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) == 0 ? str4 : "", (i3 & 16) != 0 ? null : stylePicker, (i3 & 32) != 0 ? null : num, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : templateRect, (i3 & 512) != 0 ? 6 : i2, (i3 & 1024) != 0 ? null : str6, (i3 & 2048) != 0 ? false : z, (i3 & 4096) != 0 ? null : num2, (i3 & 8192) != 0 ? null : num3, (i3 & 16384) != 0 ? null : num4, (i3 & 32768) != 0 ? FontOption.ALIGN_CENTER : str7, (i3 & 65536) != 0 ? false : z2);
    }
}
