package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b/\b\u0081\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b6\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b7\u0010!\u001a\u0004\b8\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b9\u0010!\u001a\u0004\b:\u0010\u0017¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/y4n;", "", "", "slotId", "widgetId", "", "providerId", "previewPath", FontOption.TYPE_FONT, "color", "align", "textSize", "", "enabled", "positionX", "positionY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZIIII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getSlotId", "b", "getWidgetId", "c", "I", "getProviderId", "d", "getPreviewPath", "e", "getFont", "f", "getColor", "g", "getAlign", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Integer;", "getTextSize", "()Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getEnabled", "()Z", "j", "getPositionX", "k", "getPositionY", CmcdData.STREAM_TYPE_LIVE, "getWidth", CmcdData.OBJECT_TYPE_MANIFEST, "getHeight", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.y4n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateWidgetSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String slotId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String widgetId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int providerId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewPath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String font;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String color;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String align;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer textSize;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int positionX;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int positionY;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int height;

    public TemplateWidgetSnapshot(@NotNull String slotId, @NotNull String widgetId, int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, boolean z, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        this.slotId = slotId;
        this.widgetId = widgetId;
        this.providerId = i;
        this.previewPath = str;
        this.font = str2;
        this.color = str3;
        this.align = str4;
        this.textSize = num;
        this.enabled = z;
        this.positionX = i2;
        this.positionY = i3;
        this.width = i4;
        this.height = i5;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateWidgetSnapshot)) {
            return false;
        }
        TemplateWidgetSnapshot templateWidgetSnapshot = (TemplateWidgetSnapshot) other;
        return Intrinsics.areEqual(this.slotId, templateWidgetSnapshot.slotId) && Intrinsics.areEqual(this.widgetId, templateWidgetSnapshot.widgetId) && this.providerId == templateWidgetSnapshot.providerId && Intrinsics.areEqual(this.previewPath, templateWidgetSnapshot.previewPath) && Intrinsics.areEqual(this.font, templateWidgetSnapshot.font) && Intrinsics.areEqual(this.color, templateWidgetSnapshot.color) && Intrinsics.areEqual(this.align, templateWidgetSnapshot.align) && Intrinsics.areEqual(this.textSize, templateWidgetSnapshot.textSize) && this.enabled == templateWidgetSnapshot.enabled && this.positionX == templateWidgetSnapshot.positionX && this.positionY == templateWidgetSnapshot.positionY && this.width == templateWidgetSnapshot.width && this.height == templateWidgetSnapshot.height;
    }

    public int hashCode() {
        int iHashCode = ((((this.slotId.hashCode() * 31) + this.widgetId.hashCode()) * 31) + Integer.hashCode(this.providerId)) * 31;
        String str = this.previewPath;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.font;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.align;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.textSize;
        return ((((((((((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Integer.hashCode(this.positionX)) * 31) + Integer.hashCode(this.positionY)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
    }

    @NotNull
    public String toString() {
        return "TemplateWidgetSnapshot(slotId=" + this.slotId + ", widgetId=" + this.widgetId + ", providerId=" + this.providerId + ", previewPath=" + this.previewPath + ", font=" + this.font + ", color=" + this.color + ", align=" + this.align + ", textSize=" + this.textSize + ", enabled=" + this.enabled + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
