package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J²\u0001\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b-\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b.\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b)\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b'\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010#\u001a\u0004\b5\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b0\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b1\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b6\u0010\u001fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b/\u0010\u001fR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\b,\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/x4n;", "", "", "slotId", "nameId", "widgetId", "", "providerId", "providerNameId", FontOption.TYPE_FONT, "color", "align", "textSize", "previewPath", "positionX", "positionY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IIIIZ)V", "tintColor", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "q", "(Ljava/lang/Integer;)Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IIIIZ)Lcom/oplus/aiunit/vision/x4n;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "b", "getNameId", "c", "o", "d", "I", "k", "e", CmcdData.STREAM_TYPE_LIVE, "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Integer;", "n", "()Ljava/lang/Integer;", "j", TtmlNode.TAG_P, "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateUiState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateUiState.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateWidgetSlotState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.x4n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateWidgetSlotState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nameId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String widgetId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int providerId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String providerNameId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String font;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String color;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String align;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer textSize;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewPath;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int positionX;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int positionY;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public TemplateWidgetSlotState() {
        this(null, null, null, 0, null, null, null, null, null, null, 0, 0, 0, 0, false, 32767, null);
    }

    @NotNull
    public final TemplateWidgetSlotState a(@NotNull String slotId, @NotNull String nameId, @NotNull String widgetId, int providerId, @Nullable String providerNameId, @Nullable String font, @Nullable String color, @Nullable String align, @Nullable Integer textSize, @Nullable String previewPath, int positionX, int positionY, int width, int height, boolean enabled) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        return new TemplateWidgetSlotState(slotId, nameId, widgetId, providerId, providerNameId, font, color, align, textSize, previewPath, positionX, positionY, width, height, enabled);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateWidgetSlotState)) {
            return false;
        }
        TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) other;
        return Intrinsics.areEqual(this.slotId, templateWidgetSlotState.slotId) && Intrinsics.areEqual(this.nameId, templateWidgetSlotState.nameId) && Intrinsics.areEqual(this.widgetId, templateWidgetSlotState.widgetId) && this.providerId == templateWidgetSlotState.providerId && Intrinsics.areEqual(this.providerNameId, templateWidgetSlotState.providerNameId) && Intrinsics.areEqual(this.font, templateWidgetSlotState.font) && Intrinsics.areEqual(this.color, templateWidgetSlotState.color) && Intrinsics.areEqual(this.align, templateWidgetSlotState.align) && Intrinsics.areEqual(this.textSize, templateWidgetSlotState.textSize) && Intrinsics.areEqual(this.previewPath, templateWidgetSlotState.previewPath) && this.positionX == templateWidgetSlotState.positionX && this.positionY == templateWidgetSlotState.positionY && this.width == templateWidgetSlotState.width && this.height == templateWidgetSlotState.height && this.enabled == templateWidgetSlotState.enabled;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getFont() {
        return this.font;
    }

    /* renamed from: g, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: h, reason: from getter */
    public final int getPositionX() {
        return this.positionX;
    }

    public int hashCode() {
        int iHashCode = ((((((this.slotId.hashCode() * 31) + this.nameId.hashCode()) * 31) + this.widgetId.hashCode()) * 31) + Integer.hashCode(this.providerId)) * 31;
        String str = this.providerNameId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.font;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.align;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.textSize;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.previewPath;
        return ((((((((((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.positionX)) * 31) + Integer.hashCode(this.positionY)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Boolean.hashCode(this.enabled);
    }

    /* renamed from: i, reason: from getter */
    public final int getPositionY() {
        return this.positionY;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    /* renamed from: k, reason: from getter */
    public final int getProviderId() {
        return this.providerId;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final String getProviderNameId() {
        return this.providerNameId;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final Integer getTextSize() {
        return this.textSize;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* renamed from: p, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @Nullable
    public final TemplateTopOverlayData q(@Nullable Integer tintColor) {
        String str;
        if (this.enabled && (str = this.previewPath) != null) {
            String str2 = !StringsKt.isBlank(str) ? str : null;
            if (str2 != null) {
                return new TemplateTopOverlayData(this.slotId, null, null, str2, tintColor, null, null, null, null, null, Float.valueOf(this.positionX), Float.valueOf(this.positionY), Float.valueOf(this.width), Float.valueOf(this.height), null, null, null, null, null, false, null, null, 4178918, null);
            }
        }
        return null;
    }

    @NotNull
    public String toString() {
        return "TemplateWidgetSlotState(slotId=" + this.slotId + ", nameId=" + this.nameId + ", widgetId=" + this.widgetId + ", providerId=" + this.providerId + ", providerNameId=" + this.providerNameId + ", font=" + this.font + ", color=" + this.color + ", align=" + this.align + ", textSize=" + this.textSize + ", previewPath=" + this.previewPath + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", width=" + this.width + ", height=" + this.height + ", enabled=" + this.enabled + ")";
    }

    public TemplateWidgetSlotState(@NotNull String slotId, @NotNull String nameId, @NotNull String widgetId, int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable String str5, int i2, int i3, int i4, int i5, boolean z) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        this.slotId = slotId;
        this.nameId = nameId;
        this.widgetId = widgetId;
        this.providerId = i;
        this.providerNameId = str;
        this.font = str2;
        this.color = str3;
        this.align = str4;
        this.textSize = num;
        this.previewPath = str5;
        this.positionX = i2;
        this.positionY = i3;
        this.width = i4;
        this.height = i5;
        this.enabled = z;
    }

    public /* synthetic */ TemplateWidgetSlotState(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, Integer num, String str8, int i2, int i3, int i4, int i5, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) == 0 ? str3 : "", (i6 & 8) != 0 ? 0 : i, (i6 & 16) != 0 ? null : str4, (i6 & 32) != 0 ? null : str5, (i6 & 64) != 0 ? null : str6, (i6 & 128) != 0 ? null : str7, (i6 & 256) != 0 ? null : num, (i6 & 512) == 0 ? str8 : null, (i6 & 1024) != 0 ? 0 : i2, (i6 & 2048) != 0 ? 0 : i3, (i6 & 4096) != 0 ? 0 : i4, (i6 & 8192) != 0 ? 0 : i5, (i6 & 16384) != 0 ? false : z);
    }
}
