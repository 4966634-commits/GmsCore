package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetContentItem;", "", "slotId", "", "nameId", "widgetId", "currentProviderId", "", "isLinkage", "", "bgDrawable", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;", "position", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "options", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionGroupItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;Ljava/util/List;)V", "getSlotId", "()Ljava/lang/String;", "getNameId", "getWidgetId", "getCurrentProviderId", "()I", "()Z", "getBgDrawable", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetBgDrawable;", "getPosition", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WidgetContentItem {
    public static final int $stable = 8;

    @SerializedName("bgDrawable")
    @Nullable
    private final WidgetBgDrawable bgDrawable;

    @SerializedName("currentProviderId")
    private final int currentProviderId;

    @SerializedName("isLinkage")
    private final boolean isLinkage;

    @SerializedName("nameId")
    @NotNull
    private final String nameId;

    @SerializedName("options")
    @NotNull
    private final List<WidgetOptionGroupItem> options;

    @SerializedName("position")
    @Nullable
    private final TemplateRect position;

    @SerializedName("slotId")
    @NotNull
    private final String slotId;

    @SerializedName("widgetId")
    @NotNull
    private final String widgetId;

    public WidgetContentItem() {
        this(null, null, null, 0, false, null, null, null, 255, null);
    }

    public static /* synthetic */ WidgetContentItem copy$default(WidgetContentItem widgetContentItem, String str, String str2, String str3, int i, boolean z, WidgetBgDrawable widgetBgDrawable, TemplateRect templateRect, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = widgetContentItem.slotId;
        }
        if ((i2 & 2) != 0) {
            str2 = widgetContentItem.nameId;
        }
        if ((i2 & 4) != 0) {
            str3 = widgetContentItem.widgetId;
        }
        if ((i2 & 8) != 0) {
            i = widgetContentItem.currentProviderId;
        }
        if ((i2 & 16) != 0) {
            z = widgetContentItem.isLinkage;
        }
        if ((i2 & 32) != 0) {
            widgetBgDrawable = widgetContentItem.bgDrawable;
        }
        if ((i2 & 64) != 0) {
            templateRect = widgetContentItem.position;
        }
        if ((i2 & 128) != 0) {
            list = widgetContentItem.options;
        }
        TemplateRect templateRect2 = templateRect;
        List list2 = list;
        boolean z2 = z;
        WidgetBgDrawable widgetBgDrawable2 = widgetBgDrawable;
        return widgetContentItem.copy(str, str2, str3, i, z2, widgetBgDrawable2, templateRect2, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCurrentProviderId() {
        return this.currentProviderId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsLinkage() {
        return this.isLinkage;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final WidgetBgDrawable getBgDrawable() {
        return this.bgDrawable;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final TemplateRect getPosition() {
        return this.position;
    }

    @NotNull
    public final List<WidgetOptionGroupItem> component8() {
        return this.options;
    }

    @NotNull
    public final WidgetContentItem copy(@NotNull String slotId, @NotNull String nameId, @NotNull String widgetId, int currentProviderId, boolean isLinkage, @Nullable WidgetBgDrawable bgDrawable, @Nullable TemplateRect position, @NotNull List<WidgetOptionGroupItem> options) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(options, "options");
        return new WidgetContentItem(slotId, nameId, widgetId, currentProviderId, isLinkage, bgDrawable, position, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetContentItem)) {
            return false;
        }
        WidgetContentItem widgetContentItem = (WidgetContentItem) other;
        return Intrinsics.areEqual(this.slotId, widgetContentItem.slotId) && Intrinsics.areEqual(this.nameId, widgetContentItem.nameId) && Intrinsics.areEqual(this.widgetId, widgetContentItem.widgetId) && this.currentProviderId == widgetContentItem.currentProviderId && this.isLinkage == widgetContentItem.isLinkage && Intrinsics.areEqual(this.bgDrawable, widgetContentItem.bgDrawable) && Intrinsics.areEqual(this.position, widgetContentItem.position) && Intrinsics.areEqual(this.options, widgetContentItem.options);
    }

    @Nullable
    public final WidgetBgDrawable getBgDrawable() {
        return this.bgDrawable;
    }

    public final int getCurrentProviderId() {
        return this.currentProviderId;
    }

    @NotNull
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final List<WidgetOptionGroupItem> getOptions() {
        return this.options;
    }

    @Nullable
    public final TemplateRect getPosition() {
        return this.position;
    }

    @NotNull
    public final String getSlotId() {
        return this.slotId;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.slotId.hashCode() * 31) + this.nameId.hashCode()) * 31) + this.widgetId.hashCode()) * 31) + Integer.hashCode(this.currentProviderId)) * 31) + Boolean.hashCode(this.isLinkage)) * 31;
        WidgetBgDrawable widgetBgDrawable = this.bgDrawable;
        int iHashCode2 = (iHashCode + (widgetBgDrawable == null ? 0 : widgetBgDrawable.hashCode())) * 31;
        TemplateRect templateRect = this.position;
        return ((iHashCode2 + (templateRect != null ? templateRect.hashCode() : 0)) * 31) + this.options.hashCode();
    }

    public final boolean isLinkage() {
        return this.isLinkage;
    }

    @NotNull
    public String toString() {
        return "WidgetContentItem(slotId=" + this.slotId + ", nameId=" + this.nameId + ", widgetId=" + this.widgetId + ", currentProviderId=" + this.currentProviderId + ", isLinkage=" + this.isLinkage + ", bgDrawable=" + this.bgDrawable + ", position=" + this.position + ", options=" + this.options + ")";
    }

    public WidgetContentItem(@NotNull String slotId, @NotNull String nameId, @NotNull String widgetId, int i, boolean z, @Nullable WidgetBgDrawable widgetBgDrawable, @Nullable TemplateRect templateRect, @NotNull List<WidgetOptionGroupItem> options) {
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
        this.position = templateRect;
        this.options = options;
    }

    public /* synthetic */ WidgetContentItem(String str, String str2, String str3, int i, boolean z, WidgetBgDrawable widgetBgDrawable, TemplateRect templateRect, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : widgetBgDrawable, (i2 & 64) != 0 ? null : templateRect, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list);
    }
}
