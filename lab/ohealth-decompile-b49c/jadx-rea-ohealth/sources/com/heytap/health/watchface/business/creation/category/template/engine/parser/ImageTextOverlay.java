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

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J[\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageTextOverlay;", "", "attribute", "", "text", "color", TtmlNode.ATTR_TTS_FONT_SIZE, "", TtmlNode.ATTR_TTS_FONT_STYLE, "position", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;", "rect", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;)V", "getAttribute", "()Ljava/lang/String;", "getText", "getColor", "getFontSize", "()I", "getFontStyle", "getPosition", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplatePoint;", "getRect", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageTextOverlay {
    public static final int $stable = 0;

    @SerializedName("attribute")
    @Nullable
    private final String attribute;

    @SerializedName("color")
    @Nullable
    private final String color;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_SIZE)
    private final int fontSize;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_STYLE)
    @Nullable
    private final String fontStyle;

    @SerializedName("position")
    @Nullable
    private final TemplatePoint position;

    @SerializedName("rect")
    @Nullable
    private final TemplateRect rect;

    @SerializedName("text")
    @Nullable
    private final String text;

    public ImageTextOverlay() {
        this(null, null, null, 0, null, null, null, 127, null);
    }

    public static /* synthetic */ ImageTextOverlay copy$default(ImageTextOverlay imageTextOverlay, String str, String str2, String str3, int i, String str4, TemplatePoint templatePoint, TemplateRect templateRect, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageTextOverlay.attribute;
        }
        if ((i2 & 2) != 0) {
            str2 = imageTextOverlay.text;
        }
        if ((i2 & 4) != 0) {
            str3 = imageTextOverlay.color;
        }
        if ((i2 & 8) != 0) {
            i = imageTextOverlay.fontSize;
        }
        if ((i2 & 16) != 0) {
            str4 = imageTextOverlay.fontStyle;
        }
        if ((i2 & 32) != 0) {
            templatePoint = imageTextOverlay.position;
        }
        if ((i2 & 64) != 0) {
            templateRect = imageTextOverlay.rect;
        }
        TemplatePoint templatePoint2 = templatePoint;
        TemplateRect templateRect2 = templateRect;
        String str5 = str4;
        String str6 = str3;
        return imageTextOverlay.copy(str, str2, str6, i, str5, templatePoint2, templateRect2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getFontStyle() {
        return this.fontStyle;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final TemplatePoint getPosition() {
        return this.position;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @NotNull
    public final ImageTextOverlay copy(@Nullable String attribute, @Nullable String text, @Nullable String color, int fontSize, @Nullable String fontStyle, @Nullable TemplatePoint position, @Nullable TemplateRect rect) {
        return new ImageTextOverlay(attribute, text, color, fontSize, fontStyle, position, rect);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageTextOverlay)) {
            return false;
        }
        ImageTextOverlay imageTextOverlay = (ImageTextOverlay) other;
        return Intrinsics.areEqual(this.attribute, imageTextOverlay.attribute) && Intrinsics.areEqual(this.text, imageTextOverlay.text) && Intrinsics.areEqual(this.color, imageTextOverlay.color) && this.fontSize == imageTextOverlay.fontSize && Intrinsics.areEqual(this.fontStyle, imageTextOverlay.fontStyle) && Intrinsics.areEqual(this.position, imageTextOverlay.position) && Intrinsics.areEqual(this.rect, imageTextOverlay.rect);
    }

    @Nullable
    public final String getAttribute() {
        return this.attribute;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @Nullable
    public final String getFontStyle() {
        return this.fontStyle;
    }

    @Nullable
    public final TemplatePoint getPosition() {
        return this.position;
    }

    @Nullable
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.attribute;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.fontSize)) * 31;
        String str4 = this.fontStyle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TemplatePoint templatePoint = this.position;
        int iHashCode5 = (iHashCode4 + (templatePoint == null ? 0 : templatePoint.hashCode())) * 31;
        TemplateRect templateRect = this.rect;
        return iHashCode5 + (templateRect != null ? templateRect.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ImageTextOverlay(attribute=" + this.attribute + ", text=" + this.text + ", color=" + this.color + ", fontSize=" + this.fontSize + ", fontStyle=" + this.fontStyle + ", position=" + this.position + ", rect=" + this.rect + ")";
    }

    public ImageTextOverlay(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, @Nullable String str4, @Nullable TemplatePoint templatePoint, @Nullable TemplateRect templateRect) {
        this.attribute = str;
        this.text = str2;
        this.color = str3;
        this.fontSize = i;
        this.fontStyle = str4;
        this.position = templatePoint;
        this.rect = templateRect;
    }

    public /* synthetic */ ImageTextOverlay(String str, String str2, String str3, int i, String str4, TemplatePoint templatePoint, TemplateRect templateRect, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : templatePoint, (i2 & 64) != 0 ? null : templateRect);
    }
}
