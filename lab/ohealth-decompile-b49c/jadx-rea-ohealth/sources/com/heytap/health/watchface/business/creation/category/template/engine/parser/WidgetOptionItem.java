package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJf\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionItem;", "", "providerId", "", "nameId", "", "preview", "enabled", "", FontOption.TYPE_FONT, "color", "align", "textSize", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getProviderId", "()I", "getNameId", "()Ljava/lang/String;", "getPreview", "getEnabled", "()Z", "getFont", "getColor", "getAlign", "getTextSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionItem;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WidgetOptionItem {
    public static final int $stable = 0;

    @SerializedName("align")
    @Nullable
    private final String align;

    @SerializedName("color")
    @Nullable
    private final String color;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName(FontOption.TYPE_FONT)
    @Nullable
    private final String font;

    @SerializedName("nameId")
    @NotNull
    private final String nameId;

    @SerializedName("preview")
    @NotNull
    private final String preview;

    @SerializedName("providerId")
    private final int providerId;

    @SerializedName("textSize")
    @Nullable
    private final Integer textSize;

    public WidgetOptionItem() {
        this(0, null, null, false, null, null, null, null, 255, null);
    }

    public static /* synthetic */ WidgetOptionItem copy$default(WidgetOptionItem widgetOptionItem, int i, String str, String str2, boolean z, String str3, String str4, String str5, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = widgetOptionItem.providerId;
        }
        if ((i2 & 2) != 0) {
            str = widgetOptionItem.nameId;
        }
        if ((i2 & 4) != 0) {
            str2 = widgetOptionItem.preview;
        }
        if ((i2 & 8) != 0) {
            z = widgetOptionItem.enabled;
        }
        if ((i2 & 16) != 0) {
            str3 = widgetOptionItem.font;
        }
        if ((i2 & 32) != 0) {
            str4 = widgetOptionItem.color;
        }
        if ((i2 & 64) != 0) {
            str5 = widgetOptionItem.align;
        }
        if ((i2 & 128) != 0) {
            num = widgetOptionItem.textSize;
        }
        String str6 = str5;
        Integer num2 = num;
        String str7 = str3;
        String str8 = str4;
        return widgetOptionItem.copy(i, str, str2, z, str7, str8, str6, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Integer getTextSize() {
        return this.textSize;
    }

    @NotNull
    public final WidgetOptionItem copy(int providerId, @NotNull String nameId, @NotNull String preview, boolean enabled, @Nullable String font, @Nullable String color, @Nullable String align, @Nullable Integer textSize) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new WidgetOptionItem(providerId, nameId, preview, enabled, font, color, align, textSize);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetOptionItem)) {
            return false;
        }
        WidgetOptionItem widgetOptionItem = (WidgetOptionItem) other;
        return this.providerId == widgetOptionItem.providerId && Intrinsics.areEqual(this.nameId, widgetOptionItem.nameId) && Intrinsics.areEqual(this.preview, widgetOptionItem.preview) && this.enabled == widgetOptionItem.enabled && Intrinsics.areEqual(this.font, widgetOptionItem.font) && Intrinsics.areEqual(this.color, widgetOptionItem.color) && Intrinsics.areEqual(this.align, widgetOptionItem.align) && Intrinsics.areEqual(this.textSize, widgetOptionItem.textSize);
    }

    @Nullable
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final String getFont() {
        return this.font;
    }

    @NotNull
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final String getPreview() {
        return this.preview;
    }

    public final int getProviderId() {
        return this.providerId;
    }

    @Nullable
    public final Integer getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.providerId) * 31) + this.nameId.hashCode()) * 31) + this.preview.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.font;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.color;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.align;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.textSize;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WidgetOptionItem(providerId=" + this.providerId + ", nameId=" + this.nameId + ", preview=" + this.preview + ", enabled=" + this.enabled + ", font=" + this.font + ", color=" + this.color + ", align=" + this.align + ", textSize=" + this.textSize + ")";
    }

    public WidgetOptionItem(int i, @NotNull String nameId, @NotNull String preview, boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.providerId = i;
        this.nameId = nameId;
        this.preview = preview;
        this.enabled = z;
        this.font = str;
        this.color = str2;
        this.align = str3;
        this.textSize = num;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ WidgetOptionItem(int r2, java.lang.String r3, java.lang.String r4, boolean r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.Integer r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L5
            r2 = 0
        L5:
            r11 = r10 & 2
            java.lang.String r0 = ""
            if (r11 == 0) goto Lc
            r3 = r0
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L11
            r4 = r0
        L11:
            r11 = r10 & 8
            if (r11 == 0) goto L16
            r5 = 1
        L16:
            r11 = r10 & 16
            r0 = 0
            if (r11 == 0) goto L1c
            r6 = r0
        L1c:
            r11 = r10 & 32
            if (r11 == 0) goto L21
            r7 = r0
        L21:
            r11 = r10 & 64
            if (r11 == 0) goto L26
            r8 = r0
        L26:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L34
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3d
        L34:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3d:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetOptionItem.<init>(int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
