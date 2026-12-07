package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0001DB\u0097\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0018J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b'\u0010(J \u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0018J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b\u0007\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b7\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00108\u001a\u0004\b9\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b:\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b;\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b<\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00106\u001a\u0004\b=\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b>\u0010\u001cR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\b@\u0010&R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010A\u001a\u0004\bB\u0010(¨\u0006E"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeStyleOption;", "", "", "id", "preview", "source", "", "isSmartComposition", "type", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "rect", "background", "supportColor", "defaultColor", "supportFont", "supportWeight", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", "fontStyles", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "pictureLayout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;ZLjava/lang/String;ZZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "component7", "component8", "component9", "component10", "component11", "component12", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "component13", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/lang/String;ZLjava/lang/String;ZZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeStyleOption;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getPreview", "getSource", "Z", "getType", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getRect", "getBackground", "getSupportColor", "getDefaultColor", "getSupportFont", "getSupportWeight", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "getFontStyles", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutOption;", "getPictureLayout", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TimeStyleOption {

    @NotNull
    public static final String TYPE_HOUR_MINUTE = "HOUR_MINUTE";

    @NotNull
    public static final String TYPE_HOUR_MINUTE_SECOND = "HOUR_MINUTE_SECOND";

    @NotNull
    public static final String TYPE_POINTER = "POINTER";

    @SerializedName(alternate = {"backgroud"}, value = "background")
    @Nullable
    private final String background;

    @SerializedName(alternate = {"color"}, value = "defaultColor")
    @Nullable
    private final String defaultColor;

    @SerializedName("fontStyles")
    @NotNull
    private final StylePicker<FontOption> fontStyles;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("isSmartComposition")
    private final boolean isSmartComposition;

    @SerializedName(TtmlNode.TAG_LAYOUT)
    @Nullable
    private final PictureLayoutOption pictureLayout;

    @SerializedName("preview")
    @NotNull
    private final String preview;

    @SerializedName("rect")
    @Nullable
    private final TemplateRect rect;

    @SerializedName("source")
    @NotNull
    private final String source;

    @SerializedName("supportColor")
    private final boolean supportColor;

    @SerializedName("supportFont")
    private final boolean supportFont;

    @SerializedName("supportWeight")
    private final boolean supportWeight;

    @SerializedName("type")
    @NotNull
    private final String type;
    public static final int $stable = 8;

    public TimeStyleOption() {
        this(null, null, null, false, null, null, null, false, null, false, false, null, null, 8191, null);
    }

    public static /* synthetic */ TimeStyleOption copy$default(TimeStyleOption timeStyleOption, String str, String str2, String str3, boolean z, String str4, TemplateRect templateRect, String str5, boolean z2, String str6, boolean z3, boolean z4, StylePicker stylePicker, PictureLayoutOption pictureLayoutOption, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeStyleOption.id;
        }
        return timeStyleOption.copy(str, (i & 2) != 0 ? timeStyleOption.preview : str2, (i & 4) != 0 ? timeStyleOption.source : str3, (i & 8) != 0 ? timeStyleOption.isSmartComposition : z, (i & 16) != 0 ? timeStyleOption.type : str4, (i & 32) != 0 ? timeStyleOption.rect : templateRect, (i & 64) != 0 ? timeStyleOption.background : str5, (i & 128) != 0 ? timeStyleOption.supportColor : z2, (i & 256) != 0 ? timeStyleOption.defaultColor : str6, (i & 512) != 0 ? timeStyleOption.supportFont : z3, (i & 1024) != 0 ? timeStyleOption.supportWeight : z4, (i & 2048) != 0 ? timeStyleOption.fontStyles : stylePicker, (i & 4096) != 0 ? timeStyleOption.pictureLayout : pictureLayoutOption);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getSupportFont() {
        return this.supportFont;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getSupportWeight() {
        return this.supportWeight;
    }

    @NotNull
    public final StylePicker<FontOption> component12() {
        return this.fontStyles;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final PictureLayoutOption getPictureLayout() {
        return this.pictureLayout;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSmartComposition() {
        return this.isSmartComposition;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final TemplateRect getRect() {
        return this.rect;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getSupportColor() {
        return this.supportColor;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getDefaultColor() {
        return this.defaultColor;
    }

    @NotNull
    public final TimeStyleOption copy(@NotNull String id, @NotNull String preview, @NotNull String source, boolean isSmartComposition, @NotNull String type, @Nullable TemplateRect rect, @Nullable String background, boolean supportColor, @Nullable String defaultColor, boolean supportFont, boolean supportWeight, @NotNull StylePicker<FontOption> fontStyles, @Nullable PictureLayoutOption pictureLayout) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fontStyles, "fontStyles");
        return new TimeStyleOption(id, preview, source, isSmartComposition, type, rect, background, supportColor, defaultColor, supportFont, supportWeight, fontStyles, pictureLayout);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeStyleOption)) {
            return false;
        }
        TimeStyleOption timeStyleOption = (TimeStyleOption) other;
        return Intrinsics.areEqual(this.id, timeStyleOption.id) && Intrinsics.areEqual(this.preview, timeStyleOption.preview) && Intrinsics.areEqual(this.source, timeStyleOption.source) && this.isSmartComposition == timeStyleOption.isSmartComposition && Intrinsics.areEqual(this.type, timeStyleOption.type) && Intrinsics.areEqual(this.rect, timeStyleOption.rect) && Intrinsics.areEqual(this.background, timeStyleOption.background) && this.supportColor == timeStyleOption.supportColor && Intrinsics.areEqual(this.defaultColor, timeStyleOption.defaultColor) && this.supportFont == timeStyleOption.supportFont && this.supportWeight == timeStyleOption.supportWeight && Intrinsics.areEqual(this.fontStyles, timeStyleOption.fontStyles) && Intrinsics.areEqual(this.pictureLayout, timeStyleOption.pictureLayout);
    }

    @Nullable
    public final String getBackground() {
        return this.background;
    }

    @Nullable
    public final String getDefaultColor() {
        return this.defaultColor;
    }

    @NotNull
    public final StylePicker<FontOption> getFontStyles() {
        return this.fontStyles;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final PictureLayoutOption getPictureLayout() {
        return this.pictureLayout;
    }

    @NotNull
    public final String getPreview() {
        return this.preview;
    }

    @Nullable
    public final TemplateRect getRect() {
        return this.rect;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    public final boolean getSupportColor() {
        return this.supportColor;
    }

    public final boolean getSupportFont() {
        return this.supportFont;
    }

    public final boolean getSupportWeight() {
        return this.supportWeight;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.preview.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.isSmartComposition)) * 31) + this.type.hashCode()) * 31;
        TemplateRect templateRect = this.rect;
        int iHashCode2 = (iHashCode + (templateRect == null ? 0 : templateRect.hashCode())) * 31;
        String str = this.background;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.supportColor)) * 31;
        String str2 = this.defaultColor;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.supportFont)) * 31) + Boolean.hashCode(this.supportWeight)) * 31) + this.fontStyles.hashCode()) * 31;
        PictureLayoutOption pictureLayoutOption = this.pictureLayout;
        return iHashCode4 + (pictureLayoutOption != null ? pictureLayoutOption.hashCode() : 0);
    }

    public final boolean isSmartComposition() {
        return this.isSmartComposition;
    }

    @NotNull
    public String toString() {
        return "TimeStyleOption(id=" + this.id + ", preview=" + this.preview + ", source=" + this.source + ", isSmartComposition=" + this.isSmartComposition + ", type=" + this.type + ", rect=" + this.rect + ", background=" + this.background + ", supportColor=" + this.supportColor + ", defaultColor=" + this.defaultColor + ", supportFont=" + this.supportFont + ", supportWeight=" + this.supportWeight + ", fontStyles=" + this.fontStyles + ", pictureLayout=" + this.pictureLayout + ")";
    }

    public TimeStyleOption(@NotNull String id, @NotNull String preview, @NotNull String source, boolean z, @NotNull String type, @Nullable TemplateRect templateRect, @Nullable String str, boolean z2, @Nullable String str2, boolean z3, boolean z4, @NotNull StylePicker<FontOption> fontStyles, @Nullable PictureLayoutOption pictureLayoutOption) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fontStyles, "fontStyles");
        this.id = id;
        this.preview = preview;
        this.source = source;
        this.isSmartComposition = z;
        this.type = type;
        this.rect = templateRect;
        this.background = str;
        this.supportColor = z2;
        this.defaultColor = str2;
        this.supportFont = z3;
        this.supportWeight = z4;
        this.fontStyles = fontStyles;
        this.pictureLayout = pictureLayoutOption;
    }

    public /* synthetic */ TimeStyleOption(String str, String str2, String str3, boolean z, String str4, TemplateRect templateRect, String str5, boolean z2, String str6, boolean z3, boolean z4, StylePicker stylePicker, PictureLayoutOption pictureLayoutOption, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z, (i & 16) == 0 ? str4 : "", (i & 32) != 0 ? null : templateRect, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? true : z2, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? true : z3, (i & 1024) == 0 ? z4 : true, (i & 2048) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker, (i & 4096) != 0 ? null : pictureLayoutOption);
    }
}
