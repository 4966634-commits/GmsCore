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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J^\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\tHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionGroupItem;", "", "groudId", "", "groudNameId", "widgets", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionItem;", "providerId", "", "nameId", "preview", "enabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "getGroudId", "()Ljava/lang/String;", "getGroudNameId", "getWidgets", "()Ljava/util/List;", "getProviderId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNameId", "getPreview", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetOptionGroupItem;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WidgetOptionGroupItem {
    public static final int $stable = 8;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName(alternate = {"groupId"}, value = "groudId")
    @NotNull
    private final String groudId;

    @SerializedName(alternate = {"groupNameId"}, value = "groudNameId")
    @Nullable
    private final String groudNameId;

    @SerializedName("nameId")
    @NotNull
    private final String nameId;

    @SerializedName("preview")
    @NotNull
    private final String preview;

    @SerializedName("providerId")
    @Nullable
    private final Integer providerId;

    @SerializedName("widgets")
    @NotNull
    private final List<WidgetOptionItem> widgets;

    public WidgetOptionGroupItem() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public static /* synthetic */ WidgetOptionGroupItem copy$default(WidgetOptionGroupItem widgetOptionGroupItem, String str, String str2, List list, Integer num, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = widgetOptionGroupItem.groudId;
        }
        if ((i & 2) != 0) {
            str2 = widgetOptionGroupItem.groudNameId;
        }
        if ((i & 4) != 0) {
            list = widgetOptionGroupItem.widgets;
        }
        if ((i & 8) != 0) {
            num = widgetOptionGroupItem.providerId;
        }
        if ((i & 16) != 0) {
            str3 = widgetOptionGroupItem.nameId;
        }
        if ((i & 32) != 0) {
            str4 = widgetOptionGroupItem.preview;
        }
        if ((i & 64) != 0) {
            z = widgetOptionGroupItem.enabled;
        }
        String str5 = str4;
        boolean z2 = z;
        String str6 = str3;
        List list2 = list;
        return widgetOptionGroupItem.copy(str, str2, list2, num, str6, str5, z2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGroudId() {
        return this.groudId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getGroudNameId() {
        return this.groudNameId;
    }

    @NotNull
    public final List<WidgetOptionItem> component3() {
        return this.widgets;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getProviderId() {
        return this.providerId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final WidgetOptionGroupItem copy(@NotNull String groudId, @Nullable String groudNameId, @NotNull List<WidgetOptionItem> widgets, @Nullable Integer providerId, @NotNull String nameId, @NotNull String preview, boolean enabled) {
        Intrinsics.checkNotNullParameter(groudId, "groudId");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new WidgetOptionGroupItem(groudId, groudNameId, widgets, providerId, nameId, preview, enabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetOptionGroupItem)) {
            return false;
        }
        WidgetOptionGroupItem widgetOptionGroupItem = (WidgetOptionGroupItem) other;
        return Intrinsics.areEqual(this.groudId, widgetOptionGroupItem.groudId) && Intrinsics.areEqual(this.groudNameId, widgetOptionGroupItem.groudNameId) && Intrinsics.areEqual(this.widgets, widgetOptionGroupItem.widgets) && Intrinsics.areEqual(this.providerId, widgetOptionGroupItem.providerId) && Intrinsics.areEqual(this.nameId, widgetOptionGroupItem.nameId) && Intrinsics.areEqual(this.preview, widgetOptionGroupItem.preview) && this.enabled == widgetOptionGroupItem.enabled;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getGroudId() {
        return this.groudId;
    }

    @Nullable
    public final String getGroudNameId() {
        return this.groudNameId;
    }

    @NotNull
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final String getPreview() {
        return this.preview;
    }

    @Nullable
    public final Integer getProviderId() {
        return this.providerId;
    }

    @NotNull
    public final List<WidgetOptionItem> getWidgets() {
        return this.widgets;
    }

    public int hashCode() {
        int iHashCode = this.groudId.hashCode() * 31;
        String str = this.groudNameId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.widgets.hashCode()) * 31;
        Integer num = this.providerId;
        return ((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.nameId.hashCode()) * 31) + this.preview.hashCode()) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "WidgetOptionGroupItem(groudId=" + this.groudId + ", groudNameId=" + this.groudNameId + ", widgets=" + this.widgets + ", providerId=" + this.providerId + ", nameId=" + this.nameId + ", preview=" + this.preview + ", enabled=" + this.enabled + ")";
    }

    public WidgetOptionGroupItem(@NotNull String groudId, @Nullable String str, @NotNull List<WidgetOptionItem> widgets, @Nullable Integer num, @NotNull String nameId, @NotNull String preview, boolean z) {
        Intrinsics.checkNotNullParameter(groudId, "groudId");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.groudId = groudId;
        this.groudNameId = str;
        this.widgets = widgets;
        this.providerId = num;
        this.nameId = nameId;
        this.preview = preview;
        this.enabled = z;
    }

    public /* synthetic */ WidgetOptionGroupItem(String str, String str2, List list, Integer num, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : num, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? true : z);
    }
}
