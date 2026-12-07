package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001B«\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n0\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b#\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b2\u0010\u001bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010)R/\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n0\n8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b*\u0010\u001bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00058\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b5\u0010)R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b&\u00107R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00058\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b.\u0010)¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/som;", "", "", "templateId", "dataSourceCategoryId", "", "Lcom/oplus/aiunit/vision/num;", "imageItems", "Lcom/oplus/aiunit/vision/i2n;", "timeRender", "", "Lcom/oplus/aiunit/vision/d0n;", "timeToolColorByImageKey", "textColorStyleCurrent", "Lcom/oplus/aiunit/vision/e2n;", "textSlots", "textToolColorByImageKey", "selectedTextSlotId", "Lcom/oplus/aiunit/vision/y4n;", "widgetSlots", "Lcom/oplus/aiunit/vision/ktm;", TypedValues.AttributesType.S_FRAME, "Lcom/oplus/aiunit/vision/y1n;", "stickers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/oplus/aiunit/vision/i2n;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Lcom/oplus/aiunit/vision/ktm;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "f", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lcom/oplus/aiunit/vision/i2n;", "j", "()Lcom/oplus/aiunit/vision/i2n;", "e", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ktm;", "()Lcom/oplus/aiunit/vision/ktm;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.som, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateConfigSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dataSourceCategoryId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateImageSnapshot> imageItems;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateTimeRenderSnapshot timeRender;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, TemplateScopedTimeColorSnapshot> timeToolColorByImageKey;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String textColorStyleCurrent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateTextSnapshot> textSlots;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Map<String, String>> textToolColorByImageKey;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String selectedTextSlotId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateWidgetSnapshot> widgetSlots;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateFrameSnapshot frame;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TemplateStickerSnapshot> stickers;

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateConfigSnapshot(@Nullable String str, @Nullable String str2, @NotNull List<TemplateImageSnapshot> imageItems, @NotNull TemplateTimeRenderSnapshot timeRender, @NotNull Map<String, TemplateScopedTimeColorSnapshot> timeToolColorByImageKey, @Nullable String str3, @NotNull List<TemplateTextSnapshot> textSlots, @NotNull Map<String, ? extends Map<String, String>> textToolColorByImageKey, @Nullable String str4, @NotNull List<TemplateWidgetSnapshot> widgetSlots, @NotNull TemplateFrameSnapshot frame, @NotNull List<TemplateStickerSnapshot> stickers) {
        Intrinsics.checkNotNullParameter(imageItems, "imageItems");
        Intrinsics.checkNotNullParameter(timeRender, "timeRender");
        Intrinsics.checkNotNullParameter(timeToolColorByImageKey, "timeToolColorByImageKey");
        Intrinsics.checkNotNullParameter(textSlots, "textSlots");
        Intrinsics.checkNotNullParameter(textToolColorByImageKey, "textToolColorByImageKey");
        Intrinsics.checkNotNullParameter(widgetSlots, "widgetSlots");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.templateId = str;
        this.dataSourceCategoryId = str2;
        this.imageItems = imageItems;
        this.timeRender = timeRender;
        this.timeToolColorByImageKey = timeToolColorByImageKey;
        this.textColorStyleCurrent = str3;
        this.textSlots = textSlots;
        this.textToolColorByImageKey = textToolColorByImageKey;
        this.selectedTextSlotId = str4;
        this.widgetSlots = widgetSlots;
        this.frame = frame;
        this.stickers = stickers;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getDataSourceCategoryId() {
        return this.dataSourceCategoryId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateFrameSnapshot getFrame() {
        return this.frame;
    }

    @NotNull
    public final List<TemplateImageSnapshot> c() {
        return this.imageItems;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final String getSelectedTextSlotId() {
        return this.selectedTextSlotId;
    }

    @NotNull
    public final List<TemplateStickerSnapshot> e() {
        return this.stickers;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateConfigSnapshot)) {
            return false;
        }
        TemplateConfigSnapshot templateConfigSnapshot = (TemplateConfigSnapshot) other;
        return Intrinsics.areEqual(this.templateId, templateConfigSnapshot.templateId) && Intrinsics.areEqual(this.dataSourceCategoryId, templateConfigSnapshot.dataSourceCategoryId) && Intrinsics.areEqual(this.imageItems, templateConfigSnapshot.imageItems) && Intrinsics.areEqual(this.timeRender, templateConfigSnapshot.timeRender) && Intrinsics.areEqual(this.timeToolColorByImageKey, templateConfigSnapshot.timeToolColorByImageKey) && Intrinsics.areEqual(this.textColorStyleCurrent, templateConfigSnapshot.textColorStyleCurrent) && Intrinsics.areEqual(this.textSlots, templateConfigSnapshot.textSlots) && Intrinsics.areEqual(this.textToolColorByImageKey, templateConfigSnapshot.textToolColorByImageKey) && Intrinsics.areEqual(this.selectedTextSlotId, templateConfigSnapshot.selectedTextSlotId) && Intrinsics.areEqual(this.widgetSlots, templateConfigSnapshot.widgetSlots) && Intrinsics.areEqual(this.frame, templateConfigSnapshot.frame) && Intrinsics.areEqual(this.stickers, templateConfigSnapshot.stickers);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final String getTextColorStyleCurrent() {
        return this.textColorStyleCurrent;
    }

    @NotNull
    public final List<TemplateTextSnapshot> h() {
        return this.textSlots;
    }

    public int hashCode() {
        String str = this.templateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dataSourceCategoryId;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.imageItems.hashCode()) * 31) + this.timeRender.hashCode()) * 31) + this.timeToolColorByImageKey.hashCode()) * 31;
        String str3 = this.textColorStyleCurrent;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.textSlots.hashCode()) * 31) + this.textToolColorByImageKey.hashCode()) * 31;
        String str4 = this.selectedTextSlotId;
        return ((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.widgetSlots.hashCode()) * 31) + this.frame.hashCode()) * 31) + this.stickers.hashCode();
    }

    @NotNull
    public final Map<String, Map<String, String>> i() {
        return this.textToolColorByImageKey;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TemplateTimeRenderSnapshot getTimeRender() {
        return this.timeRender;
    }

    @NotNull
    public final Map<String, TemplateScopedTimeColorSnapshot> k() {
        return this.timeToolColorByImageKey;
    }

    @NotNull
    public final List<TemplateWidgetSnapshot> l() {
        return this.widgetSlots;
    }

    @NotNull
    public String toString() {
        return "TemplateConfigSnapshot(templateId=" + this.templateId + ", dataSourceCategoryId=" + this.dataSourceCategoryId + ", imageItems=" + this.imageItems + ", timeRender=" + this.timeRender + ", timeToolColorByImageKey=" + this.timeToolColorByImageKey + ", textColorStyleCurrent=" + this.textColorStyleCurrent + ", textSlots=" + this.textSlots + ", textToolColorByImageKey=" + this.textToolColorByImageKey + ", selectedTextSlotId=" + this.selectedTextSlotId + ", widgetSlots=" + this.widgetSlots + ", frame=" + this.frame + ", stickers=" + this.stickers + ")";
    }
}
