package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0088\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0016J\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b3\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001dR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b9\u0010!R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b:\u0010\u0016R\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b;\u0010\u0019R\u0014\u0010?\u001a\u00020<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "", "dof", "drawableLeft", "drawableRight", "", "drawableSpacing", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextContentItem;", DataCollection.CONTENT, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ColorOption;", "colorStyle", "forceTintColor", "forceNoTint", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "()Ljava/util/List;", "component8", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;Ljava/lang/String;Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "toString", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "Z", "getDof", "getDrawableLeft", "getDrawableRight", "Ljava/lang/Integer;", "getDrawableSpacing", "Ljava/util/List;", "getContent", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "getColorStyle", "getForceTintColor", "getForceNoTint", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TextElement extends a {
    public static final int $stable = 8;

    @SerializedName("colorStyle")
    @NotNull
    private final StylePicker<ColorOption> colorStyle;

    @SerializedName(DataCollection.CONTENT)
    @NotNull
    private final List<TextContentItem> content;

    @SerializedName("dof")
    private final boolean dof;

    @SerializedName("drawableLeft")
    @Nullable
    private final String drawableLeft;

    @SerializedName("drawableRight")
    @Nullable
    private final String drawableRight;

    @SerializedName("drawableSpacing")
    @Nullable
    private final Integer drawableSpacing;

    @SerializedName("forceNoTint")
    private final boolean forceNoTint;

    @SerializedName("forceTintColor")
    @Nullable
    private final String forceTintColor;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;

    public TextElement() {
        this(null, null, false, null, null, null, null, null, null, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ TextElement copy$default(TextElement textElement, String str, String str2, boolean z, String str3, String str4, Integer num, List list, StylePicker stylePicker, String str5, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = textElement.id;
        }
        if ((i & 2) != 0) {
            str2 = textElement.titleId;
        }
        if ((i & 4) != 0) {
            z = textElement.dof;
        }
        if ((i & 8) != 0) {
            str3 = textElement.drawableLeft;
        }
        if ((i & 16) != 0) {
            str4 = textElement.drawableRight;
        }
        if ((i & 32) != 0) {
            num = textElement.drawableSpacing;
        }
        if ((i & 64) != 0) {
            list = textElement.content;
        }
        if ((i & 128) != 0) {
            stylePicker = textElement.colorStyle;
        }
        if ((i & 256) != 0) {
            str5 = textElement.forceTintColor;
        }
        if ((i & 512) != 0) {
            z2 = textElement.forceNoTint;
        }
        String str6 = str5;
        boolean z3 = z2;
        List list2 = list;
        StylePicker stylePicker2 = stylePicker;
        String str7 = str4;
        Integer num2 = num;
        return textElement.copy(str, str2, z, str3, str7, num2, list2, stylePicker2, str6, z3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getForceNoTint() {
        return this.forceNoTint;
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

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getDrawableLeft() {
        return this.drawableLeft;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getDrawableRight() {
        return this.drawableRight;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getDrawableSpacing() {
        return this.drawableSpacing;
    }

    @NotNull
    public final List<TextContentItem> component7() {
        return this.content;
    }

    @NotNull
    public final StylePicker<ColorOption> component8() {
        return this.colorStyle;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getForceTintColor() {
        return this.forceTintColor;
    }

    @NotNull
    public final TextElement copy(@NotNull String id, @NotNull String titleId, boolean dof, @Nullable String drawableLeft, @Nullable String drawableRight, @Nullable Integer drawableSpacing, @NotNull List<TextContentItem> content, @NotNull StylePicker<ColorOption> colorStyle, @Nullable String forceTintColor, boolean forceNoTint) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        return new TextElement(id, titleId, dof, drawableLeft, drawableRight, drawableSpacing, content, colorStyle, forceTintColor, forceNoTint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextElement)) {
            return false;
        }
        TextElement textElement = (TextElement) other;
        return Intrinsics.areEqual(this.id, textElement.id) && Intrinsics.areEqual(this.titleId, textElement.titleId) && this.dof == textElement.dof && Intrinsics.areEqual(this.drawableLeft, textElement.drawableLeft) && Intrinsics.areEqual(this.drawableRight, textElement.drawableRight) && Intrinsics.areEqual(this.drawableSpacing, textElement.drawableSpacing) && Intrinsics.areEqual(this.content, textElement.content) && Intrinsics.areEqual(this.colorStyle, textElement.colorStyle) && Intrinsics.areEqual(this.forceTintColor, textElement.forceTintColor) && this.forceNoTint == textElement.forceNoTint;
    }

    @NotNull
    public final StylePicker<ColorOption> getColorStyle() {
        return this.colorStyle;
    }

    @NotNull
    public final List<TextContentItem> getContent() {
        return this.content;
    }

    public final boolean getDof() {
        return this.dof;
    }

    @Nullable
    public final String getDrawableLeft() {
        return this.drawableLeft;
    }

    @Nullable
    public final String getDrawableRight() {
        return this.drawableRight;
    }

    @Nullable
    public final Integer getDrawableSpacing() {
        return this.drawableSpacing;
    }

    public final boolean getForceNoTint() {
        return this.forceNoTint;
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

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getTitleId() {
        return this.titleId;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public TemplateElementType getType() {
        return TemplateElementType.TEXT;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31) + Boolean.hashCode(this.dof)) * 31;
        String str = this.drawableLeft;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.drawableRight;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.drawableSpacing;
        int iHashCode4 = (((((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.content.hashCode()) * 31) + this.colorStyle.hashCode()) * 31;
        String str3 = this.forceTintColor;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.forceNoTint);
    }

    @NotNull
    public String toString() {
        return "TextElement(id=" + this.id + ", titleId=" + this.titleId + ", dof=" + this.dof + ", drawableLeft=" + this.drawableLeft + ", drawableRight=" + this.drawableRight + ", drawableSpacing=" + this.drawableSpacing + ", content=" + this.content + ", colorStyle=" + this.colorStyle + ", forceTintColor=" + this.forceTintColor + ", forceNoTint=" + this.forceNoTint + ")";
    }

    public /* synthetic */ TextElement(String str, String str2, boolean z, String str3, String str4, Integer num, List list, StylePicker stylePicker, String str5, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? new StylePicker(null, null, null, null, null, 31, null) : stylePicker, (i & 256) == 0 ? str5 : null, (i & 512) != 0 ? false : z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextElement(@NotNull String id, @NotNull String titleId, boolean z, @Nullable String str, @Nullable String str2, @Nullable Integer num, @NotNull List<TextContentItem> content, @NotNull StylePicker<ColorOption> colorStyle, @Nullable String str3, boolean z2) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(colorStyle, "colorStyle");
        this.id = id;
        this.titleId = titleId;
        this.dof = z;
        this.drawableLeft = str;
        this.drawableRight = str2;
        this.drawableSpacing = num;
        this.content = content;
        this.colorStyle = colorStyle;
        this.forceTintColor = str3;
        this.forceNoTint = z2;
    }
}
