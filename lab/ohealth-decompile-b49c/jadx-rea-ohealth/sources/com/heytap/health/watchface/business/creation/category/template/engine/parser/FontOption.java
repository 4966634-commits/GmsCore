package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014JV\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b#\u0010\u000eR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0014R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b&\u0010\u0014¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", "", "", "id", "value", "type", FontOption.TYPE_FONT, "align", "", "baseLine", "textSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FontOption;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getValue", "getType", "getFont", "getAlign", "I", "getBaseLine", "getTextSize", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FontOption {
    public static final int $stable = 0;

    @NotNull
    public static final String ALIGN_CENTER = "CENTER";

    @NotNull
    public static final String ALIGN_LEFT = "LEFT";

    @NotNull
    public static final String ALIGN_RIGHT = "RIGHT";

    @NotNull
    public static final String TYPE_FONT = "font";

    @NotNull
    public static final String TYPE_PICTURE = "picture";

    @SerializedName("align")
    @NotNull
    private final String align;

    @SerializedName("baseLine")
    private final int baseLine;

    @SerializedName(TYPE_FONT)
    @NotNull
    private final String font;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("textSize")
    private final int textSize;

    @SerializedName("type")
    @NotNull
    private final String type;

    @SerializedName("value")
    @NotNull
    private final String value;

    public FontOption() {
        this(null, null, null, null, null, 0, 0, 127, null);
    }

    public static /* synthetic */ FontOption copy$default(FontOption fontOption, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = fontOption.id;
        }
        if ((i3 & 2) != 0) {
            str2 = fontOption.value;
        }
        if ((i3 & 4) != 0) {
            str3 = fontOption.type;
        }
        if ((i3 & 8) != 0) {
            str4 = fontOption.font;
        }
        if ((i3 & 16) != 0) {
            str5 = fontOption.align;
        }
        if ((i3 & 32) != 0) {
            i = fontOption.baseLine;
        }
        if ((i3 & 64) != 0) {
            i2 = fontOption.textSize;
        }
        int i4 = i;
        int i5 = i2;
        String str6 = str5;
        String str7 = str3;
        return fontOption.copy(str, str2, str7, str4, str6, i4, i5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* renamed from: component6, reason: from getter */
    public final int getBaseLine() {
        return this.baseLine;
    }

    /* renamed from: component7, reason: from getter */
    public final int getTextSize() {
        return this.textSize;
    }

    @NotNull
    public final FontOption copy(@NotNull String id, @NotNull String value, @NotNull String type, @NotNull String font, @NotNull String align, int baseLine, int textSize) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(align, "align");
        return new FontOption(id, value, type, font, align, baseLine, textSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontOption)) {
            return false;
        }
        FontOption fontOption = (FontOption) other;
        return Intrinsics.areEqual(this.id, fontOption.id) && Intrinsics.areEqual(this.value, fontOption.value) && Intrinsics.areEqual(this.type, fontOption.type) && Intrinsics.areEqual(this.font, fontOption.font) && Intrinsics.areEqual(this.align, fontOption.align) && this.baseLine == fontOption.baseLine && this.textSize == fontOption.textSize;
    }

    @NotNull
    public final String getAlign() {
        return this.align;
    }

    public final int getBaseLine() {
        return this.baseLine;
    }

    @NotNull
    public final String getFont() {
        return this.font;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.value.hashCode()) * 31) + this.type.hashCode()) * 31) + this.font.hashCode()) * 31) + this.align.hashCode()) * 31) + Integer.hashCode(this.baseLine)) * 31) + Integer.hashCode(this.textSize);
    }

    @NotNull
    public String toString() {
        return "FontOption(id=" + this.id + ", value=" + this.value + ", type=" + this.type + ", font=" + this.font + ", align=" + this.align + ", baseLine=" + this.baseLine + ", textSize=" + this.textSize + ")";
    }

    public FontOption(@NotNull String id, @NotNull String value, @NotNull String type, @NotNull String font, @NotNull String align, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(font, "font");
        Intrinsics.checkNotNullParameter(align, "align");
        this.id = id;
        this.value = value;
        this.type = type;
        this.font = font;
        this.align = align;
        this.baseLine = i;
        this.textSize = i2;
    }

    public /* synthetic */ FontOption(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? TYPE_FONT : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? ALIGN_CENTER : str5, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2);
    }
}
