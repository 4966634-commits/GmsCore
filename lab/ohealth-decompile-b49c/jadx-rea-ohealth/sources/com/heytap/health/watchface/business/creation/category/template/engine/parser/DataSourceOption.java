package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JV\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "", "id", "", "nameId", "value", "", "defaultTextId", "processId", "textTitleId", "widgetPreview", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getNameId", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDefaultTextId", "getProcessId", "getTextTitleId", "getWidgetPreview", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceOption;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class DataSourceOption {
    public static final int $stable = 0;

    @SerializedName("defaultTextId")
    @NotNull
    private final String defaultTextId;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("nameId")
    @NotNull
    private final String nameId;

    @SerializedName("processId")
    @NotNull
    private final String processId;

    @SerializedName("textTitleId")
    @NotNull
    private final String textTitleId;

    @SerializedName("value")
    @Nullable
    private final Integer value;

    @SerializedName("widgetPreview")
    @NotNull
    private final String widgetPreview;

    public DataSourceOption() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ DataSourceOption copy$default(DataSourceOption dataSourceOption, String str, String str2, Integer num, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dataSourceOption.id;
        }
        if ((i & 2) != 0) {
            str2 = dataSourceOption.nameId;
        }
        if ((i & 4) != 0) {
            num = dataSourceOption.value;
        }
        if ((i & 8) != 0) {
            str3 = dataSourceOption.defaultTextId;
        }
        if ((i & 16) != 0) {
            str4 = dataSourceOption.processId;
        }
        if ((i & 32) != 0) {
            str5 = dataSourceOption.textTitleId;
        }
        if ((i & 64) != 0) {
            str6 = dataSourceOption.widgetPreview;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        Integer num2 = num;
        return dataSourceOption.copy(str, str2, num2, str3, str9, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Integer getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDefaultTextId() {
        return this.defaultTextId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTextTitleId() {
        return this.textTitleId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getWidgetPreview() {
        return this.widgetPreview;
    }

    @NotNull
    public final DataSourceOption copy(@NotNull String id, @NotNull String nameId, @Nullable Integer value, @NotNull String defaultTextId, @NotNull String processId, @NotNull String textTitleId, @NotNull String widgetPreview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(defaultTextId, "defaultTextId");
        Intrinsics.checkNotNullParameter(processId, "processId");
        Intrinsics.checkNotNullParameter(textTitleId, "textTitleId");
        Intrinsics.checkNotNullParameter(widgetPreview, "widgetPreview");
        return new DataSourceOption(id, nameId, value, defaultTextId, processId, textTitleId, widgetPreview);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceOption)) {
            return false;
        }
        DataSourceOption dataSourceOption = (DataSourceOption) other;
        return Intrinsics.areEqual(this.id, dataSourceOption.id) && Intrinsics.areEqual(this.nameId, dataSourceOption.nameId) && Intrinsics.areEqual(this.value, dataSourceOption.value) && Intrinsics.areEqual(this.defaultTextId, dataSourceOption.defaultTextId) && Intrinsics.areEqual(this.processId, dataSourceOption.processId) && Intrinsics.areEqual(this.textTitleId, dataSourceOption.textTitleId) && Intrinsics.areEqual(this.widgetPreview, dataSourceOption.widgetPreview);
    }

    @NotNull
    public final String getDefaultTextId() {
        return this.defaultTextId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getNameId() {
        return this.nameId;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @NotNull
    public final String getTextTitleId() {
        return this.textTitleId;
    }

    @Nullable
    public final Integer getValue() {
        return this.value;
    }

    @NotNull
    public final String getWidgetPreview() {
        return this.widgetPreview;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.nameId.hashCode()) * 31;
        Integer num = this.value;
        return ((((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.defaultTextId.hashCode()) * 31) + this.processId.hashCode()) * 31) + this.textTitleId.hashCode()) * 31) + this.widgetPreview.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataSourceOption(id=" + this.id + ", nameId=" + this.nameId + ", value=" + this.value + ", defaultTextId=" + this.defaultTextId + ", processId=" + this.processId + ", textTitleId=" + this.textTitleId + ", widgetPreview=" + this.widgetPreview + ")";
    }

    public DataSourceOption(@NotNull String id, @NotNull String nameId, @Nullable Integer num, @NotNull String defaultTextId, @NotNull String processId, @NotNull String textTitleId, @NotNull String widgetPreview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(defaultTextId, "defaultTextId");
        Intrinsics.checkNotNullParameter(processId, "processId");
        Intrinsics.checkNotNullParameter(textTitleId, "textTitleId");
        Intrinsics.checkNotNullParameter(widgetPreview, "widgetPreview");
        this.id = id;
        this.nameId = nameId;
        this.value = num;
        this.defaultTextId = defaultTextId;
        this.processId = processId;
        this.textTitleId = textTitleId;
        this.widgetPreview = widgetPreview;
    }

    public /* synthetic */ DataSourceOption(String str, String str2, Integer num, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6);
    }
}
