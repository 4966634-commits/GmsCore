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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014Jz\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0017R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0019R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b/\u0010\u0019R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b0\u0010\u0019R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b1\u0010\u0019R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b2\u0010\u0014R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "", "dof", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeStyleOption;", "timeStyles", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", TtmlNode.ATTR_TTS_FONT_STYLE, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontWeightOption;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ColorOption;", "colorStyle", "forceTintColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "toString", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "Z", "getDof", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "getTimeStyles", "getFontStyle", "getFontWeight", "getColorStyle", "getForceTintColor", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TimeElement extends a {
    public static final int $stable = 8;

    @SerializedName("colorStyle")
    @NotNull
    private final StylePicker<ColorOption> colorStyle;

    @SerializedName("dof")
    private final boolean dof;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_STYLE)
    @NotNull
    private final StylePicker<FontOption> fontStyle;

    @SerializedName(TtmlNode.ATTR_TTS_FONT_WEIGHT)
    @NotNull
    private final StylePicker<FontWeightOption> fontWeight;

    @SerializedName("forceTintColor")
    @Nullable
    private final String forceTintColor;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("timeStyles")
    @NotNull
    private final StylePicker<TimeStyleOption> timeStyles;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;

    public TimeElement() {
        this(null, null, false, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ TimeElement copy$default(TimeElement timeElement, String str, String str2, boolean z, StylePicker stylePicker, StylePicker stylePicker2, StylePicker stylePicker3, StylePicker stylePicker4, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeElement.id;
        }
        if ((i & 2) != 0) {
            str2 = timeElement.titleId;
        }
        if ((i & 4) != 0) {
            z = timeElement.dof;
        }
        if ((i & 8) != 0) {
            stylePicker = timeElement.timeStyles;
        }
        if ((i & 16) != 0) {
            stylePicker2 = timeElement.fontStyle;
        }
        if ((i & 32) != 0) {
            stylePicker3 = timeElement.fontWeight;
        }
        if ((i & 64) != 0) {
            stylePicker4 = timeElement.colorStyle;
        }
        if ((i & 128) != 0) {
            str3 = timeElement.forceTintColor;
        }
        StylePicker stylePicker5 = stylePicker4;
        String str4 = str3;
        StylePicker stylePicker6 = stylePicker2;
        StylePicker stylePicker7 = stylePicker3;
        return timeElement.copy(str, str2, z, stylePicker, stylePicker6, stylePicker7, stylePicker5, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitleId() {
        return this.titleId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getDof() {
        return this.dof;
    }

    @NotNull
    public final StylePicker<TimeStyleOption> component4() {
        return this.timeStyles;
    }

    @NotNull
    public final StylePicker<FontOption> component5() {
        return this.fontStyle;
    }

    @NotNull
    public final StylePicker<FontWeightOption> component6() {
        return this.fontWeight;
    }

    @NotNull
    public final StylePicker<ColorOption> component7() {
        return this.colorStyle;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getForceTintColor() {
        return this.forceTintColor;
    }

    @NotNull
    public final TimeElement copy(@NotNull String id, @NotNull String titleId, boolean dof, @NotNull StylePicker<TimeStyleOption> timeStyles, @NotNull StylePicker<FontOption> fontStyle, @NotNull StylePicker<FontWeightOption> fontWeight, @NotNull StylePicker<ColorOption> colorStyle, @Nullable String forceTintColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(timeStyles, "timeStyles");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        return new TimeElement(id, titleId, dof, timeStyles, fontStyle, fontWeight, colorStyle, forceTintColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeElement)) {
            return false;
        }
        TimeElement timeElement = (TimeElement) other;
        return Intrinsics.areEqual(this.id, timeElement.id) && Intrinsics.areEqual(this.titleId, timeElement.titleId) && this.dof == timeElement.dof && Intrinsics.areEqual(this.timeStyles, timeElement.timeStyles) && Intrinsics.areEqual(this.fontStyle, timeElement.fontStyle) && Intrinsics.areEqual(this.fontWeight, timeElement.fontWeight) && Intrinsics.areEqual(this.colorStyle, timeElement.colorStyle) && Intrinsics.areEqual(this.forceTintColor, timeElement.forceTintColor);
    }

    @NotNull
    public final StylePicker<ColorOption> getColorStyle() {
        return this.colorStyle;
    }

    public final boolean getDof() {
        return this.dof;
    }

    @NotNull
    public final StylePicker<FontOption> getFontStyle() {
        return this.fontStyle;
    }

    @NotNull
    public final StylePicker<FontWeightOption> getFontWeight() {
        return this.fontWeight;
    }

    @Nullable
    public final String getForceTintColor() {
        return this.forceTintColor;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final StylePicker<TimeStyleOption> getTimeStyles() {
        return this.timeStyles;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getTitleId() {
        return this.titleId;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public TemplateElementType getType() {
        return TemplateElementType.TIME;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31) + Boolean.hashCode(this.dof)) * 31) + this.timeStyles.hashCode()) * 31) + this.fontStyle.hashCode()) * 31) + this.fontWeight.hashCode()) * 31) + this.colorStyle.hashCode()) * 31;
        String str = this.forceTintColor;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TimeElement(id=" + this.id + ", titleId=" + this.titleId + ", dof=" + this.dof + ", timeStyles=" + this.timeStyles + ", fontStyle=" + this.fontStyle + ", fontWeight=" + this.fontWeight + ", colorStyle=" + this.colorStyle + ", forceTintColor=" + this.forceTintColor + ")";
    }

    public /* synthetic */ TimeElement(String str, String str2, boolean z, StylePicker stylePicker, StylePicker stylePicker2, StylePicker stylePicker3, StylePicker stylePicker4, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? true : z, (i & 8) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker, (i & 16) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker2, (i & 32) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker3, (i & 64) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker4, (i & 128) != 0 ? null : str3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeElement(@NotNull String id, @NotNull String titleId, boolean z, @NotNull StylePicker<TimeStyleOption> timeStyles, @NotNull StylePicker<FontOption> fontStyle, @NotNull StylePicker<FontWeightOption> fontWeight, @NotNull StylePicker<ColorOption> colorStyle, @Nullable String str) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(timeStyles, "timeStyles");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        this.id = id;
        this.titleId = titleId;
        this.dof = z;
        this.timeStyles = timeStyles;
        this.fontStyle = fontStyle;
        this.fontWeight = fontWeight;
        this.colorStyle = colorStyle;
        this.forceTintColor = str;
    }
}
