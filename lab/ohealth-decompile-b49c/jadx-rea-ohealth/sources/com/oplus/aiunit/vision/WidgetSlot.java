package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetBgDrawable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b(\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b+\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b,\u0010\u0018R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b!\u0010\u0018R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b$\u0010.¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/tpp;", "", "", "slotId", "nameId", "widgetId", "", "currentProviderId", "", "isLinkage", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;", "bgDrawable", "positionX", "positionY", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "Lcom/oplus/aiunit/vision/opp;", "options", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;IIIILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "b", "d", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "e", "Z", "k", "()Z", "f", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;", "g", "j", "Ljava/util/List;", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tpp, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class WidgetSlot {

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
    public final int currentProviderId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isLinkage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final WidgetBgDrawable bgDrawable;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int positionX;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int positionY;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WidgetOption> options;

    public WidgetSlot(@NotNull String slotId, @NotNull String nameId, @NotNull String widgetId, int i, boolean z, @Nullable WidgetBgDrawable widgetBgDrawable, int i2, int i3, int i4, int i5, @NotNull List<WidgetOption> options) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(options, "options");
        this.slotId = slotId;
        this.nameId = nameId;
        this.widgetId = widgetId;
        this.currentProviderId = i;
        this.isLinkage = z;
        this.bgDrawable = widgetBgDrawable;
        this.positionX = i2;
        this.positionY = i3;
        this.width = i4;
        this.height = i5;
        this.options = options;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final WidgetBgDrawable getBgDrawable() {
        return this.bgDrawable;
    }

    /* renamed from: b, reason: from getter */
    public final int getCurrentProviderId() {
        return this.currentProviderId;
    }

    /* renamed from: c, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final List<WidgetOption> e() {
        return this.options;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetSlot)) {
            return false;
        }
        WidgetSlot widgetSlot = (WidgetSlot) other;
        return Intrinsics.areEqual(this.slotId, widgetSlot.slotId) && Intrinsics.areEqual(this.nameId, widgetSlot.nameId) && Intrinsics.areEqual(this.widgetId, widgetSlot.widgetId) && this.currentProviderId == widgetSlot.currentProviderId && this.isLinkage == widgetSlot.isLinkage && Intrinsics.areEqual(this.bgDrawable, widgetSlot.bgDrawable) && this.positionX == widgetSlot.positionX && this.positionY == widgetSlot.positionY && this.width == widgetSlot.width && this.height == widgetSlot.height && Intrinsics.areEqual(this.options, widgetSlot.options);
    }

    /* renamed from: f, reason: from getter */
    public final int getPositionX() {
        return this.positionX;
    }

    /* renamed from: g, reason: from getter */
    public final int getPositionY() {
        return this.positionY;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.slotId.hashCode() * 31) + this.nameId.hashCode()) * 31) + this.widgetId.hashCode()) * 31) + Integer.hashCode(this.currentProviderId)) * 31) + Boolean.hashCode(this.isLinkage)) * 31;
        WidgetBgDrawable widgetBgDrawable = this.bgDrawable;
        return ((((((((((iHashCode + (widgetBgDrawable == null ? 0 : widgetBgDrawable.hashCode())) * 31) + Integer.hashCode(this.positionX)) * 31) + Integer.hashCode(this.positionY)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.options.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* renamed from: j, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsLinkage() {
        return this.isLinkage;
    }

    @NotNull
    public String toString() {
        return "WidgetSlot(slotId=" + this.slotId + ", nameId=" + this.nameId + ", widgetId=" + this.widgetId + ", currentProviderId=" + this.currentProviderId + ", isLinkage=" + this.isLinkage + ", bgDrawable=" + this.bgDrawable + ", positionX=" + this.positionX + ", positionY=" + this.positionY + ", width=" + this.width + ", height=" + this.height + ", options=" + this.options + ")";
    }
}
